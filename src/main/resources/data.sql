INSERT INTO software_assets (name, vendor, license_type, usage_context, seat_count, annual_cost, renewal_date, owning_department, requested_by, notes) VALUES
('Jira', 'Atlassian', 'SAAS_SUBSCRIPTION', 'INTERNAL_TOOL_ONLY', 120, 14400.00, DATEADD('DAY', 20, CURRENT_DATE), 'Engineering', 'priya.k', 'Company-wide project tracker'),
('Jira', 'Atlassian', 'SAAS_SUBSCRIPTION', 'INTERNAL_TOOL_ONLY', 25, 3600.00, DATEADD('DAY', 45, CURRENT_DATE), 'Marketing', 'sam.r', 'Separately purchased seat pack — looks duplicate'),
('log4j-core', 'Apache', 'APACHE_2_0', 'EMBEDDED_IN_CLOSED_SOURCE_PRODUCT', 0, 0.00, NULL, 'Engineering', 'dev.team', 'Core logging library'),
('mysql-connector-j', 'Oracle', 'GPL_V2', 'EMBEDDED_IN_CLOSED_SOURCE_PRODUCT', 0, 0.00, NULL, 'Engineering', 'dev.team', 'Shipped inside client deliverable — needs legal review'),
('internal-batch-tool', 'InHouse/OSS-fork', 'AGPL', 'INTERNAL_TOOL_ONLY', 0, 0.00, NULL, 'Engineering', 'ops.team', 'Only used on internal servers, not distributed'),
('Figma', 'Figma Inc.', 'SAAS_SUBSCRIPTION', 'INTERNAL_TOOL_ONLY', 15, 5400.00, DATEADD('DAY', 10, CURRENT_DATE), 'Design', 'lena.d', 'Design team subscription'),
('Figma', 'Figma Inc.', 'SAAS_SUBSCRIPTION', 'INTERNAL_TOOL_ONLY', 5, 1800.00, DATEADD('DAY', 60, CURRENT_DATE), 'Product', 'omar.t', 'Product team bought its own seats too'),
('mystery-analytics-lib', 'Unknown', 'UNKNOWN', 'CLIENT_DELIVERABLE', 0, 0.00, NULL, 'Engineering', 'dev.team', 'License not documented, found in legacy client project'),
('Slack', 'Salesforce', 'SAAS_SUBSCRIPTION', 'INTERNAL_TOOL_ONLY', 200, 24000.00, DATEADD('DAY', 5, CURRENT_DATE), 'Operations', 'admin', 'Company-wide chat tool'),
('PostgreSQL', 'PostgreSQL Global Dev Group', 'MIT', 'INFRASTRUCTURE', 0, 0.00, NULL, 'Engineering', 'dev.team', 'Primary database engine');
