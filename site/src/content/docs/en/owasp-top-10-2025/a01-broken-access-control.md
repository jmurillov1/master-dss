---
title: A01:2025 Broken Access Control
description: Broken access control, including SSRF.
sidebar:
  order: 1
---

## 2025 metrics

40 CWEs mapped · max incidence rate 20.15% · average 3.74% · 1,839,701 occurrences · 32,654 CVEs.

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
