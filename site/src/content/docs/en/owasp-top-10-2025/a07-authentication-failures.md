---
title: A07:2025 Authentication Failures
description: Authentication failures.
sidebar:
  order: 7
---

Everything about how the application identifies the user and verifies they really are who they claim to be.

## 2025 metrics

36 CWEs mapped · max incidence rate 15.80% · average 2.92% · average weighted exploit 7.69 · average weighted impact 4.44 · max coverage 100% · average coverage 37.14% · 1,120,673 occurrences · 7,147 CVEs.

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
