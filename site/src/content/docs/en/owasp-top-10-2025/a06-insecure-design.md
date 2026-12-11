---
title: A06:2025 Insecure Design
description: Insecure design.
sidebar:
  order: 6
---

Risks from design and architecture flaws, with emphasis on threat modeling, secure design patterns and reference architectures.

## 2025 metrics

39 CWEs mapped · max incidence rate 22.18% · average 1.86% · average weighted exploit 6.96 · average weighted impact 4.05 · max coverage 88.76% · average coverage 35.18% · 729,882 occurrences · 7,647 CVEs.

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
