package com.itaudit.compliance.controller;

import com.itaudit.compliance.dto.ComplianceFlag;
import com.itaudit.compliance.dto.DuplicateSpendGroup;
import com.itaudit.compliance.service.ComplianceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/compliance")
public class ComplianceController {

    private final ComplianceService complianceService;

    public ComplianceController(ComplianceService complianceService) {
        this.complianceService = complianceService;
    }

    @GetMapping("/license-conflicts")
    public List<ComplianceFlag> getLicenseConflicts() {
        return complianceService.findLicenseConflicts();
    }

    @GetMapping("/duplicate-spend")
    public List<DuplicateSpendGroup> getDuplicateSpend() {
        return complianceService.findDuplicateSpend();
    }
}
