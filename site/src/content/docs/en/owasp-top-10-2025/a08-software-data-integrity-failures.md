---
title: A08:2025 Software or Data Integrity Failures
description: Software or data integrity failures.
sidebar:
  order: 8
---

One of the categories with the highest weighted impact. It concerns code and infrastructure that do not protect against integrity violations.

## 2025 metrics

| CWEs | Incidence max / avg | Coverage max / avg | Exploit / impact | Occurrences | CVEs |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 14 | 8.98% / 2.75% | 78.52% / 45.49% | 7.11 / 4.79 | 501,327 | 3,331 |

## Included CWEs

- `CWE-829`: inclusion of functionality from an untrusted source.
- `CWE-494`: download of code without integrity check.
- `CWE-502`: deserialization of untrusted data.

## Am I vulnerable?

- It depends on plugins, libraries or modules from untrusted sources, repositories or CDNs.
- It has insecure CI/CD pipelines that allow unauthorized access or malicious code insertion.
- It downloads automatic updates without verifying their integrity.

## How to prevent it

- Use digital signatures to verify that software or data comes from the expected source and was not altered (see [digital signatures](../a04-cryptographic-failures/)).
- Consume only trusted repositories and check for known vulnerabilities.
- Review code and configuration changes.
- Secure the configuration and access control of the CI/CD pipeline (related to [A03](../a03-software-supply-chain-failures/)).

## Attack scenario

Unsigned updates (`CWE-502`): home routers, set-top boxes and device firmware that apply updates without validating digital signatures.

## According to the official OWASP page

**Additional measures from the official page:**

- Do not trust serialized data that is unsigned or whose integrity is not verified.
- Where possible, use an internal, vetted repository as a mirror of external ones.

**Go deeper:**

- Official page: <https://top10.owasp.org/2025/A08_2025-Software_or_Data_Integrity_Failures/>
- OWASP Cheat Sheets: [Software Supply Chain Security](https://cheatsheetseries.owasp.org/cheatsheets/Software_Supply_Chain_Security_Cheat_Sheet.html), [Infrastructure as Code Security](https://cheatsheetseries.owasp.org/cheatsheets/Infrastructure_as_Code_Security_Cheat_Sheet.html), [Deserialization](https://cheatsheetseries.owasp.org/cheatsheets/Deserialization_Cheat_Sheet.html)

<details>
<summary>Full list of the 14 mapped CWEs</summary>

- [CWE-345](https://cwe.mitre.org/data/definitions/345.html): Insufficient Verification of Data Authenticity
- [CWE-353](https://cwe.mitre.org/data/definitions/353.html): Missing Support for Integrity Check
- [CWE-426](https://cwe.mitre.org/data/definitions/426.html): Untrusted Search Path
- [CWE-427](https://cwe.mitre.org/data/definitions/427.html): Uncontrolled Search Path Element
- [CWE-494](https://cwe.mitre.org/data/definitions/494.html): Download of Code Without Integrity Check
- [CWE-502](https://cwe.mitre.org/data/definitions/502.html): Deserialization of Untrusted Data
- [CWE-506](https://cwe.mitre.org/data/definitions/506.html): Embedded Malicious Code
- [CWE-509](https://cwe.mitre.org/data/definitions/509.html): Replicating Malicious Code (Virus or Worm)
- [CWE-565](https://cwe.mitre.org/data/definitions/565.html): Reliance on Cookies without Validation and Integrity Checking
- [CWE-784](https://cwe.mitre.org/data/definitions/784.html): Reliance on Cookies without Validation and Integrity Checking in a Security Decision
- [CWE-829](https://cwe.mitre.org/data/definitions/829.html): Inclusion of Functionality from Untrusted Control Sphere
- [CWE-830](https://cwe.mitre.org/data/definitions/830.html): Inclusion of Web Functionality from an Untrusted Source
- [CWE-915](https://cwe.mitre.org/data/definitions/915.html): Improperly Controlled Modification of Dynamically-Determined Object Attributes
- [CWE-926](https://cwe.mitre.org/data/definitions/926.html): Improper Export of Android Application Components

Source: [OWASP Top 10:2025](https://top10.owasp.org/2025/A08_2025-Software_or_Data_Integrity_Failures/).

</details>
