---
title: A09:2025 Security Logging & Alerting Failures
description: Logging and alerting failures.
sidebar:
  order: 9
---

Failures in recording security events and in raising timely alerts about incidents. Same position (#9) as in 2021, now with emphasis on **alerting**.

## 2025 metrics

5 CWEs mapped · max incidence rate 11.33% · average 3.91% · average weighted exploit 7.19 · average weighted impact 2.65 · max coverage 85.96% · average coverage 46.48% · 260,288 occurrences · 723 CVEs.

## Included CWEs

- `CWE-778`: insufficient logging.
- `CWE-223`: omission of security-relevant information.
- `CWE-532`: insertion of sensitive information into a log file.

## Am I vulnerable?

- Auditable events are not logged (successful and failed logins, high-value transactions).
- Warnings and errors produce missing, inadequate or unclear messages.
- Logs are not monitored and do not trigger alerts for penetration tests or active attacks.

## How to prevent it

- Log login failures, access control failures and input validation failures, with enough user context.
- Produce logs in structured formats that SIEM or log management solutions can consume.
- Encode log data correctly (prevent *Log Injection*).
- Establish effective monitoring and alerting in DevSecOps to detect and respond quickly.

## Attack scenario

Data leak in Ecuador (VPNMentor, 2019): a database with about 20.8 million citizen records (personal, family, financial and vehicle data) was publicly exposed on an unprotected server and was detected from outside because of missing monitoring and control.

## Relation to other topics

**Traceability** requires recording security-relevant actions ([properties](../../fundamentals/cia-and-properties/)); it is a detective control ([defense in depth](../../fundamentals/defense-in-depth/)).
