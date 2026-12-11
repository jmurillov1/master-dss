---
title: Attack vectors and trends
description: Concepts, main vectors from Verizon's 2026 DBIR and their relation to the OWASP Top 10:2025.
sidebar:
  order: 6
---

## Core concepts

| Term | Definition |
| --- | --- |
| **Attack vector** | The path, method or specific route used to carry out an attack. |
| **Incident** | Any security event that compromises the integrity, availability or confidentiality of a system. |
| **Breach** | An incident where confidential information was viewed or extracted by an unauthorized party. |
| **Initial access vector** | The attacker's first step or entry point. |
| **Incident pattern** | A group of incidents sharing the same dynamics (actor, method and affected asset). |

## Main vectors (Verizon DBIR 2026)

1. **Exploiting vulnerabilities (31%):** taking advantage of unpatched software or configuration flaws.
2. **Phishing (16%):** fake emails or messages to deceive the victim.
3. **Credential abuse (13%):** use of usernames and passwords stolen through phishing, leaks or malware.
4. **Pretexting (6%):** fake trust scenarios to manipulate the victim.
5. **Backdoor / Command & Control (C2):** malware that keeps hidden remote access.
6. **Brute force:** mass testing of password combinations.

## Relation to the OWASP Top 10:2025

| Vector (DBIR 2026) | Category | Relation |
| --- | --- | --- |
| Exploiting vulnerabilities | [A03](../../owasp-top-10-2025/a03-software-supply-chain-failures/) Supply chain | Components with known or unpatched flaws as an entry route. |
| Exploiting vulnerabilities | [A05](../../owasp-top-10-2025/a05-injection/) Injection | Typical cases such as SQL Injection. |
| Credential abuse | [A07](../../owasp-top-10-2025/a07-authentication-failures/) Authentication | Weak passwords, missing MFA and poorly managed sessions. |
| Brute force and password dumping | [A07](../../owasp-top-10-2025/a07-authentication-failures/) Authentication | Exploiting weak or reused passwords. |
| Misconfigured remote desktop, VPN and RDP | [A02](../../owasp-top-10-2025/a02-security-misconfiguration/) Misconfiguration | Remote access services needlessly exposed or left on defaults. |
| Privilege abuse | [A01](../../owasp-top-10-2025/a01-broken-access-control/) Access control | Users reaching data or functions outside their permissions. |
| Malware and ransomware | [A08](../../owasp-top-10-2025/a08-software-data-integrity-failures/) Integrity | Entry through unverified updates or components. |
| Lost or stolen assets | [A04](../../owasp-top-10-2025/a04-cryptographic-failures/) Cryptographic failures | If the device's data is not encrypted, the loss becomes a breach. |

## Statistics and evolution (2020 to 2026)

- **Generative-AI-assisted techniques as initial access (n = 837):** phishing 44%, exploit 32%, credential abuse 21%, third parties 3.0%.
- **Breach trend (n = 22,624, 2026):** *System Intrusion* leads with over 60%, followed by *Social Engineering* (~17%), *Basic Web Application Attacks* (~10%) and *Miscellaneous Errors* (~8%).

More data from the same report in the [breach landscape](../../secure-lifecycle/breach-landscape/).
