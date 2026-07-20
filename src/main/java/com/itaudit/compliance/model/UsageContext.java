package com.itaudit.compliance.model;

/**
 * How the software asset is used inside the company.
 * Needed to evaluate whether a copyleft license actually poses a risk
 * (e.g. GPL used only internally is generally lower risk than GPL
 * embedded in a distributed closed-source product).
 */
public enum UsageContext {
    INTERNAL_TOOL_ONLY,
    EMBEDDED_IN_CLOSED_SOURCE_PRODUCT,
    EMBEDDED_IN_OPEN_SOURCE_PRODUCT,
    CLIENT_DELIVERABLE,
    INFRASTRUCTURE
}
