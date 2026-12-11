---
title: A07:2025 Authentication Failures
description: Fallos de autenticación.
sidebar:
  order: 7
---

Todo lo relacionado con cómo la aplicación identifica al usuario y verifica que realmente es quien dice ser.

## Métricas 2025

36 CWEs mapeadas · incidencia máxima 15.80 % · promedio 2.92 % · explotación ponderada promedio 7.69 · impacto ponderado promedio 4.44 · cobertura máxima 100 % · cobertura promedio 37.14 % · 1,120,673 ocurrencias · 7,147 CVEs.

## CWEs incluidas

- `CWE-287`: autenticación incorrecta.
- `CWE-297`: validación incorrecta del certificado.
- `CWE-384`: fijación de sesión (*Session Fixation*).

## ¿Soy vulnerable?

- Permite ataques automatizados como fuerza bruta o *credential stuffing*.
- Permite contraseñas predeterminadas, débiles o conocidas (`Password1`, `admin/admin`).
- Usa procesos débiles de recuperación de credenciales (respuestas basadas en el conocimiento).
- Guarda contraseñas en texto plano, cifradas de forma reversible o con *hashes* débiles.
- No invalida correctamente los identificadores de sesión.

## ¿Cómo prevenirlo?

- Implementar autenticación multifactor (MFA) siempre que sea posible.
- No desplegar con credenciales predeterminadas, sobre todo en cuentas administrativas.
- Alinear las políticas de longitud, complejidad y rotación de contraseñas con **NIST SP 800-63B**.
- Proteger el registro, la recuperación de credenciales y las APIs contra la enumeración de cuentas.

## Escenario de ataque: credential stuffing

Uso automatizado de listas de usuarios y contraseñas filtradas en otros sitios para entrar a cuentas donde los usuarios reutilizan sus credenciales.

## Relación con ASVS

Capítulos **V6 Authentication** y **V7 Session Management**; ejemplos de controles en [requerimientos con ASVS](../../secure-lifecycle/security-requirements-asvs/). Mismo puesto (#7) que en 2021, con nombre simplificado.
