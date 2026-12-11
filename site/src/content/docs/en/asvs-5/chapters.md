---
title: The 17 ASVS chapters
description: The objective of each chapter and the OWASP category it relates to.
sidebar:
  order: 1
---

| Chapter | Objective |
| --- | --- |
| **V1** Encoding and Sanitization | Prevent interpretation of untrusted data through safe APIs (parameterized queries, *auto-escaping*), contextual encoding and sanitization. |
| **V2** Validation and Business Logic | Ensure inputs meet business expectations, flows cannot be skipped and anti-automation controls exist. |
| **V3** Web Frontend Security | Protect browser-based applications against XSS, CSRF, cookie session hijacking, *clickjacking* and origin abuse. |
| **V4** API and Web Service | Secure web services, HTTP structures, GraphQL and WebSockets against *request smuggling*, header manipulation and query abuse. |
| **V5** File Handling | Mitigate risks from file upload, storage, decompression and download (RCE, *Path Traversal*, *Zip Slip*, DoS). |
| **V6** Authentication | Robust authentication against spoofing, brute force, *credential stuffing* and credential compromise. |
| **V7** Session Management | Unique, unpredictable sessions with controlled expiry and effective invalidation. |
| **V8** Authorization | Least privilege at function, object and property level, mitigating IDOR, BOLA and BOPLA. |
| **V9** Self-contained Tokens | Integrity, validity period and correct scope in self-contained tokens (JWT, SAML assertions). |
| **V10** OAuth and OIDC | Delegated authorization flows (OAuth 2.0/2.1) and federated identity (OpenID Connect). |
| **V11** Cryptography | Modern, agile cryptography with key lifecycle management and post-quantum readiness. |
| **V12** Secure Communication | Protect data in transit, to users and between services, with modern TLS and certificate validation. |
| **V13** Configuration | Secure defaults, centralized secret management and no leakage of technical information. |
| **V14** Data Protection | Classify sensitive data and protect it in transit, server cache, browser storage and metadata. |
| **V15** Secure Coding and Architecture | Manage third-party dependencies (SBOM), isolate risky components and apply defensive coding and safe concurrency. |
| **V16** Security Logging and Error Handling | Log structured security events, protect log integrity and fail securely (*fail-closed*) without revealing internal details. |
| **V17** WebRTC | Secure TURN servers, media servers (SFU/MCU) and signaling servers in real-time communications. |

## Relation to the Top 10:2025

| OWASP Top 10:2025 | ASVS chapters |
| --- | --- |
| [A01 Broken Access Control](../../owasp-top-10-2025/a01-broken-access-control/) | V8 |
| [A02 Security Misconfiguration](../../owasp-top-10-2025/a02-security-misconfiguration/) | V13 |
| [A04 Cryptographic Failures](../../owasp-top-10-2025/a04-cryptographic-failures/) | V11, V12 |
| [A05 Injection](../../owasp-top-10-2025/a05-injection/) | V1 |
| A06 Insecure Design | V2 |
| A07 Authentication Failures | V6, V7 |
| A10 Mishandling of Exceptional Conditions | V16 |

*The rows for A01, A02, A06, A07 and A10 come from the mapping in [requirements with ASVS](../../secure-lifecycle/security-requirements-asvs/); V11/V12 with A04 and V1 with A05 are inferred from each chapter's objective.*

## Appendix C: cryptography standards

- **Approved:** AES-256/192 (GCM, CCM), ChaCha20-Poly1305, AEGIS, SHA-256/384/512, SHA-3, BLAKE2/3, Argon2id, scrypt, bcrypt (cost ≥ 10), PBKDF2 (≥ 210,000 iterations with SHA-512), HKDF, ECDH, EdDSA, ECDSA, RSA-PSS (≥ 3072 bits) and the post-quantum standards FIPS-203, FIPS-204 and FIPS-205.
- **Legacy:** AES-128, AES-CBC (only with *Encrypt-then-MAC*), SHA-1, HMAC-SHA-1.
- **Prohibited:** DES, 3DES, RC4, Blowfish, IDEA, AES-ECB, MD4, MD5, CRC, RSA-PKCS#1 v1.5, DSA.
