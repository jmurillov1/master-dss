---
title: Correctness by Construction
description: A formal methodology for safety-critical software.
sidebar:
  order: 2
---

A formal methodology for applications that require a critical level of security (aeronautics, defense, medicine, finance).

## Benefits

Drastically fewer errors from the design stage, lower maintenance costs and high reliability. Example cited: the **Tokeneer project**, developed by Altran Praxis for the NSA, which reached EAL 5 certification.

## Workflow

```mermaid
flowchart LR
  A[Requirements] --> B[High-level design<br/>and specification]
  B --> C[Test specification<br/>and detailed design]
  C --> D[Module specification]
  D --> E[Code]
  E --> F[Verified construction<br/>of the software]
```
