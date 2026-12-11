---
title: A10:2025 Mishandling of Exceptional Conditions
description: Mishandling of exceptional conditions.
sidebar:
  order: 10
---

**A new category in 2025.** It happens when the application does not properly handle errors, exceptions or resource limits and leaves the system in an unsafe state, for example granting access after an authorization error or revealing internal details.

## 2025 metrics

24 CWEs mapped · max incidence rate 20.67% · average 2.95% · average weighted exploit 7.11 · average weighted impact 3.81 · max coverage 100% · average coverage 37.95% · 769,581 occurrences · 3,416 CVEs.

## Included CWEs

- `CWE-209`: error messages with sensitive information.
- `CWE-636`: not failing securely (*fail-open*).
- `CWE-755`: improper handling of exceptional conditions.

## Am I vulnerable?

- Error messages show stack traces, queries or internal paths.
- An authentication or authorization failure leaves the session open.
- Unbounded requests exhaust server resources.
- There are empty `catch` blocks or the code keeps running after an error.
- Behavior under failures of external dependencies is not tested.

## How to prevent it

- Define a safe default state: when in doubt, deny (*fail-closed*).
- Show generic messages to the user and log the technical detail only on the server.
- Handle every exception explicitly, with concrete actions.
- Use transactions with *rollback* to avoid half-done operations.
- Test error scenarios and dependency failures automatically.

## Attack scenario

`CVE-2025-47813` (Wing FTP Server < 7.4.4): sending an excessively long `UID` cookie to `loginok.html` makes the server respond with an error that exposes the full installation path of the application. *Fix:* upgrade to version 7.4.4 or later.

## Relation to other topics

ASVS chapter **V16 Security Logging and Error Handling** (section `V16.5`) and the [fail securely](../../fundamentals/secure-design-principles/) principle.
