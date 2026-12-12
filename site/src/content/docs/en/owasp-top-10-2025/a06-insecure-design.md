---
title: A06:2025 Insecure Design
description: Insecure design.
sidebar:
  order: 6
---

Risks from design and architecture flaws, with emphasis on threat modeling, secure design patterns and reference architectures.

## 2025 metrics

| CWEs | Incidence max / avg | Coverage max / avg | Exploit / impact | Occurrences | CVEs |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 39 | 22.18% / 1.86% | 88.76% / 35.18% | 6.96 / 4.05 | 729,882 | 7,647 |

## Included CWEs

- `CWE-209`: generation of an error message containing sensitive information.
- `CWE-256`: unprotected storage of credentials.
- `CWE-501`: trust boundary violation.
- `CWE-522`: insufficiently protected credentials.

## Am I vulnerable?

- Requirements and resources are not managed, or no security requirements are defined.
- Secure design is not part of the culture or methodology (correct flows and failure states are not determined).
- The development lifecycle does not bring in security from the start.

## How to prevent it

- Establish and use a secure development lifecycle ([SSDLC](../../secure-lifecycle/ssdlc-and-sdd/)).
- Use secure design patterns and threat modeling (see [STRIDE](../../methodologies/microsoft-sdl/)).
- Write unit and integration tests that validate that critical flows resist the threat model.
- Keep segregation across system and network layers.
- Limit resource consumption per user or service.

## Attack scenario

Credential recovery flows based on secret questions and answers. They are prohibited by NIST SP 800-63B, OWASP ASVS and the OWASP Top 10 because more than one person can know the answers; they must be removed and replaced with a secure design.

## Relation to ASVS

Chapter **V2 Validation and Business Logic** (level 1: `2.1.1`, `2.2.1`, `2.2.2`, `2.3.1`; levels 2 and 3: `2.3.3`, `2.3.4`, `2.4.1`, `2.3.5`). Change from 2021: it was A04 and drops to #6.

## According to the official OWASP page

**Additional measures from the official page:**

- Use secure design patterns and paved-road components.
- Threat model critical flows.
- Integrate security into user stories.
- Write tests for misuse cases as well as for normal use.
- Segregate tiers and, in multi-tenant systems, each tenant.

**Go deeper:**

- Official page: <https://top10.owasp.org/2025/A06_2025-Insecure_Design/>
- ASVS chapter: V2 Validation and Business Logic (per the mapping on this site)
- OWASP Cheat Sheets: [Secure Product Design](https://cheatsheetseries.owasp.org/cheatsheets/Secure_Product_Design_Cheat_Sheet.html)

<details>
<summary>Full list of the 39 mapped CWEs</summary>

- [CWE-73](https://cwe.mitre.org/data/definitions/73.html): External Control of File Name or Path
- [CWE-183](https://cwe.mitre.org/data/definitions/183.html): Permissive List of Allowed Inputs
- [CWE-256](https://cwe.mitre.org/data/definitions/256.html): Plaintext Storage of a Password (Unprotected Storage of Credentials)
- [CWE-266](https://cwe.mitre.org/data/definitions/266.html): Incorrect Privilege Assignment
- [CWE-269](https://cwe.mitre.org/data/definitions/269.html): Improper Privilege Management
- [CWE-286](https://cwe.mitre.org/data/definitions/286.html): Incorrect User Management
- [CWE-311](https://cwe.mitre.org/data/definitions/311.html): Missing Encryption of Sensitive Data
- [CWE-312](https://cwe.mitre.org/data/definitions/312.html): Cleartext Storage of Sensitive Information
- [CWE-313](https://cwe.mitre.org/data/definitions/313.html): Cleartext Storage in a File or on Disk
- [CWE-316](https://cwe.mitre.org/data/definitions/316.html): Cleartext Storage of Sensitive Information in Memory
- [CWE-362](https://cwe.mitre.org/data/definitions/362.html): Concurrent Execution using Shared Resource with Improper Synchronization ('Race Condition')
- [CWE-382](https://cwe.mitre.org/data/definitions/382.html): J2EE Bad Practices: Use of System.exit()
- [CWE-419](https://cwe.mitre.org/data/definitions/419.html): Unprotected Primary Channel
- [CWE-434](https://cwe.mitre.org/data/definitions/434.html): Unrestricted Upload of File with Dangerous Type
- [CWE-436](https://cwe.mitre.org/data/definitions/436.html): Interpretation Conflict
- [CWE-444](https://cwe.mitre.org/data/definitions/444.html): Inconsistent Interpretation of HTTP Requests ('HTTP Request Smuggling')
- [CWE-451](https://cwe.mitre.org/data/definitions/451.html): User Interface (UI) Misrepresentation of Critical Information
- [CWE-454](https://cwe.mitre.org/data/definitions/454.html): External Initialization of Trusted Variables or Data Stores
- [CWE-472](https://cwe.mitre.org/data/definitions/472.html): External Control of Assumed-Immutable Web Parameter
- [CWE-501](https://cwe.mitre.org/data/definitions/501.html): Trust Boundary Violation
- [CWE-522](https://cwe.mitre.org/data/definitions/522.html): Insufficiently Protected Credentials
- [CWE-525](https://cwe.mitre.org/data/definitions/525.html): Use of Web Browser Cache Containing Sensitive Information
- [CWE-539](https://cwe.mitre.org/data/definitions/539.html): Use of Persistent Cookies Containing Sensitive Information
- [CWE-598](https://cwe.mitre.org/data/definitions/598.html): Use of GET Request Method With Sensitive Query Strings
- [CWE-602](https://cwe.mitre.org/data/definitions/602.html): Client-Side Enforcement of Server-Side Security
- [CWE-628](https://cwe.mitre.org/data/definitions/628.html): Function Call with Incorrectly Specified Arguments
- [CWE-642](https://cwe.mitre.org/data/definitions/642.html): External Control of Critical State Data
- [CWE-646](https://cwe.mitre.org/data/definitions/646.html): Reliance on File Name or Extension of Externally-Supplied File
- [CWE-653](https://cwe.mitre.org/data/definitions/653.html): Improper Isolation or Compartmentalization
- [CWE-656](https://cwe.mitre.org/data/definitions/656.html): Reliance on Security Through Obscurity
- [CWE-657](https://cwe.mitre.org/data/definitions/657.html): Violation of Secure Design Principles
- [CWE-676](https://cwe.mitre.org/data/definitions/676.html): Use of Potentially Dangerous Function
- [CWE-693](https://cwe.mitre.org/data/definitions/693.html): Protection Mechanism Failure
- [CWE-799](https://cwe.mitre.org/data/definitions/799.html): Improper Control of Interaction Frequency
- [CWE-807](https://cwe.mitre.org/data/definitions/807.html): Reliance on Untrusted Inputs in a Security Decision
- [CWE-841](https://cwe.mitre.org/data/definitions/841.html): Improper Enforcement of Behavioral Workflow
- [CWE-1021](https://cwe.mitre.org/data/definitions/1021.html): Improper Restriction of Rendered UI Layers or Frames
- [CWE-1022](https://cwe.mitre.org/data/definitions/1022.html): Use of Web Link to Untrusted Target with window.opener Access
- [CWE-1125](https://cwe.mitre.org/data/definitions/1125.html): Excessive Attack Surface

Source: [OWASP Top 10:2025](https://top10.owasp.org/2025/A06_2025-Insecure_Design/).

</details>
