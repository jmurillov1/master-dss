---
title: OWASP Top 10:2025
description: Qué es OWASP, la diferencia entre Top 10, CWE y CVE, y los cambios entre 2021 y 2025.
sidebar:
  order: 0
---

## OWASP, CWE y CVE

| Término | Qué es | Pregunta que responde | Ejemplo |
| --- | --- | --- | --- |
| **OWASP Top 10** | Categoría de riesgo que agrupa la causa raíz. | **Dónde** están los riesgos. | A05 Injection |
| **CWE** | Debilidad técnica concreta en el código o el diseño. | **Qué** falló. | CWE-89, SQL Injection |
| **CVE** | Caso real de vulnerabilidad en un producto específico. | Cuál fue el **impacto real**. | CVE-2024-5184, Prompt Injection en EmailGPT |

OWASP (*Open Web Application Security Project*) es una fundación sin fines de lucro que trabaja para mejorar la seguridad del software.

## Las diez categorías de 2025

| # | Categoría | Ficha |
| --- | --- | --- |
| A01 | Broken Access Control (incluye SSRF) | [Ver](a01-broken-access-control/) |
| A02 | Security Misconfiguration | [Ver](a02-security-misconfiguration/) |
| A03 | Software Supply Chain Failures | [Ver](a03-software-supply-chain-failures/) |
| A04 | Cryptographic Failures | [Ver](a04-cryptographic-failures/) |
| A05 | Injection | [Ver](a05-injection/) |
| A06 | Insecure Design | [Ver](a06-insecure-design/) |
| A07 | Authentication Failures | [Ver](a07-authentication-failures/) |
| A08 | Software or Data Integrity Failures | [Ver](a08-software-data-integrity-failures/) |
| A09 | Logging & Alerting Failures | [Ver](a09-logging-alerting-failures/) |
| A10 | Mishandling of Exceptional Conditions | [Ver](a10-mishandling-exceptional-conditions/) |

Cada ficha incluye métricas 2025, CWEs, cómo prevenirla y un escenario de ataque. Para relacionarlas con ASVS, ver el [mapeo](../secure-lifecycle/security-requirements-asvs/); para los vectores reales de ataque, ver [vectores y tendencias](../fundamentals/attack-vectors/).

## Cambios entre 2021 y 2025

| OWASP 2021 | OWASP 2025 | Cambio |
| --- | --- | --- |
| A01 Control de acceso roto | A01 Control de acceso roto | Se mantiene en #1; absorbe SSRF |
| A02 Fallos criptográficos | A04 Fallos criptográficos | Baja de #2 a #4 |
| A03 Inyección | A05 Inyección | Baja de #3 a #5 |
| A04 Diseño inseguro | A06 Diseño inseguro | Baja de #4 a #6 |
| A05 Configuración de seguridad incorrecta | A02 Configuración de seguridad incorrecta | Sube de #5 a #2 |
| A06 Componentes vulnerables y desactualizados | A03 Fallos en la cadena de suministro de software | Se amplía y sube a #3 |
| A07 Fallos de identificación y autenticación | A07 Fallos de autenticación | Mismo puesto; nombre simplificado |
| A08 Fallos de integridad de software y datos | A08 Fallos de integridad de software y datos | Mismo puesto |
| A09 Fallos de registro y monitoreo | A09 Fallos de registro y alertas | Mismo puesto; énfasis en alertas |
| A10 Server-Side Request Forgery (SSRF) | *(integrado en A01)* | Se integra en A01 |
| *(nueva)* | A10 Manejo incorrecto de condiciones excepcionales | Categoría nueva |

### Tres cambios clave

1. **Cadena de suministro (A03):** controlar de dónde vienen librerías, herramientas de construcción y actualizaciones.
2. **Manejo de excepciones (A10):** categoría nueva que revisa errores que dejan el sistema abierto o revelan información interna.
3. **Configuración y consolidación:** Security Misconfiguration sube al #2 y SSRF se integra en control de acceso (A01).
