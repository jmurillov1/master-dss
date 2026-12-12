---
title: A10:2025 Mishandling of Exceptional Conditions
description: Mishandling of exceptional conditions.
sidebar:
  order: 10
---

**A new category in 2025.** It happens when the application does not properly handle errors, exceptions or resource limits and leaves the system in an unsafe state, for example granting access after an authorization error or revealing internal details.

## 2025 metrics

| CWEs | Incidence max / avg | Coverage max / avg | Exploit / impact | Occurrences | CVEs |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 24 | 20.67% / 2.95% | 100.00% / 37.95% | 7.11 / 3.81 | 769,581 | 3,416 |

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

## According to the official OWASP page

**Additional measures from the official page:**

- Plan for exceptions and catch them where they occur.
- Add a global exception handler as a safety net.
- Roll back transactions and fail closed.
- Apply rate limits and resource quotas.
- Include exception handling in threat modeling and testing.

**Go deeper:**

- Official page: <https://top10.owasp.org/2025/A10_2025-Mishandling_of_Exceptional_Conditions/>
- ASVS chapter: V16 Security Logging and Error Handling (V16.5, error handling)
- OWASP Cheat Sheets: [Error Handling](https://cheatsheetseries.owasp.org/cheatsheets/Error_Handling_Cheat_Sheet.html), [Logging](https://cheatsheetseries.owasp.org/cheatsheets/Logging_Cheat_Sheet.html)

<details>
<summary>Full list of the 24 mapped CWEs</summary>

- [CWE-209](https://cwe.mitre.org/data/definitions/209.html): Generation of Error Message Containing Sensitive Information
- [CWE-215](https://cwe.mitre.org/data/definitions/215.html): Insertion of Sensitive Information Into Debugging Code
- [CWE-234](https://cwe.mitre.org/data/definitions/234.html): Failure to Handle Missing Parameter
- [CWE-235](https://cwe.mitre.org/data/definitions/235.html): Improper Handling of Extra Parameters
- [CWE-248](https://cwe.mitre.org/data/definitions/248.html): Uncaught Exception
- [CWE-252](https://cwe.mitre.org/data/definitions/252.html): Unchecked Return Value
- [CWE-274](https://cwe.mitre.org/data/definitions/274.html): Improper Handling of Insufficient Privileges
- [CWE-280](https://cwe.mitre.org/data/definitions/280.html): Improper Handling of Insufficient Permissions or Privileges
- [CWE-369](https://cwe.mitre.org/data/definitions/369.html): Divide By Zero
- [CWE-390](https://cwe.mitre.org/data/definitions/390.html): Detection of Error Condition Without Action
- [CWE-391](https://cwe.mitre.org/data/definitions/391.html): Unchecked Error Condition
- [CWE-394](https://cwe.mitre.org/data/definitions/394.html): Unexpected Status Code or Return Value
- [CWE-396](https://cwe.mitre.org/data/definitions/396.html): Declaration of Catch for Generic Exception
- [CWE-397](https://cwe.mitre.org/data/definitions/397.html): Declaration of Throws for Generic Exception
- [CWE-460](https://cwe.mitre.org/data/definitions/460.html): Improper Cleanup on Thrown Exception
- [CWE-476](https://cwe.mitre.org/data/definitions/476.html): NULL Pointer Dereference
- [CWE-478](https://cwe.mitre.org/data/definitions/478.html): Missing Default Case in Multiple Condition Expression
- [CWE-484](https://cwe.mitre.org/data/definitions/484.html): Omitted Break Statement in Switch
- [CWE-550](https://cwe.mitre.org/data/definitions/550.html): Server-generated Error Message Containing Sensitive Information
- [CWE-636](https://cwe.mitre.org/data/definitions/636.html): Not Failing Securely ('Failing Open')
- [CWE-703](https://cwe.mitre.org/data/definitions/703.html): Improper Check or Handling of Exceptional Conditions
- [CWE-754](https://cwe.mitre.org/data/definitions/754.html): Improper Check for Unusual or Exceptional Conditions
- [CWE-755](https://cwe.mitre.org/data/definitions/755.html): Improper Handling of Exceptional Conditions
- [CWE-756](https://cwe.mitre.org/data/definitions/756.html): Missing Custom Error Page

Source: [OWASP Top 10:2025](https://top10.owasp.org/2025/A10_2025-Mishandling_of_Exceptional_Conditions/).

</details>
