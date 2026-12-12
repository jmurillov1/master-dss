---
title: A02:2025 Security Misconfiguration
description: Security misconfiguration, CIS and XXE.
sidebar:
  order: 2
---

Rises to position #2 in 2025 (it was #5).

## 2025 metrics

| CWEs | Incidence max / avg | Coverage max / avg | Exploit / impact | Occurrences | CVEs |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 16 | 27.70% / 3.00% | 100.00% / 52.35% | 7.96 / 3.97 | 719,084 | 1,375 |

## Included CWEs

- `CWE-16`: Configuration.
- `CWE-611`: Improper Restriction of XML External Entity Reference (XXE).

## Am I vulnerable?

- Unnecessary features are enabled or installed.
- Default accounts are enabled with unchanged passwords.
- Error handling reveals *stack traces* or overly informative messages.
- Servers, frameworks, libraries and databases lack secure settings.

## How to prevent it

- A repeatable *hardening* process to deploy locked-down environments.
- A minimal platform, without unnecessary features, samples or documentation.
- An automated process that verifies the effectiveness of configurations in all environments.

## Center for Internet Security (CIS)

- **CIS Controls v8.1:** 18 critical best-practice controls (for example, Control 04 *Secure Configuration of Enterprise Assets and Software* and Control 16 *Application Software Security*).
- **CIS Benchmarks:** secure configuration (*hardening*) guides and preconfigured images.

## Attack scenario: CWE-611 (overlong XML documents)

**Attack:** a denial of service (DoS) that hits **availability**, using XML files with recursive or deeply nested entities that slow or crash *parsing*.

**Mitigation in Java (JAXP Security Guide):** configure the `SecurityManager` and strict limits on the parser (`SAXParser` / `SAXParserFactory`):

- `maxElementDepth` (for example a limit of `10`; exceeding it throws `SAXParseException: JAXP00010006`).
- `entityExpansionLimit`, `maxOccurLimit`, `totalEntitySizeLimit`, `maxGeneralEntitySizeLimit`, `maxParameterEntitySizeLimit`.

## Relation to ASVS

Chapter **V13 Configuration** (level 1: `13.4.1`; level 2: `13.4.2`, `13.4.3`, `13.4.4`, `13.2.3`).

## According to the official OWASP page

**Additional measures from the official page:**

- Keep configurations identical across environments, with different credentials in each.
- Review and update configurations as part of patch management.
- Use a segmented architecture and send security headers.
- Centralize error handling.
- Prefer identity federation or short-lived credentials over static secrets.

**Go deeper:**

- Official page: <https://top10.owasp.org/2025/A02_2025-Security_Misconfiguration/>
- ASVS chapter: V13 Configuration

<details>
<summary>Full list of the 16 mapped CWEs</summary>

- [CWE-5](https://cwe.mitre.org/data/definitions/5.html): J2EE Misconfiguration: Data Transmission Without Encryption
- [CWE-11](https://cwe.mitre.org/data/definitions/11.html): ASP.NET Misconfiguration: Creating Debug Binary
- [CWE-13](https://cwe.mitre.org/data/definitions/13.html): ASP.NET Misconfiguration: Password in Configuration File
- [CWE-15](https://cwe.mitre.org/data/definitions/15.html): External Control of System or Configuration Setting
- [CWE-16](https://cwe.mitre.org/data/definitions/16.html): Configuration
- [CWE-260](https://cwe.mitre.org/data/definitions/260.html): Password in Configuration File
- [CWE-315](https://cwe.mitre.org/data/definitions/315.html): Cleartext Storage of Sensitive Information in a Cookie
- [CWE-489](https://cwe.mitre.org/data/definitions/489.html): Active Debug Code
- [CWE-526](https://cwe.mitre.org/data/definitions/526.html): Exposure of Sensitive Information Through Environmental Variables
- [CWE-547](https://cwe.mitre.org/data/definitions/547.html): Use of Hard-coded, Security-relevant Constants
- [CWE-611](https://cwe.mitre.org/data/definitions/611.html): Improper Restriction of XML External Entity Reference
- [CWE-614](https://cwe.mitre.org/data/definitions/614.html): Sensitive Cookie in HTTPS Session Without 'Secure' Attribute
- [CWE-776](https://cwe.mitre.org/data/definitions/776.html): Improper Restriction of Recursive Entity References in DTDs ('XML Entity Expansion')
- [CWE-942](https://cwe.mitre.org/data/definitions/942.html): Permissive Cross-domain Policy with Untrusted Domains
- [CWE-1004](https://cwe.mitre.org/data/definitions/1004.html): Sensitive Cookie Without 'HttpOnly' Flag
- [CWE-1174](https://cwe.mitre.org/data/definitions/1174.html): ASP.NET Misconfiguration: Improper Model Validation

Source: [OWASP Top 10:2025](https://top10.owasp.org/2025/A02_2025-Security_Misconfiguration/).

</details>
