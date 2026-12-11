---
title: A06:2025 Insecure Design
description: Diseño inseguro.
sidebar:
  order: 6
---

Riesgos de defectos de diseño y arquitectura, con énfasis en el modelado de amenazas, los patrones de diseño seguro y las arquitecturas de referencia.

## Métricas 2025

39 CWEs mapeadas · incidencia máxima 22.18 % · promedio 1.86 % · explotación ponderada promedio 6.96 · impacto ponderado promedio 4.05 · cobertura máxima 88.76 % · cobertura promedio 35.18 % · 729,882 ocurrencias · 7,647 CVEs.

## CWEs incluidas

- `CWE-209`: mensaje de error que contiene información confidencial.
- `CWE-256`: almacenamiento desprotegido de credenciales.
- `CWE-501`: violación de límites de confianza.
- `CWE-522`: credenciales insuficientemente protegidas.

## ¿Soy vulnerable?

- Falta gestión de requisitos y recursos, o no hay requisitos de seguridad definidos.
- El diseño seguro no es parte de la cultura ni de la metodología (no se determinan flujos correctos ni estados de falla).
- El ciclo de vida de desarrollo no incorpora seguridad desde el inicio.

## ¿Cómo prevenirlo?

- Establecer y usar un ciclo de vida de desarrollo seguro ([SSDLC](../../secure-lifecycle/ssdlc-and-sdd/)).
- Usar patrones de diseño seguros y modelado de amenazas (ver [STRIDE](../../methodologies/microsoft-sdl/)).
- Escribir pruebas unitarias y de integración que validen que los flujos críticos resisten el modelo de amenazas.
- Mantener segregación en las capas de sistema y de red.
- Limitar el consumo de recursos por usuario o servicio.

## Escenario de ataque

Flujos de recuperación de credenciales basados en preguntas y respuestas secretas. Están prohibidos por NIST SP 800-63B, OWASP ASVS y OWASP Top 10 porque más de una persona puede conocer las respuestas; deben eliminarse y reemplazarse por un diseño seguro.

## Relación con ASVS

Capítulo **V2 Validation and Business Logic** (nivel 1: `2.1.1`, `2.2.1`, `2.2.2`, `2.3.1`; niveles 2 y 3: `2.3.3`, `2.3.4`, `2.4.1`, `2.3.5`). Cambio frente a 2021: era A04 y baja al puesto #6.
