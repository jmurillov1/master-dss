---
title: OWASP Top 10:2025
description: Qué es OWASP, la diferencia entre Top 10, CWE y CVE, y los cambios de 2017 a 2025.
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

## Metodología y cómo leer las métricas

La edición 2025 es la octava del Top 10. Combina datos de más de 2.8 millones de aplicaciones aportados por organizaciones de seguridad con una encuesta a la comunidad: ocho categorías se eligen por los datos y dos por la encuesta (A03, la cadena de suministro, fue la más votada: la mitad de los respondientes la puso en primer lugar). Las diez categorías agrupan 248 CWEs.

| Columna | Qué mide |
| --- | --- |
| **Incidencia máx. / prom.** | Tasa de incidencia: porcentaje de aplicaciones probadas que tienen al menos una instancia de alguna CWE de la categoría (máximo y promedio entre sus CWEs). |
| **Cobertura máx. / prom.** | Cobertura: porcentaje de aplicaciones que las organizaciones probaron para esas CWEs. |
| **Explotación / impacto** | Puntajes promedio ponderados de explotabilidad e impacto, tomados de los CVSS v2 y v3 de los CVE asociados. |
| **Ocurrencias / CVEs** | Total de instancias reportadas y de CVE asignados a las CWEs de la categoría. |

| # | Categoría | CWEs | Inc. máx. | Ocurrencias | CVEs |
| --- | --- | ---: | ---: | ---: | ---: |
| A01 | [Broken Access Control](a01-broken-access-control/) | 40 | 20.15 % | 1,839,701 | 32,654 |
| A02 | [Security Misconfiguration](a02-security-misconfiguration/) | 16 | 27.70 % | 719,084 | 1,375 |
| A03 | [Software Supply Chain Failures](a03-software-supply-chain-failures/) | 6 | 9.56 % | 215,248 | 11 |
| A04 | [Cryptographic Failures](a04-cryptographic-failures/) | 32 | 13.77 % | 1,665,348 | 2,185 |
| A05 | [Injection](a05-injection/) | 37 | 13.77 % | 1,404,249 | 62,445 |
| A06 | [Insecure Design](a06-insecure-design/) | 39 | 22.18 % | 729,882 | 7,647 |
| A07 | [Authentication Failures](a07-authentication-failures/) | 36 | 15.80 % | 1,120,673 | 7,147 |
| A08 | [Software or Data Integrity Failures](a08-software-data-integrity-failures/) | 14 | 8.98 % | 501,327 | 3,331 |
| A09 | [Logging & Alerting Failures](a09-logging-alerting-failures/) | 5 | 11.33 % | 260,288 | 723 |
| A10 | [Mishandling of Exceptional Conditions](a10-mishandling-exceptional-conditions/) | 24 | 20.67 % | 769,581 | 3,416 |

*Fuente: [OWASP Top 10:2025](https://top10.owasp.org/2025/) y su [introducción](https://top10.owasp.org/2025/0x00_2025-Introduction/).*

## Cambios entre 2017 y 2021

| OWASP 2017 | OWASP 2021 |
| --- | --- |
| A01 Inyección | A03 Inyección |
| A02 Pérdida de autenticación | A07 Fallos de identificación y autenticación |
| A03 Exposición de datos sensibles | A02 Fallos criptográficos |
| A04 Entidades externas XML (XXE) | A05 Configuración de seguridad incorrecta |
| A05 Control de acceso roto | A01 Control de acceso roto |
| A06 Configuración de seguridad incorrecta | A05 Configuración de seguridad incorrecta |
| A07 Cross-Site Scripting (XSS) | A03 Inyección |
| A08 Deserialización insegura | A08 Fallos de integridad de software y datos |
| A09 Componentes con vulnerabilidades conocidas | A06 Componentes vulnerables y desactualizados |
| A10 Registro y monitoreo insuficientes | A09 Fallos de registro y monitoreo |
| *(nueva)* | A04 Diseño inseguro |
| *(nueva)* | A10 Server-Side Request Forgery (SSRF) |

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
