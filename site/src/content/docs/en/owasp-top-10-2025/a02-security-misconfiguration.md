---
title: A02:2025 Security Misconfiguration
description: Security misconfiguration, CIS and XXE.
sidebar:
  order: 2
---

Rises to position #2 in 2025 (it was #5).

## 2025 metrics

16 CWEs mapped · max incidence rate 27.70% · average 3.00% · 719,084 occurrences · 1,375 CVEs.

## Included CWEs

- `CWE-16`: Configuration.
- `CWE-611`: Improper Restriction of XML External Entity Reference (XXE).

## Am I vulnerable?

- Unnecessary features are enabled or installed.
- Default accounts are enabled with unchanged passwords.
- Error handling reveals *stack traces* or overly informative messages.
- Servers, frameworks, libraries and databases lack secure settings.

## How to prevent it

- A repeatable *hardening* process to deploy locked-down environments.
- A minimal platform, without unnecessary features, samples or documentation.
- An automated process that verifies the effectiveness of configurations in all environments.

## Center for Internet Security (CIS)

- **CIS Controls v8.1:** 18 critical best-practice controls (for example, Control 04 *Secure Configuration of Enterprise Assets and Software* and Control 16 *Application Software Security*).
- **CIS Benchmarks:** secure configuration (*hardening*) guides and preconfigured images.

## Attack scenario: CWE-611 (overlong XML documents)

**Attack:** a denial of service (DoS) that hits **availability**, using XML files with recursive or deeply nested entities that slow or crash *parsing*.

**Mitigation in Java (JAXP Security Guide):** configure the `SecurityManager` and strict limits on the parser (`SAXParser` / `SAXParserFactory`):

- `maxElementDepth` (for example a limit of `10`; exceeding it throws `SAXParseException: JAXP00010006`).
- `entityExpansionLimit`, `maxOccurLimit`, `totalEntitySizeLimit`, `maxGeneralEntitySizeLimit`, `maxParameterEntitySizeLimit`.

## Relation to ASVS

Chapter **V13 Configuration** (level 1: `13.4.1`; level 2: `13.4.2`, `13.4.3`, `13.4.4`, `13.2.3`).
