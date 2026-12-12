---
title: A04:2025 Cryptographic Failures
description: Failures related to cryptography or its absence.
sidebar:
  order: 4
---

## 2025 metrics

| CWEs | Incidence max / avg | Coverage max / avg | Exploit / impact | Occurrences | CVEs |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 32 | 13.77% / 3.80% | 100.00% / 47.74% | 7.23 / 3.90 | 1,665,348 | 2,185 |

## Included CWEs

- `CWE-259`: use of a hard-coded password.
- `CWE-327`: broken or risky cryptographic algorithm.
- `CWE-331`: insufficient entropy.

## How to prevent it

- Classify the data that is processed, stored or transmitted.
- Encrypt all sensitive data at rest and in transit, with secure protocols.
- Avoid deprecated hash functions such as MD5 or SHA-1.
- Keep sensitive keys in an **HSM** (*Hardware Security Module*) and rotate them.
- Prepare for **post-quantum cryptography** in high-risk systems.

## Scenarios

- **Automatic database encryption** that decrypts on query: a SQL Injection attack retrieves credit cards in clear text.
- **Passwords stored with simple hashes or without *salt***: after a database leak they are exposed using *rainbow tables*.

## Digital signatures

- **Signing:** a hash of the file is computed and encrypted with the private key (for example, RSA) together with the certificate.
- **Verification:** the receiving computer recomputes the program's hash, decrypts the signature with the public key and validates the certificate against a trusted authority.

## Post-quantum cryptography

A transition recommended by the US government and NIST toward new algorithms resistant to quantum computers.

## According to the official OWASP page

**Additional measures from the official page:**

- Use TLS 1.2 or higher with HSTS for data in transit.
- Store passwords with adaptive, salted hashes; avoid MD5, SHA-1, CBC and PKCS#1 v1.5.
- Prefer authenticated encryption and cryptographically secure random number generators (CSPRNG).
- Minimize the sensitive data that is retained.

**Go deeper:**

- Official page: <https://top10.owasp.org/2025/A04_2025-Cryptographic_Failures/>
- ASVS chapter: V11 Cryptography, V12 Secure Communication, V14 Data Protection
- OWASP Cheat Sheets: [Transport Layer Security](https://cheatsheetseries.owasp.org/cheatsheets/Transport_Layer_Security_Cheat_Sheet.html), [Password Storage](https://cheatsheetseries.owasp.org/cheatsheets/Password_Storage_Cheat_Sheet.html), [Cryptographic Storage](https://cheatsheetseries.owasp.org/cheatsheets/Cryptographic_Storage_Cheat_Sheet.html), [HTTP Strict Transport Security](https://cheatsheetseries.owasp.org/cheatsheets/HTTP_Strict_Transport_Security_Cheat_Sheet.html)

<details>
<summary>Full list of the 32 mapped CWEs</summary>

- [CWE-261](https://cwe.mitre.org/data/definitions/261.html): Weak Encoding for Password
- [CWE-296](https://cwe.mitre.org/data/definitions/296.html): Improper Following of a Certificate's Chain of Trust
- [CWE-319](https://cwe.mitre.org/data/definitions/319.html): Cleartext Transmission of Sensitive Information
- [CWE-320](https://cwe.mitre.org/data/definitions/320.html): Key Management Errors
- [CWE-321](https://cwe.mitre.org/data/definitions/321.html): Use of Hard-coded Cryptographic Key
- [CWE-322](https://cwe.mitre.org/data/definitions/322.html): Key Exchange without Entity Authentication
- [CWE-323](https://cwe.mitre.org/data/definitions/323.html): Reusing a Nonce, Key Pair in Encryption
- [CWE-324](https://cwe.mitre.org/data/definitions/324.html): Use of a Key Past its Expiration Date
- [CWE-325](https://cwe.mitre.org/data/definitions/325.html): Missing Required Cryptographic Step
- [CWE-326](https://cwe.mitre.org/data/definitions/326.html): Inadequate Encryption Strength
- [CWE-327](https://cwe.mitre.org/data/definitions/327.html): Use of a Broken or Risky Cryptographic Algorithm
- [CWE-328](https://cwe.mitre.org/data/definitions/328.html): Reversible One-Way Hash
- [CWE-329](https://cwe.mitre.org/data/definitions/329.html): Not Using a Random IV with CBC Mode
- [CWE-330](https://cwe.mitre.org/data/definitions/330.html): Use of Insufficiently Random Values
- [CWE-331](https://cwe.mitre.org/data/definitions/331.html): Insufficient Entropy
- [CWE-332](https://cwe.mitre.org/data/definitions/332.html): Insufficient Entropy in PRNG
- [CWE-334](https://cwe.mitre.org/data/definitions/334.html): Small Space of Random Values
- [CWE-335](https://cwe.mitre.org/data/definitions/335.html): Incorrect Usage of Seeds in Pseudo-Random Number Generator (PRNG)
- [CWE-336](https://cwe.mitre.org/data/definitions/336.html): Same Seed in Pseudo-Random Number Generator (PRNG)
- [CWE-337](https://cwe.mitre.org/data/definitions/337.html): Predictable Seed in Pseudo-Random Number Generator (PRNG)
- [CWE-338](https://cwe.mitre.org/data/definitions/338.html): Use of Cryptographically Weak Pseudo-Random Number Generator (PRNG)
- [CWE-340](https://cwe.mitre.org/data/definitions/340.html): Generation of Predictable Numbers or Identifiers
- [CWE-342](https://cwe.mitre.org/data/definitions/342.html): Predictable Exact Value from Previous Values
- [CWE-347](https://cwe.mitre.org/data/definitions/347.html): Improper Verification of Cryptographic Signature
- [CWE-523](https://cwe.mitre.org/data/definitions/523.html): Unprotected Transport of Credentials
- [CWE-757](https://cwe.mitre.org/data/definitions/757.html): Selection of Less-Secure Algorithm During Negotiation ('Algorithm Downgrade')
- [CWE-759](https://cwe.mitre.org/data/definitions/759.html): Use of a One-Way Hash without a Salt
- [CWE-760](https://cwe.mitre.org/data/definitions/760.html): Use of a One-Way Hash with a Predictable Salt
- [CWE-780](https://cwe.mitre.org/data/definitions/780.html): Use of RSA Algorithm without OAEP
- [CWE-916](https://cwe.mitre.org/data/definitions/916.html): Use of Password Hash With Insufficient Computational Effort
- [CWE-1240](https://cwe.mitre.org/data/definitions/1240.html): Use of a Cryptographic Primitive with a Risky Implementation
- [CWE-1241](https://cwe.mitre.org/data/definitions/1241.html): Use of Predictable Algorithm in Random Number Generator

Source: [OWASP Top 10:2025](https://top10.owasp.org/2025/A04_2025-Cryptographic_Failures/).

</details>
