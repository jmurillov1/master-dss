---
title: Requerimientos de seguridad con OWASP ASVS
description: Cómo adaptar ASVS 5.0.0 a un proyecto y su relación con el OWASP Top 10:2025.
sidebar:
  order: 4
---

**OWASP ASVS v5.0.0 (mayo 2025)** es una lista de requisitos verificables en distintos niveles de severidad, organizada en *capítulos (objetivos de control) → secciones → requisitos (controles)*. El resumen completo está en la sección [OWASP ASVS 5.0.0](../../asvs-5/).

## Ejemplo: capítulo V6 (Authentication, 47 requisitos)

Reparto por nivel: nivel 1 (13), nivel 2 (22), nivel 3 (12). Controles de nivel 1:

| ID | Requisito |
| --- | --- |
| `6.2.1` | Contraseñas de al menos 8 caracteres (se recomienda un mínimo de 15). |
| `6.2.4` | Verificar contraseñas contra al menos las 3,000 más comunes. |
| `6.2.5` | Permitir cualquier composición de caracteres, sin reglas arbitrarias de mayúsculas o símbolos. |
| `6.2.7` | Permitir pegar (*paste*) y gestores de contraseñas externos. |
| `6.3.1` | Límite de intentos contra fuerza bruta. |
| `6.3.2` | Sin cuentas por defecto activas (`admin`, `root`, `sa`). |
| `6.4.2` | Sin pistas ni preguntas secretas. |

## Diez pasos para adaptar ASVS

1. Definir el alcance.
2. Elegir el nivel.
3. Seleccionar los capítulos.
4. Extraer los requisitos.
5. Justificar los no aplicables.
6. Redactar cada requisito con ID (`v5.0.0-6.2.1`).
7. Definir cómo verificarlo.
8. Asignar y priorizar.
9. Crear la matriz de trazabilidad.
10. Revisar y controlar versiones.

## Mapeo OWASP Top 10:2025 ↔ ASVS 5.0.0

| Categoría | Capítulo ASVS | Requisitos de ejemplo |
| --- | --- | --- |
| A01 Broken Access Control | V8 Authorization | N1: `8.2.1`, `8.2.2`, `8.3.1` · N2/N3: `8.2.3`, `8.4.2` |
| A02 Security Misconfiguration | V13 Configuration | N1: `13.4.1` · N2: `13.4.2`, `13.4.3`, `13.4.4`, `13.2.3` |
| A06 Insecure Design | V2 Validation and Business Logic | N1: `2.1.1`, `2.2.1`, `2.2.2`, `2.3.1` · N2/N3: `2.3.3`, `2.3.4`, `2.4.1`, `2.3.5` |
| A07 Authentication Failures | V6 Authentication y V7 Session Management | — |
| A10 Mishandling of Exceptional Conditions | V16 Security Logging and Error Handling | sección `V16.5` |
