---
title: A09:2025 Security Logging & Alerting Failures
description: Logging and alerting failures.
sidebar:
  order: 9
---

Failures in recording security events and in raising timely alerts about incidents. Same position (#9) as in 2021, now with emphasis on **alerting**.

## 2025 metrics

| CWEs | Incidence max / avg | Coverage max / avg | Exploit / impact | Occurrences | CVEs |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 5 | 11.33% / 3.91% | 85.96% / 46.48% | 7.19 / 2.65 | 260,288 | 723 |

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

## According to the official OWASP page

**Additional measures from the official page:**

- Log security events with user context and keep them long enough.
- Encode data that enters the log to prevent log injection.
- Keep audit trails with integrity controls.
- Add honeytokens to detect improper access.
- Define SOC use cases and playbooks, and adopt an incident response plan (NIST SP 800-61r2).

**Go deeper:**

- Official page: <https://top10.owasp.org/2025/A09_2025-Security_Logging_and_Alerting_Failures/>
- ASVS chapter: V16 Security Logging and Error Handling
- OWASP Cheat Sheets: [Logging](https://cheatsheetseries.owasp.org/cheatsheets/Logging_Cheat_Sheet.html), [Application Logging Vocabulary](https://cheatsheetseries.owasp.org/cheatsheets/Application_Logging_Vocabulary_Cheat_Sheet.html)

<details>
<summary>Full list of the 5 mapped CWEs</summary>

- [CWE-117](https://cwe.mitre.org/data/definitions/117.html): Improper Output Neutralization for Logs
- [CWE-221](https://cwe.mitre.org/data/definitions/221.html): Information Loss or Omission
- [CWE-223](https://cwe.mitre.org/data/definitions/223.html): Omission of Security-relevant Information
- [CWE-532](https://cwe.mitre.org/data/definitions/532.html): Insertion of Sensitive Information into Log File
- [CWE-778](https://cwe.mitre.org/data/definitions/778.html): Insufficient Logging

Source: [OWASP Top 10:2025](https://top10.owasp.org/2025/A09_2025-Security_Logging_and_Alerting_Failures/).

</details>
