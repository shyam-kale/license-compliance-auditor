package com.itaudit.compliance.service;

import com.itaudit.compliance.model.SoftwareAsset;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Runs daily and logs any software licenses/subscriptions renewing within
 * the next 30 days. In a production system this would send an email or
 * Slack notification instead of just logging — swap out {@link #notify}
 * to wire that up.
 */
@Component
public class RenewalReminderScheduler {

    private static final Logger log = LoggerFactory.getLogger(RenewalReminderScheduler.class);
    private static final int REMINDER_WINDOW_DAYS = 30;

    private final SoftwareAssetService assetService;

    public RenewalReminderScheduler(SoftwareAssetService assetService) {
        this.assetService = assetService;
    }

    // Runs once a day at 08:00 server time.
    @Scheduled(cron = "0 0 8 * * *")
    public void checkUpcomingRenewals() {
        List<SoftwareAsset> upcoming = assetService.findUpcomingRenewals(REMINDER_WINDOW_DAYS);

        if (upcoming.isEmpty()) {
            log.info("No software renewals in the next {} days.", REMINDER_WINDOW_DAYS);
            return;
        }

        for (SoftwareAsset asset : upcoming) {
            notify(asset);
        }
    }

    private void notify(SoftwareAsset asset) {
        log.warn("Renewal reminder: \"{}\" ({}) renews on {} — owned by {}",
                asset.getName(), asset.getVendor(), asset.getRenewalDate(), asset.getOwningDepartment());
    }
}
