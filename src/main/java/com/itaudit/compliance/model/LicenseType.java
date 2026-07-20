package com.itaudit.compliance.model;

/**
 * Common license categories tracked for software assets.
 * Used to flag potential compliance conflicts (e.g. GPL used inside
 * a closed-source commercial product).
 */
public enum LicenseType {
    MIT(false),
    APACHE_2_0(false),
    BSD(false),
    GPL_V2(true),
    GPL_V3(true),
    AGPL(true),
    LGPL(false),
    PROPRIETARY_COMMERCIAL(false),
    SAAS_SUBSCRIPTION(false),
    UNKNOWN(true);

    private final boolean copyleftRisk;

    LicenseType(boolean copyleftRisk) {
        this.copyleftRisk = copyleftRisk;
    }

    /**
     * True if this license type carries copyleft obligations that could
     * conflict with closed-source commercial distribution.
     */
    public boolean isCopyleftRisk() {
        return copyleftRisk;
    }
}
