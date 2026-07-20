package com.itaudit.compliance.service;

import com.itaudit.compliance.dto.ComplianceFlag;
import com.itaudit.compliance.dto.DuplicateSpendGroup;
import com.itaudit.compliance.model.LicenseType;
import com.itaudit.compliance.model.SoftwareAsset;
import com.itaudit.compliance.model.UsageContext;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Core business logic for compliance auditing:
 *  1. Flags copyleft-license assets used in ways that create legal risk.
 *  2. Detects likely duplicate tool purchases across departments.
 */
@Service
public class ComplianceService {

    private final SoftwareAssetService assetService;

    public ComplianceService(SoftwareAssetService assetService) {
        this.assetService = assetService;
    }

    /**
     * Scans all assets and raises a flag whenever a copyleft-risk license
     * is used in a context where that risk actually matters (i.e. the
     * software is distributed, not just used internally).
     */
    public List<ComplianceFlag> findLicenseConflicts() {
        List<ComplianceFlag> flags = new ArrayList<>();

        for (SoftwareAsset asset : assetService.findAll()) {
            LicenseType license = asset.getLicenseType();
            UsageContext context = asset.getUsageContext();

            if (!license.isCopyleftRisk()) {
                continue;
            }

            if (context == UsageContext.EMBEDDED_IN_CLOSED_SOURCE_PRODUCT
                    || context == UsageContext.CLIENT_DELIVERABLE) {
                flags.add(new ComplianceFlag(
                        asset.getId(),
                        asset.getName(),
                        "HIGH",
                        license + " is a copyleft-risk license and \"" + asset.getName()
                                + "\" is used in " + describeContext(context)
                                + ". This can force source disclosure obligations on your own code. "
                                + "Have legal review before shipping."
                ));
            } else if (license == LicenseType.UNKNOWN) {
                flags.add(new ComplianceFlag(
                        asset.getId(),
                        asset.getName(),
                        "MEDIUM",
                        "\"" + asset.getName() + "\" has no confirmed license on record. "
                                + "Confirm the license before further use."
                ));
            } else {
                flags.add(new ComplianceFlag(
                        asset.getId(),
                        asset.getName(),
                        "LOW",
                        license + " is copyleft but \"" + asset.getName()
                                + "\" is only used internally — low risk, but keep on record."
                ));
            }
        }

        return flags;
    }

    /**
     * Groups assets with similar normalized names across different
     * departments to surface likely duplicate purchases, and estimates
     * the annual spend that could be saved by consolidating each group
     * down to a single license/subscription.
     */
    public List<DuplicateSpendGroup> findDuplicateSpend() {
        Map<String, List<SoftwareAsset>> byNormalizedName = assetService.findAll().stream()
                .collect(Collectors.groupingBy(a -> normalize(a.getName())));

        List<DuplicateSpendGroup> duplicates = new ArrayList<>();

        for (Map.Entry<String, List<SoftwareAsset>> entry : byNormalizedName.entrySet()) {
            List<SoftwareAsset> assets = entry.getValue();

            boolean multipleDepartments = assets.stream()
                    .map(SoftwareAsset::getOwningDepartment)
                    .filter(Objects::nonNull)
                    .distinct()
                    .count() > 1;

            if (assets.size() > 1 && multipleDepartments) {
                BigDecimal totalCost = assets.stream()
                        .map(SoftwareAsset::getAnnualCost)
                        .filter(Objects::nonNull)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);

                BigDecimal cheapest = assets.stream()
                        .map(SoftwareAsset::getAnnualCost)
                        .filter(Objects::nonNull)
                        .min(BigDecimal::compareTo)
                        .orElse(BigDecimal.ZERO);

                // Rough estimate: if consolidated to a single license, you'd
                // still pay for roughly the most expensive one; the rest is
                // treated as potentially recoverable spend.
                BigDecimal potentialSavings = totalCost.subtract(cheapest);

                duplicates.add(new DuplicateSpendGroup(entry.getKey(), assets, potentialSavings));
            }
        }

        return duplicates;
    }

    private String normalize(String name) {
        return name == null ? "" : name.trim().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "");
    }

    private String describeContext(UsageContext context) {
        return switch (context) {
            case EMBEDDED_IN_CLOSED_SOURCE_PRODUCT -> "a closed-source product you ship";
            case CLIENT_DELIVERABLE -> "a client deliverable";
            case EMBEDDED_IN_OPEN_SOURCE_PRODUCT -> "an open-source product";
            case INFRASTRUCTURE -> "internal infrastructure";
            case INTERNAL_TOOL_ONLY -> "an internal-only tool";
        };
    }
}
