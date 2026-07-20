package com.itaudit.compliance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Entry point for the License & Software Compliance Auditor.
 *
 * Helps IT companies track software assets, licenses, renewal dates,
 * OSS license conflicts, and duplicate tool spend across departments.
 */
@SpringBootApplication
@EnableScheduling
public class LicenseComplianceAuditorApplication {

    public static void main(String[] args) {
        SpringApplication.run(LicenseComplianceAuditorApplication.class, args);
    }
}
