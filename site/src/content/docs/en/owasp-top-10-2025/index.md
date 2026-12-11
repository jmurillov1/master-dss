---
title: OWASP Top 10:2025
description: What OWASP is, the difference between Top 10, CWE and CVE, and the changes between 2021 and 2025.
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
