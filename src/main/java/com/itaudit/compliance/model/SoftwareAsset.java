package com.itaudit.compliance.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Represents a single software asset (library, tool, or SaaS subscription)
 * tracked by the company for license and cost compliance.
 */
@Entity
@Table(name = "software_assets")
public class SoftwareAsset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @Column
    private String vendor;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LicenseType licenseType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UsageContext usageContext;

    @Column(name = "seat_count")
    @PositiveOrZero
    private int seatCount;

    @Column(name = "annual_cost")
    private BigDecimal annualCost;

    @Column(name = "renewal_date")
    private LocalDate renewalDate;

    @Column(name = "owning_department")
    private String owningDepartment;

    @Column(name = "requested_by")
    private String requestedBy;

    @Column(name = "notes", length = 2000)
    private String notes;

    protected SoftwareAsset() {
        // required by JPA
    }

    public SoftwareAsset(String name, String vendor, LicenseType licenseType,
                          UsageContext usageContext, int seatCount, BigDecimal annualCost,
                          LocalDate renewalDate, String owningDepartment, String requestedBy) {
        this.name = name;
        this.vendor = vendor;
        this.licenseType = licenseType;
        this.usageContext = usageContext;
        this.seatCount = seatCount;
        this.annualCost = annualCost;
        this.renewalDate = renewalDate;
        this.owningDepartment = owningDepartment;
        this.requestedBy = requestedBy;
    }

    // --- Getters and setters ---

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVendor() {
        return vendor;
    }

    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    public LicenseType getLicenseType() {
        return licenseType;
    }

    public void setLicenseType(LicenseType licenseType) {
        this.licenseType = licenseType;
    }

    public UsageContext getUsageContext() {
        return usageContext;
    }

    public void setUsageContext(UsageContext usageContext) {
        this.usageContext = usageContext;
    }

    public int getSeatCount() {
        return seatCount;
    }

    public void setSeatCount(int seatCount) {
        this.seatCount = seatCount;
    }

    public BigDecimal getAnnualCost() {
        return annualCost;
    }

    public void setAnnualCost(BigDecimal annualCost) {
        this.annualCost = annualCost;
    }

    public LocalDate getRenewalDate() {
        return renewalDate;
    }

    public void setRenewalDate(LocalDate renewalDate) {
        this.renewalDate = renewalDate;
    }

    public String getOwningDepartment() {
        return owningDepartment;
    }

    public void setOwningDepartment(String owningDepartment) {
        this.owningDepartment = owningDepartment;
    }

    public String getRequestedBy() {
        return requestedBy;
    }

    public void setRequestedBy(String requestedBy) {
        this.requestedBy = requestedBy;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
