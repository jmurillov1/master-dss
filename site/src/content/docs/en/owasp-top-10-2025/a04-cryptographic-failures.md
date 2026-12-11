---
title: A04:2025 Cryptographic Failures
description: Failures related to cryptography or its absence.
sidebar:
  order: 4
---

## 2025 metrics

32 CWEs mapped · max incidence rate 13.77% · average 3.80% · 1,665,348 occurrences · 2,185 CVEs.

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
