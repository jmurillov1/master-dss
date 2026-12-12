---
title: A07:2025 Authentication Failures
description: Authentication failures.
sidebar:
  order: 7
---

Everything about how the application identifies the user and verifies they really are who they claim to be.

## 2025 metrics

| CWEs | Incidence max / avg | Coverage max / avg | Exploit / impact | Occurrences | CVEs |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 36 | 15.80% / 2.92% | 100.00% / 37.14% | 7.69 / 4.44 | 1,120,673 | 7,147 |

## Included CWEs

- `CWE-287`: improper authentication.
- `CWE-297`: improper validation of the certificate.
- `CWE-384`: session fixation.

## Am I vulnerable?

- It allows automated attacks such as brute force or *credential stuffing*.
- It allows default, weak or known passwords (`Password1`, `admin/admin`).
- It uses weak credential recovery processes (knowledge-based answers).
- It stores passwords in plain text, reversibly encrypted or with weak *hashes*.
- It does not invalidate session identifiers properly.

## How to prevent it

- Implement multi-factor authentication (MFA) wherever possible.
- Do not deploy with default credentials, especially administrative accounts.
- Align password length, complexity and rotation policies with **NIST SP 800-63B**.
- Protect registration, credential recovery and APIs against account enumeration.

## Attack scenario: credential stuffing

Automated use of lists of usernames and passwords leaked from other sites to get into accounts where users reuse their credentials.

## Relation to ASVS

Chapters **V6 Authentication** and **V7 Session Management**; example controls in [requirements with ASVS](../../secure-lifecycle/security-requirements-asvs/). Same position (#7) as in 2021, with a simplified name.

## According to the official OWASP page

**Additional measures from the official page:**

- Encourage the use of password managers.
- Check passwords against lists of common and breached passwords.
- Rate-limit failed login attempts and alert on them.
- Use a server-side session manager that issues fresh random identifiers after login.
- Rely on a proven authentication system and validate the `aud`, `iss` and scopes of JWTs.

**Go deeper:**

- Official page: <https://top10.owasp.org/2025/A07_2025-Authentication_Failures/>
- ASVS chapter: V6 Authentication, V7 Session Management (per the mapping on this site)
- OWASP Cheat Sheets: [Authentication](https://cheatsheetseries.owasp.org/cheatsheets/Authentication_Cheat_Sheet.html)

<details>
<summary>Full list of the 36 mapped CWEs</summary>

- [CWE-258](https://cwe.mitre.org/data/definitions/258.html): Empty Password in Configuration File
- [CWE-259](https://cwe.mitre.org/data/definitions/259.html): Use of Hard-coded Password
- [CWE-287](https://cwe.mitre.org/data/definitions/287.html): Improper Authentication
- [CWE-288](https://cwe.mitre.org/data/definitions/288.html): Authentication Bypass Using an Alternate Path or Channel
- [CWE-289](https://cwe.mitre.org/data/definitions/289.html): Authentication Bypass by Alternate Name
- [CWE-290](https://cwe.mitre.org/data/definitions/290.html): Authentication Bypass by Spoofing
- [CWE-291](https://cwe.mitre.org/data/definitions/291.html): Reliance on IP Address for Authentication
- [CWE-293](https://cwe.mitre.org/data/definitions/293.html): Using Referer Field for Authentication
- [CWE-294](https://cwe.mitre.org/data/definitions/294.html): Authentication Bypass by Capture-replay
- [CWE-295](https://cwe.mitre.org/data/definitions/295.html): Improper Certificate Validation
- [CWE-297](https://cwe.mitre.org/data/definitions/297.html): Improper Validation of Certificate with Host Mismatch
- [CWE-298](https://cwe.mitre.org/data/definitions/298.html): Improper Validation of Certificate Expiration
- [CWE-299](https://cwe.mitre.org/data/definitions/299.html): Improper Check for Certificate Revocation
- [CWE-300](https://cwe.mitre.org/data/definitions/300.html): Channel Accessible by Non-Endpoint
- [CWE-302](https://cwe.mitre.org/data/definitions/302.html): Authentication Bypass by Assumed-Immutable Data
- [CWE-303](https://cwe.mitre.org/data/definitions/303.html): Incorrect Implementation of Authentication Algorithm
- [CWE-304](https://cwe.mitre.org/data/definitions/304.html): Missing Critical Step in Authentication
- [CWE-305](https://cwe.mitre.org/data/definitions/305.html): Authentication Bypass by Primary Weakness
- [CWE-306](https://cwe.mitre.org/data/definitions/306.html): Missing Authentication for Critical Function
- [CWE-307](https://cwe.mitre.org/data/definitions/307.html): Improper Restriction of Excessive Authentication Attempts
- [CWE-308](https://cwe.mitre.org/data/definitions/308.html): Use of Single-factor Authentication
- [CWE-309](https://cwe.mitre.org/data/definitions/309.html): Use of Password System for Primary Authentication
- [CWE-346](https://cwe.mitre.org/data/definitions/346.html): Origin Validation Error
- [CWE-350](https://cwe.mitre.org/data/definitions/350.html): Reliance on Reverse DNS Resolution for a Security-Critical Action
- [CWE-384](https://cwe.mitre.org/data/definitions/384.html): Session Fixation
- [CWE-521](https://cwe.mitre.org/data/definitions/521.html): Weak Password Requirements
- [CWE-613](https://cwe.mitre.org/data/definitions/613.html): Insufficient Session Expiration
- [CWE-620](https://cwe.mitre.org/data/definitions/620.html): Unverified Password Change
- [CWE-640](https://cwe.mitre.org/data/definitions/640.html): Weak Password Recovery Mechanism for Forgotten Password
- [CWE-798](https://cwe.mitre.org/data/definitions/798.html): Use of Hard-coded Credentials
- [CWE-940](https://cwe.mitre.org/data/definitions/940.html): Improper Verification of Source of a Communication Channel
- [CWE-941](https://cwe.mitre.org/data/definitions/941.html): Incorrectly Specified Destination in a Communication Channel
- [CWE-1390](https://cwe.mitre.org/data/definitions/1390.html): Weak Authentication
- [CWE-1391](https://cwe.mitre.org/data/definitions/1391.html): Use of Weak Credentials
- [CWE-1392](https://cwe.mitre.org/data/definitions/1392.html): Use of Default Credentials
- [CWE-1393](https://cwe.mitre.org/data/definitions/1393.html): Use of Default Password

Source: [OWASP Top 10:2025](https://top10.owasp.org/2025/A07_2025-Authentication_Failures/).

</details>
