# License & Software Compliance Auditor (Java)

A Spring Boot backend for IT companies to track software assets, licenses,
renewal dates, and spending — and automatically flag two common problems:

1. **License compliance risk** — copyleft licenses (GPL/AGPL) used in ways
   that could force source-code disclosure obligations (e.g. shipped inside
   a closed-source product or client deliverable).
2. **Duplicate spend** — the same tool purchased separately by multiple
   departments, with an estimate of the annual spend that consolidation
   could recover.

## Tech stack
- Java 17
- Spring Boot 3.3 (Web, Data JPA, Validation)
- H2 in-memory database (zero setup — pre-loaded with sample data)
- Maven

## Project structure
```
src/main/java/com/itaudit/compliance/
├── LicenseComplianceAuditorApplication.java   # entry point
├── model/
│   ├── SoftwareAsset.java     # core JPA entity
│   ├── LicenseType.java       # MIT, GPL, AGPL, SAAS_SUBSCRIPTION, etc.
│   └── UsageContext.java      # how the asset is used (internal, shipped, etc.)
├── repository/
│   └── SoftwareAssetRepository.java
├── service/
│   ├── SoftwareAssetService.java     # CRUD + upcoming renewals
│   ├── ComplianceService.java        # license conflict + duplicate spend logic
│   └── RenewalReminderScheduler.java # daily job, logs renewals due in 30 days
├── controller/
│   ├── SoftwareAssetController.java  # /api/assets
│   └── ComplianceController.java     # /api/compliance
└── dto/
    ├── ComplianceFlag.java
    └── DuplicateSpendGroup.java
```

## Running it

```bash
mvn spring-boot:run
```

The app starts on `http://localhost:8080` with 10 sample software assets
already loaded (see `src/main/resources/data.sql`).

## Try it out

**List all tracked software assets**
```
GET http://localhost:8080/api/assets
```

**See license conflicts (the interesting part)**
```
GET http://localhost:8080/api/compliance/license-conflicts
```
This will flag `mysql-connector-j` (GPL v2, shipped in a closed-source
product) as HIGH severity, and the undocumented `mystery-analytics-lib`
as MEDIUM severity.

**See likely duplicate purchases**
```
GET http://localhost:8080/api/compliance/duplicate-spend
```
This will surface that both Engineering/Marketing bought separate Jira
subscriptions, and Design/Product both bought Figma seats — with the
estimated recoverable annual cost for each.

**Renewals due in the next N days**
```
GET http://localhost:8080/api/assets/renewals/upcoming?withinDays=30
```

**Create a new asset**
```
POST http://localhost:8080/api/assets
Content-Type: application/json

{
  "name": "Datadog",
  "vendor": "Datadog Inc.",
  "licenseType": "SAAS_SUBSCRIPTION",
  "usageContext": "INFRASTRUCTURE",
  "seatCount": 10,
  "annualCost": 12000.00,
  "renewalDate": "2026-12-01",
  "owningDepartment": "Engineering",
  "requestedBy": "you"
}
```

**Browse the raw H2 database** (optional)
```
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:complianceauditor
User: sa   Password: (blank)
```

## Where to take it next
- Swap H2 for PostgreSQL for a persistent deployment.
- Replace the console-log reminder in `RenewalReminderScheduler` with an
  email or Slack webhook call.
- Add role-based auth (Spring Security) so only IT admins can edit assets.
- Add a small React/Thymeleaf dashboard on top of the existing REST API.
