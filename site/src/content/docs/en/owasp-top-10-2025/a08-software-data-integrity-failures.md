---
title: A08:2025 Software or Data Integrity Failures
description: Software or data integrity failures.
sidebar:
  order: 8
---

One of the categories with the highest weighted impact. It concerns code and infrastructure that do not protect against integrity violations.

## 2025 metrics

14 CWEs mapped · max incidence rate 8.98% · average 2.75% · average weighted exploit 7.11 · average weighted impact 4.79 · max coverage 78.52% · average coverage 45.49% · 501,327 occurrences · 3,331 CVEs.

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
