---
title: A07:2025 Authentication Failures
description: Fallos de autenticación.
sidebar:
  order: 7
---

Todo lo relacionado con cómo la aplicación identifica al usuario y verifica que realmente es quien dice ser.

## Métricas 2025

| CWEs | Incidencia máx. / prom. | Cobertura máx. / prom. | Explotación / impacto | Ocurrencias | CVEs |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 36 | 15.80 % / 2.92 % | 100.00 % / 37.14 % | 7.69 / 4.44 | 1,120,673 | 7,147 |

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

## Según la ficha oficial de OWASP

**Medidas adicionales de la ficha oficial:**

- Fomentar el uso de gestores de contraseñas.
- Comparar las contraseñas con listas de contraseñas comunes y filtradas.
- Limitar la tasa de intentos fallidos y alertar sobre ellos.
- Usar un gestor de sesiones en el servidor que genere identificadores aleatorios nuevos tras el inicio de sesión.
- Apoyarse en un sistema de autenticación probado y validar `aud`, `iss` y alcances de los JWT.

**Para profundizar:**

- Ficha oficial: <https://top10.owasp.org/2025/A07_2025-Authentication_Failures/>
- Capítulo ASVS: V6 Authentication, V7 Session Management (según el mapeo del sitio)
- OWASP Cheat Sheets: [Authentication](https://cheatsheetseries.owasp.org/cheatsheets/Authentication_Cheat_Sheet.html)

<details>
<summary>Lista completa de las 36 CWE mapeadas</summary>

- [CWE-258](https://cwe.mitre.org/data/definitions/258.html): Empty Password in Configuration File
- [CWE-259](https://cwe.mitre.org/data/definitions/259.html): Use of Hard-coded Password
- [CWE-287](https://cwe.mitre.org/data/definitions/287.html): Improper Authentication
- [CWE-288](https://cwe.mitre.org/data/definitions/288.html): Authentication Bypass Using an Alternate Path or Channel
- [CWE-289](https://cwe.mitre.org/data/definitions/289.html): Authentication Bypass by Alternate Name
- [CWE-290](https://cwe.mitre.org/data/definitions/290.html): Authentication Bypass by Spoofing
- [CWE-291](https://cwe.mitre.org/data/definitions/291.html): Reliance on IP Address for Authentication
- [CWE-293](https://cwe.mitre.org/data/definitions/293.html): Using Referer Field for Authentication
- [CWE-294](https://cwe.mitre.org/data/definitions/294.html): Authentication Bypass by Capture-replay
- [CWE-295](https://cwe.mitre.org/data/definitions/295.html): Improper Certificate Validation
- [CWE-297](https://cwe.mitre.org/data/definitions/297.html): Improper Validation of Certificate with Host Mismatch
- [CWE-298](https://cwe.mitre.org/data/definitions/298.html): Improper Validation of Certificate Expiration
- [CWE-299](https://cwe.mitre.org/data/definitions/299.html): Improper Check for Certificate Revocation
- [CWE-300](https://cwe.mitre.org/data/definitions/300.html): Channel Accessible by Non-Endpoint
- [CWE-302](https://cwe.mitre.org/data/definitions/302.html): Authentication Bypass by Assumed-Immutable Data
- [CWE-303](https://cwe.mitre.org/data/definitions/303.html): Incorrect Implementation of Authentication Algorithm
- [CWE-304](https://cwe.mitre.org/data/definitions/304.html): Missing Critical Step in Authentication
- [CWE-305](https://cwe.mitre.org/data/definitions/305.html): Authentication Bypass by Primary Weakness
- [CWE-306](https://cwe.mitre.org/data/definitions/306.html): Missing Authentication for Critical Function
- [CWE-307](https://cwe.mitre.org/data/definitions/307.html): Improper Restriction of Excessive Authentication Attempts
- [CWE-308](https://cwe.mitre.org/data/definitions/308.html): Use of Single-factor Authentication
- [CWE-309](https://cwe.mitre.org/data/definitions/309.html): Use of Password System for Primary Authentication
- [CWE-346](https://cwe.mitre.org/data/definitions/346.html): Origin Validation Error
- [CWE-350](https://cwe.mitre.org/data/definitions/350.html): Reliance on Reverse DNS Resolution for a Security-Critical Action
- [CWE-384](https://cwe.mitre.org/data/definitions/384.html): Session Fixation
- [CWE-521](https://cwe.mitre.org/data/definitions/521.html): Weak Password Requirements
- [CWE-613](https://cwe.mitre.org/data/definitions/613.html): Insufficient Session Expiration
- [CWE-620](https://cwe.mitre.org/data/definitions/620.html): Unverified Password Change
- [CWE-640](https://cwe.mitre.org/data/definitions/640.html): Weak Password Recovery Mechanism for Forgotten Password
- [CWE-798](https://cwe.mitre.org/data/definitions/798.html): Use of Hard-coded Credentials
- [CWE-940](https://cwe.mitre.org/data/definitions/940.html): Improper Verification of Source of a Communication Channel
- [CWE-941](https://cwe.mitre.org/data/definitions/941.html): Incorrectly Specified Destination in a Communication Channel
- [CWE-1390](https://cwe.mitre.org/data/definitions/1390.html): Weak Authentication
- [CWE-1391](https://cwe.mitre.org/data/definitions/1391.html): Use of Weak Credentials
- [CWE-1392](https://cwe.mitre.org/data/definitions/1392.html): Use of Default Credentials
- [CWE-1393](https://cwe.mitre.org/data/definitions/1393.html): Use of Default Password

Fuente: [OWASP Top 10:2025](https://top10.owasp.org/2025/A07_2025-Authentication_Failures/).

</details>
