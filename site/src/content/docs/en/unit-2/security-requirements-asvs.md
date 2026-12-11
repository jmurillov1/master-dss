---
title: Security requirements with OWASP ASVS
description: How to adapt ASVS 5.0.0 to a project and its relation to the OWASP Top 10:2025.
sidebar:
  order: 4
---

**OWASP ASVS v5.0.0 (May 2025)** is a list of verifiable requirements at different severity levels, organized as *chapters (control objectives) → sections → requirements (controls)*. The full summary is in the [OWASP ASVS 5.0.0](../../asvs-5/) section.

## Example: chapter V6 (Authentication, 47 requirements)

Split by level: level 1 (13), level 2 (22), level 3 (12). Level 1 controls:

| ID | Requirement |
| --- | --- |
| `6.2.1` | Passwords of at least 8 characters (a minimum of 15 is recommended). |
| `6.2.4` | Check passwords against at least the 3,000 most common ones. |
| `6.2.5` | Allow any character composition, with no arbitrary uppercase or symbol rules. |
| `6.2.7` | Allow *paste* and external password managers. |
| `6.3.1` | Limit attempts against brute force. |
| `6.3.2` | No active default accounts (`admin`, `root`, `sa`). |
| `6.4.2` | No hints or secret questions. |

## Ten steps to adapt ASVS

1. Define the scope.
2. Choose the level.
3. Select the chapters.
4. Extract the requirements.
5. Justify the ones that do not apply.
6. Write each requirement with an ID (`v5.0.0-6.2.1`).
7. Define how to verify it.
8. Assign and prioritize.
9. Build the traceability matrix.
10. Review and version-control.

## Mapping OWASP Top 10:2025 ↔ ASVS 5.0.0

| Category | ASVS chapter | Example requirements |
| --- | --- | --- |
| A01 Broken Access Control | V8 Authorization | L1: `8.2.1`, `8.2.2`, `8.3.1` · L2/L3: `8.2.3`, `8.4.2` |
| A02 Security Misconfiguration | V13 Configuration | L1: `13.4.1` · L2: `13.4.2`, `13.4.3`, `13.4.4`, `13.2.3` |
| A06 Insecure Design | V2 Validation and Business Logic | L1: `2.1.1`, `2.2.1`, `2.2.2`, `2.3.1` · L2/L3: `2.3.3`, `2.3.4`, `2.4.1`, `2.3.5` |
| A07 Authentication Failures | V6 Authentication and V7 Session Management | — |
| A10 Mishandling of Exceptional Conditions | V16 Security Logging and Error Handling | section `V16.5` |
