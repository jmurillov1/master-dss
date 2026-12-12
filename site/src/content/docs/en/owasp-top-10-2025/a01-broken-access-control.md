---
title: A01:2025 Broken Access Control
description: Broken access control, including SSRF.
sidebar:
  order: 1
---

## 2025 metrics

| CWEs | Incidence max / avg | Coverage max / avg | Exploit / impact | Occurrences | CVEs |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 40 | 20.15% / 3.74% | 100.00% / 42.93% | 7.04 / 3.84 | 1,839,701 | 32,654 |

## Notable CWEs

- `CWE-200`: exposure of sensitive information to an unauthorized actor.
- `CWE-201`: insertion of sensitive information into sent data.
- `CWE-352`: cross-site request forgery (CSRF).
- `CWE-918`: server-side request forgery (SSRF).

## Signs of vulnerability

Violation of least privilege, bypassed checks, viewing or editing someone else's account (IDOR), APIs without control on `POST`/`PUT`/`DELETE`, privilege escalation, metadata manipulation and misconfigured CORS.

## Prevention

- Deny by default.
- Use reusable access control mechanisms.
- Disable directory listing.
- Log failures and alert.
- Invalidate session identifiers on the server at logout.

## Code example

Hard-coded roles (vulnerable):

```java
if (user.hasRole("ADMIN") || user.hasRole("MANAGER")) {
    deleteAccount();
}
```

Granular permissions (recommended):

```java
if (user.hasAccess("DELETE_ACCOUNT")) {
    deleteAccount();
}
```

## SSRF (CWE-918) within A01

The server reaches internal or external resources the user should not reach. Common vectors:

| Vector | What is sought |
| --- | --- |
| `http://127.0.0.1/admin` | Local administration panels. |
| `http://192.168.1.10:8080` | Internal network services not exposed to the Internet. |
| `http://169.254.169.254/latest/meta-data/` | Cloud metadata (AWS, GCP, Azure) to obtain temporary credentials. |
| `file:///etc/passwd` | Reading local files if the library accepts the `file://` scheme. |

**Mitigation:** an *allowlist* of trusted domains with strict, case-sensitive verification.

## Relation to ASVS

Chapter **V8 Authorization** (level 1: `8.2.1`, `8.2.2`, `8.3.1`; levels 2 and 3: `8.2.3`, `8.4.2`).

## According to the official OWASP page

**Additional measures from the official page:**

- Implement access control once and reuse it across the whole application.
- Enforce record ownership: each user only operates on their own data.
- Enforce business limits in the domain models.
- Rate-limit API and controller access, and use short-lived JWTs.
- Test access control with unit and integration tests.

**Go deeper:**

