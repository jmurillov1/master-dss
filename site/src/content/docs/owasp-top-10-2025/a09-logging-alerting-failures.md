---
title: A09:2025 Security Logging & Alerting Failures
description: Fallos de registro y alertas.
sidebar:
  order: 9
---

Fallas en el registro de eventos de seguridad y en la generación de alertas oportunas ante incidentes. Mismo puesto (#9) que en 2021, ahora con énfasis en las **alertas**.

## Métricas 2025

| CWEs | Incidencia máx. / prom. | Cobertura máx. / prom. | Explotación / impacto | Ocurrencias | CVEs |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 5 | 11.33 % / 3.91 % | 85.96 % / 46.48 % | 7.19 / 2.65 | 260,288 | 723 |

## CWEs incluidas

- `CWE-778`: logging insuficiente.
- `CWE-223`: omisión de información relevante para la seguridad.
- `CWE-532`: inserción de información confidencial en el archivo de registro.

## ¿Soy vulnerable?

- No se registran eventos auditables (inicios de sesión exitosos y fallidos, transacciones de alto valor).
- Advertencias y errores generan mensajes inexistentes, inadecuados o poco claros.
- Los registros no se supervisan ni activan alertas ante pruebas de penetración o ataques activos.

## ¿Cómo prevenirlo?

- Registrar fallos de inicio de sesión, de control de acceso y de validación de entrada, con suficiente contexto de usuario.
- Generar registros en formatos estructurados que consuman soluciones SIEM o de gestión de logs.
- Codificar correctamente los datos de registro (prevenir *Log Injection*).
- Establecer monitoreo y alertas efectivas en DevSecOps para detectar y responder rápido.

## Escenario de ataque

Filtración de datos en Ecuador (VPNMentor, 2019): una base de datos con unos 20.8 millones de registros de ciudadanos (datos personales, familiares, financieros y vehiculares) quedó expuesta públicamente en un servidor sin protección, y se detectó desde fuera por falta de monitoreo y control.

## Relación con otros temas

La **trazabilidad** exige registrar las acciones relevantes de seguridad ([propiedades](../../fundamentals/cia-and-properties/)); es un control de detección ([defensa en profundidad](../../fundamentals/defense-in-depth/)).

## Según la ficha oficial de OWASP

**Medidas adicionales de la ficha oficial:**

- Registrar los eventos de seguridad con el contexto del usuario y conservarlos el tiempo suficiente.
- Codificar los datos que entran al registro para evitar la inyección en logs.
- Mantener trazas de auditoría con controles de integridad.
- Añadir *honeytokens* para detectar accesos indebidos.
- Definir casos de uso y guías de respuesta para el SOC, y adoptar un plan de respuesta a incidentes (NIST SP 800-61r2).

**Para profundizar:**

- Ficha oficial: <https://top10.owasp.org/2025/A09_2025-Security_Logging_and_Alerting_Failures/>
- Capítulo ASVS: V16 Security Logging and Error Handling
- OWASP Cheat Sheets: [Logging](https://cheatsheetseries.owasp.org/cheatsheets/Logging_Cheat_Sheet.html), [Application Logging Vocabulary](https://cheatsheetseries.owasp.org/cheatsheets/Application_Logging_Vocabulary_Cheat_Sheet.html)

<details>
<summary>Lista completa de las 5 CWE mapeadas</summary>

- [CWE-117](https://cwe.mitre.org/data/definitions/117.html): Improper Output Neutralization for Logs
- [CWE-221](https://cwe.mitre.org/data/definitions/221.html): Information Loss or Omission
- [CWE-223](https://cwe.mitre.org/data/definitions/223.html): Omission of Security-relevant Information
- [CWE-532](https://cwe.mitre.org/data/definitions/532.html): Insertion of Sensitive Information into Log File
- [CWE-778](https://cwe.mitre.org/data/definitions/778.html): Insufficient Logging

Fuente: [OWASP Top 10:2025](https://top10.owasp.org/2025/A09_2025-Security_Logging_and_Alerting_Failures/).

</details>
