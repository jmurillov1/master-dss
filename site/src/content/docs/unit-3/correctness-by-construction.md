---
title: Correctness by Construction
description: Metodología formal para software de seguridad crítica.
sidebar:
  order: 2
---

Metodología formal orientada a aplicaciones que requieren un nivel de seguridad crítico (aeronáutica, defensa, medicina, finanzas).

## Beneficios

Reducción drástica de errores desde el diseño, ahorro de costos de mantenimiento y alta confiabilidad. Ejemplo citado: el **proyecto Tokeneer**, desarrollado por Altran Praxis para la NSA, que alcanzó la certificación EAL 5.

## Flujo de trabajo

```mermaid
flowchart LR
  A[Requerimientos] --> B[Diseño de alto nivel<br/>y especificación]
  B --> C[Especificación de pruebas<br/>y diseño detallado]
  C --> D[Especificación del módulo]
  D --> E[Código]
  E --> F[Construcción verificada<br/>del software]
```