- Official page: <https://top10.owasp.org/2025/A01_2025-Broken_Access_Control/>
- ASVS chapter: V8 Authorization
- OWASP Cheat Sheets: [Authorization](https://cheatsheetseries.owasp.org/cheatsheets/Authorization_Cheat_Sheet.html)

<details>
<summary>Full list of the 40 mapped CWEs</summary>

- [CWE-22](https://cwe.mitre.org/data/definitions/22.html): Path Traversal
- [CWE-23](https://cwe.mitre.org/data/definitions/23.html): Relative Path Traversal
- [CWE-36](https://cwe.mitre.org/data/definitions/36.html): Absolute Path Traversal
- [CWE-59](https://cwe.mitre.org/data/definitions/59.html): Link Following
- [CWE-61](https://cwe.mitre.org/data/definitions/61.html): UNIX Symbolic Link (Symlink) Following
- [CWE-65](https://cwe.mitre.org/data/definitions/65.html): Windows Hard Link
- [CWE-200](https://cwe.mitre.org/data/definitions/200.html): Exposure of Sensitive Information to an Unauthorized Actor
- [CWE-201](https://cwe.mitre.org/data/definitions/201.html): Exposure of Sensitive Information Through Sent Data
- [CWE-219](https://cwe.mitre.org/data/definitions/219.html): Storage of File with Sensitive Data Under Web Root
- [CWE-276](https://cwe.mitre.org/data/definitions/276.html): Incorrect Default Permissions
- [CWE-281](https://cwe.mitre.org/data/definitions/281.html): Improper Preservation of Permissions
- [CWE-282](https://cwe.mitre.org/data/definitions/282.html): Improper Ownership Management
- [CWE-283](https://cwe.mitre.org/data/definitions/283.html): Unverified Ownership
- [CWE-284](https://cwe.mitre.org/data/definitions/284.html): Improper Access Control
- [CWE-285](https://cwe.mitre.org/data/definitions/285.html): Improper Authorization
- [CWE-352](https://cwe.mitre.org/data/definitions/352.html): Cross-Site Request Forgery (CSRF)
- [CWE-359](https://cwe.mitre.org/data/definitions/359.html): Exposure of Private Personal Information to an Unauthorized Actor
- [CWE-377](https://cwe.mitre.org/data/definitions/377.html): Insecure Temporary File
- [CWE-379](https://cwe.mitre.org/data/definitions/379.html): Creation of Temporary File in Directory with Insecure Permissions
- [CWE-402](https://cwe.mitre.org/data/definitions/402.html): Transmission of Private Resources into a New Sphere ('Resource Leak')
- [CWE-424](https://cwe.mitre.org/data/definitions/424.html): Improper Protection of Alternate Path
- [CWE-425](https://cwe.mitre.org/data/definitions/425.html): Direct Request ('Forced Browsing')
- [CWE-441](https://cwe.mitre.org/data/definitions/441.html): Unintended Proxy or Intermediary ('Confused Deputy')
- [CWE-497](https://cwe.mitre.org/data/definitions/497.html): Exposure of Sensitive System Information to an Unauthorized Control Sphere
- [CWE-538](https://cwe.mitre.org/data/definitions/538.html): Insertion of Sensitive Information into Externally-Accessible File or Directory
- [CWE-540](https://cwe.mitre.org/data/definitions/540.html): Inclusion of Sensitive Information in Source Code
- [CWE-548](https://cwe.mitre.org/data/definitions/548.html): Exposure of Information Through Directory Listing
- [CWE-552](https://cwe.mitre.org/data/definitions/552.html): Files or Directories Accessible to External Parties
- [CWE-566](https://cwe.mitre.org/data/definitions/566.html): Authorization Bypass Through User-Controlled SQL Primary Key
- [CWE-601](https://cwe.mitre.org/data/definitions/601.html): URL Redirection to Untrusted Site ('Open Redirect')
- [CWE-615](https://cwe.mitre.org/data/definitions/615.html): Inclusion of Sensitive Information in Source Code Comments
- [CWE-639](https://cwe.mitre.org/data/definitions/639.html): Authorization Bypass Through User-Controlled Key
- [CWE-668](https://cwe.mitre.org/data/definitions/668.html): Exposure of Resource to Wrong Sphere
- [CWE-732](https://cwe.mitre.org/data/definitions/732.html): Incorrect Permission Assignment for Critical Resource
- [CWE-749](https://cwe.mitre.org/data/definitions/749.html): Exposed Dangerous Method or Function
- [CWE-862](https://cwe.mitre.org/data/definitions/862.html): Missing Authorization
- [CWE-863](https://cwe.mitre.org/data/definitions/863.html): Incorrect Authorization
- [CWE-918](https://cwe.mitre.org/data/definitions/918.html): Server-Side Request Forgery (SSRF)
- [CWE-922](https://cwe.mitre.org/data/definitions/922.html): Insecure Storage of Sensitive Information
- [CWE-1275](https://cwe.mitre.org/data/definitions/1275.html): Sensitive Cookie with Improper SameSite Attribute

Source: [OWASP Top 10:2025](https://top10.owasp.org/2025/A01_2025-Broken_Access_Control/).

</details>
