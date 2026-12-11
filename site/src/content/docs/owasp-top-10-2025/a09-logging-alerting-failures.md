---
title: A09:2025 Security Logging & Alerting Failures
description: Fallos de registro y alertas.
sidebar:
  order: 9
---

Fallas en el registro de eventos de seguridad y en la generación de alertas oportunas ante incidentes. Mismo puesto (#9) que en 2021, ahora con énfasis en las **alertas**.

## Métricas 2025

5 CWEs mapeadas · incidencia máxima 11.33 % · promedio 3.91 % · explotación ponderada promedio 7.19 · impacto ponderado promedio 2.65 · cobertura máxima 85.96 % · cobertura promedio 46.48 % · 260,288 ocurrencias · 723 CVEs.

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
