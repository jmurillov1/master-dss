---
title: OWASP Top 10:2025
description: What OWASP is, the difference between Top 10, CWE and CVE, and the changes from 2017 to 2025.
sidebar:
  order: 0
---

## OWASP, CWE and CVE

| Term | What it is | Question it answers | Example |
| --- | --- | --- | --- |
| **OWASP Top 10** | A risk category grouping the root cause. | **Where** the risks are. | A05 Injection |
| **CWE** | A concrete technical weakness in code or design. | **What** failed. | CWE-89, SQL Injection |
| **CVE** | A real vulnerability case in a specific product. | What the **real impact** was. | CVE-2024-5184, Prompt Injection in EmailGPT |

OWASP (*Open Web Application Security Project*) is a non-profit foundation working to improve software security.

## The ten 2025 categories

| # | Category | Page |
| --- | --- | --- |
| A01 | Broken Access Control (includes SSRF) | [View](a01-broken-access-control/) |
| A02 | Security Misconfiguration | [View](a02-security-misconfiguration/) |
| A03 | Software Supply Chain Failures | [View](a03-software-supply-chain-failures/) |
| A04 | Cryptographic Failures | [View](a04-cryptographic-failures/) |
| A05 | Injection | [View](a05-injection/) |
| A06 | Insecure Design | [View](a06-insecure-design/) |
| A07 | Authentication Failures | [View](a07-authentication-failures/) |
| A08 | Software or Data Integrity Failures | [View](a08-software-data-integrity-failures/) |
| A09 | Logging & Alerting Failures | [View](a09-logging-alerting-failures/) |
| A10 | Mishandling of Exceptional Conditions | [View](a10-mishandling-exceptional-conditions/) |

Each page includes 2025 metrics, CWEs, how to prevent it and an attack scenario. To relate them to ASVS, see the [mapping](../secure-lifecycle/security-requirements-asvs/); for real attack vectors, see [vectors and trends](../fundamentals/attack-vectors/).

## Methodology and how to read the metrics

The 2025 edition is the eighth Top 10. It combines data from more than 2.8 million applications contributed by security organizations with a community survey: eight categories are chosen from the data and two from the survey (A03, supply chain, was the top-ranked one: half of the respondents put it first). The ten categories group 248 CWEs.

| Column | What it measures |
| --- | --- |
| **Incidence max / avg** | Incidence rate: percentage of tested applications with at least one instance of any CWE in the category (maximum and average across its CWEs). |
| **Coverage max / avg** | Coverage: percentage of applications that organizations tested for those CWEs. |
| **Exploit / impact** | Weighted average exploitability and impact scores, taken from the CVSS v2 and v3 of the associated CVEs. |
| **Occurrences / CVEs** | Total reported instances and CVEs assigned to the category's CWEs. |

| # | Category | CWEs | Max inc. | Occurrences | CVEs |
| --- | --- | ---: | ---: | ---: | ---: |
| A01 | [Broken Access Control](a01-broken-access-control/) | 40 | 20.15% | 1,839,701 | 32,654 |
| A02 | [Security Misconfiguration](a02-security-misconfiguration/) | 16 | 27.70% | 719,084 | 1,375 |
| A03 | [Software Supply Chain Failures](a03-software-supply-chain-failures/) | 6 | 9.56% | 215,248 | 11 |
| A04 | [Cryptographic Failures](a04-cryptographic-failures/) | 32 | 13.77% | 1,665,348 | 2,185 |
| A05 | [Injection](a05-injection/) | 37 | 13.77% | 1,404,249 | 62,445 |
| A06 | [Insecure Design](a06-insecure-design/) | 39 | 22.18% | 729,882 | 7,647 |
| A07 | [Authentication Failures](a07-authentication-failures/) | 36 | 15.80% | 1,120,673 | 7,147 |
| A08 | [Software or Data Integrity Failures](a08-software-data-integrity-failures/) | 14 | 8.98% | 501,327 | 3,331 |
| A09 | [Logging & Alerting Failures](a09-logging-alerting-failures/) | 5 | 11.33% | 260,288 | 723 |
| A10 | [Mishandling of Exceptional Conditions](a10-mishandling-exceptional-conditions/) | 24 | 20.67% | 769,581 | 3,416 |

*Source: [OWASP Top 10:2025](https://top10.owasp.org/2025/) and its [introduction](https://top10.owasp.org/2025/0x00_2025-Introduction/).*

## Changes between 2017 and 2021

| OWASP 2017 | OWASP 2021 |
| --- | --- |
| A01 Injection | A03 Injection |
| A02 Broken Authentication | A07 Identification and Authentication Failures |
| A03 Sensitive Data Exposure | A02 Cryptographic Failures |
| A04 XML External Entities (XXE) | A05 Security Misconfiguration |
| A05 Broken Access Control | A01 Broken Access Control |
| A06 Security Misconfiguration | A05 Security Misconfiguration |
| A07 Cross-Site Scripting (XSS) | A03 Injection |
| A08 Insecure Deserialization | A08 Software and Data Integrity Failures |
| A09 Using Components with Known Vulnerabilities | A06 Vulnerable and Outdated Components |
| A10 Insufficient Logging & Monitoring | A09 Security Logging and Monitoring Failures |
| *(new)* | A04 Insecure Design |
| *(new)* | A10 Server-Side Request Forgery (SSRF) |

## Changes between 2021 and 2025

| OWASP 2021 | OWASP 2025 | Change |
| --- | --- | --- |
| A01 Broken Access Control | A01 Broken Access Control | Stays at #1; absorbs SSRF |
| A02 Cryptographic Failures | A04 Cryptographic Failures | Drops from #2 to #4 |
| A03 Injection | A05 Injection | Drops from #3 to #5 |
| A04 Insecure Design | A06 Insecure Design | Drops from #4 to #6 |
| A05 Security Misconfiguration | A02 Security Misconfiguration | Rises from #5 to #2 |
| A06 Vulnerable and Outdated Components | A03 Software Supply Chain Failures | Broadened and rises to #3 |
| A07 Identification and Authentication Failures | A07 Authentication Failures | Same position; simplified name |
| A08 Software and Data Integrity Failures | A08 Software or Data Integrity Failures | Same position |
| A09 Security Logging and Monitoring Failures | A09 Logging & Alerting Failures | Same position; emphasis on alerting |
| A10 Server-Side Request Forgery (SSRF) | *(merged into A01)* | Merged into A01 |
| *(new)* | A10 Mishandling of Exceptional Conditions | New category |

### Three key changes

1. **Supply chain (A03):** control where libraries, build tools and updates come from.
2. **Exception handling (A10):** a new category covering errors that leave the system open or reveal internal information.
3. **Configuration and consolidation:** Security Misconfiguration rises to #2 and SSRF is merged into access control (A01).
