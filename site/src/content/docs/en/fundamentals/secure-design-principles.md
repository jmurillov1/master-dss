---
title: The 8 secure design principles
description: Principles for designing secure applications from the start.
sidebar:
  order: 4
---

1. **Minimize the attack surface.** Disable unnecessary modules or components; not every feature should be public.
2. **Secure by default.** The default configuration should give a secure experience.
3. **Least privilege.** Users and processes get only the privileges they need to complete their tasks.
4. **Validate input data.** Do not trust data from users, infrastructure, external entities or databases.
5. **Defense in depth.** Controls in every layer and subsystem of the application.
6. **Fail securely.** On error, the system stays in a safe state; responses must not reveal how the application was built.
7. **Separation of duties.** Functions and privileges are separated between the different profiles.
8. **Avoid security by obscurity.** Security cannot rely only on hiding details; it needs good design, access control and periodic audits.

## How to use them

When you analyze a failure (a real incident or an OWASP category), ask which principles were violated. For example, an injection violates **input validation** and **defense in depth**; improper access to other people's data violates **least privilege**.
