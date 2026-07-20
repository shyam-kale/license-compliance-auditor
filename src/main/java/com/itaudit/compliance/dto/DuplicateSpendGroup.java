package com.itaudit.compliance.dto;

import com.itaudit.compliance.model.SoftwareAsset;

import java.math.BigDecimal;
import java.util.List;

/**
 * A group of software assets that look like they might be duplicate
 * purchases (similar name, different departments), plus the potentially
 * wasted annual spend if they were consolidated into one license.
 */
public class DuplicateSpendGroup {

    private final String normalizedName;
    private final List<SoftwareAsset> assets;
    private final BigDecimal potentialAnnualSavings;

    public DuplicateSpendGroup(String normalizedName, List<SoftwareAsset> assets,
                                BigDecimal potentialAnnualSavings) {
        this.normalizedName = normalizedName;
        this.assets = assets;
        this.potentialAnnualSavings = potentialAnnualSavings;
    }

    public String getNormalizedName() {
        return normalizedName;
    }

    public List<SoftwareAsset> getAssets() {
        return assets;
    }

    public BigDecimal getPotentialAnnualSavings() {
        return potentialAnnualSavings;
    }
}
