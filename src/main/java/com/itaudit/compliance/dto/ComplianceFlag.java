package com.itaudit.compliance.dto;

/**
 * A single compliance warning raised against a software asset,
 * e.g. a risky copyleft license used in a closed-source deliverable.
 */
public class ComplianceFlag {

    private final Long assetId;
    private final String assetName;
    private final String severity; // HIGH, MEDIUM, LOW
    private final String reason;

    public ComplianceFlag(Long assetId, String assetName, String severity, String reason) {
        this.assetId = assetId;
        this.assetName = assetName;
        this.severity = severity;
        this.reason = reason;
    }

    public Long getAssetId() {
        return assetId;
    }

    public String getAssetName() {
        return assetName;
    }

    public String getSeverity() {
        return severity;
    }

    public String getReason() {
        return reason;
    }
}
