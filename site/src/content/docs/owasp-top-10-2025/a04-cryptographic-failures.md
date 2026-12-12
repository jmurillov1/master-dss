---
title: A04:2025 Cryptographic Failures
description: Fallos relacionados con la criptografía o con su ausencia.
sidebar:
  order: 4
---

## Métricas 2025

| CWEs | Incidencia máx. / prom. | Cobertura máx. / prom. | Explotación / impacto | Ocurrencias | CVEs |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 32 | 13.77 % / 3.80 % | 100.00 % / 47.74 % | 7.23 / 3.90 | 1,665,348 | 2,185 |

## CWEs incluidas

- `CWE-259`: uso de contraseña codificada (*hardcoded*).
- `CWE-327`: algoritmo criptográfico roto o riesgoso.
- `CWE-331`: entropía insuficiente.

## ¿Cómo prevenirlo?

- Clasificar los datos que se procesan, almacenan o transmiten.
- Cifrar todos los datos confidenciales en reposo y en tránsito, con protocolos seguros.
- Evitar funciones hash en desuso como MD5 o SHA-1.
- Guardar las llaves sensibles en un **HSM** (*Hardware Security Module*) y rotarlas.
- Prepararse para la **criptografía post-cuántica** en sistemas de alto riesgo.

## Escenarios

- **Cifrado automático en base de datos** que se descifra al consultar: un ataque de SQL Injection recupera tarjetas de crédito en texto claro.
- **Contraseñas con hashes simples o sin *salt***: tras una fuga de la base de datos, se exponen con *rainbow tables*.

## Firmas digitales

- **Firma:** se calcula un hash del archivo y se cifra con la llave privada (por ejemplo, RSA) junto con el certificado.
- **Verificación:** el equipo receptor recalcula el hash del programa, descifra la firma con la llave pública y valida el certificado contra una autoridad de confianza.

## Criptografía post-cuántica

Transición recomendada por el gobierno de EE. UU. y NIST hacia nuevos algoritmos resistentes a computadoras cuánticas.

## Según la ficha oficial de OWASP

**Medidas adicionales de la ficha oficial:**

- Usar TLS 1.2 o superior con HSTS para los datos en tránsito.
- Guardar contraseñas con *hashes* adaptativos y con *salt*; evitar MD5, SHA-1, CBC y PKCS#1 v1.5.
- Preferir cifrado autenticado y generadores de números aleatorios criptográficamente seguros (CSPRNG).
- Minimizar los datos sensibles que se conservan.

**Para profundizar:**

- Ficha oficial: <https://top10.owasp.org/2025/A04_2025-Cryptographic_Failures/>
- Capítulo ASVS: V11 Cryptography, V12 Secure Communication, V14 Data Protection
- OWASP Cheat Sheets: [Transport Layer Security](https://cheatsheetseries.owasp.org/cheatsheets/Transport_Layer_Security_Cheat_Sheet.html), [Password Storage](https://cheatsheetseries.owasp.org/cheatsheets/Password_Storage_Cheat_Sheet.html), [Cryptographic Storage](https://cheatsheetseries.owasp.org/cheatsheets/Cryptographic_Storage_Cheat_Sheet.html), [HTTP Strict Transport Security](https://cheatsheetseries.owasp.org/cheatsheets/HTTP_Strict_Transport_Security_Cheat_Sheet.html)

<details>
<summary>Lista completa de las 32 CWE mapeadas</summary>

- [CWE-261](https://cwe.mitre.org/data/definitions/261.html): Weak Encoding for Password
- [CWE-296](https://cwe.mitre.org/data/definitions/296.html): Improper Following of a Certificate's Chain of Trust
- [CWE-319](https://cwe.mitre.org/data/definitions/319.html): Cleartext Transmission of Sensitive Information
- [CWE-320](https://cwe.mitre.org/data/definitions/320.html): Key Management Errors
- [CWE-321](https://cwe.mitre.org/data/definitions/321.html): Use of Hard-coded Cryptographic Key
- [CWE-322](https://cwe.mitre.org/data/definitions/322.html): Key Exchange without Entity Authentication
- [CWE-323](https://cwe.mitre.org/data/definitions/323.html): Reusing a Nonce, Key Pair in Encryption
- [CWE-324](https://cwe.mitre.org/data/definitions/324.html): Use of a Key Past its Expiration Date
- [CWE-325](https://cwe.mitre.org/data/definitions/325.html): Missing Required Cryptographic Step
- [CWE-326](https://cwe.mitre.org/data/definitions/326.html): Inadequate Encryption Strength
- [CWE-327](https://cwe.mitre.org/data/definitions/327.html): Use of a Broken or Risky Cryptographic Algorithm
- [CWE-328](https://cwe.mitre.org/data/definitions/328.html): Reversible One-Way Hash
- [CWE-329](https://cwe.mitre.org/data/definitions/329.html): Not Using a Random IV with CBC Mode
- [CWE-330](https://cwe.mitre.org/data/definitions/330.html): Use of Insufficiently Random Values
- [CWE-331](https://cwe.mitre.org/data/definitions/331.html): Insufficient Entropy
- [CWE-332](https://cwe.mitre.org/data/definitions/332.html): Insufficient Entropy in PRNG
- [CWE-334](https://cwe.mitre.org/data/definitions/334.html): Small Space of Random Values
- [CWE-335](https://cwe.mitre.org/data/definitions/335.html): Incorrect Usage of Seeds in Pseudo-Random Number Generator (PRNG)
- [CWE-336](https://cwe.mitre.org/data/definitions/336.html): Same Seed in Pseudo-Random Number Generator (PRNG)
- [CWE-337](https://cwe.mitre.org/data/definitions/337.html): Predictable Seed in Pseudo-Random Number Generator (PRNG)
- [CWE-338](https://cwe.mitre.org/data/definitions/338.html): Use of Cryptographically Weak Pseudo-Random Number Generator (PRNG)
- [CWE-340](https://cwe.mitre.org/data/definitions/340.html): Generation of Predictable Numbers or Identifiers
- [CWE-342](https://cwe.mitre.org/data/definitions/342.html): Predictable Exact Value from Previous Values
- [CWE-347](https://cwe.mitre.org/data/definitions/347.html): Improper Verification of Cryptographic Signature
- [CWE-523](https://cwe.mitre.org/data/definitions/523.html): Unprotected Transport of Credentials
- [CWE-757](https://cwe.mitre.org/data/definitions/757.html): Selection of Less-Secure Algorithm During Negotiation ('Algorithm Downgrade')
- [CWE-759](https://cwe.mitre.org/data/definitions/759.html): Use of a One-Way Hash without a Salt
- [CWE-760](https://cwe.mitre.org/data/definitions/760.html): Use of a One-Way Hash with a Predictable Salt
- [CWE-780](https://cwe.mitre.org/data/definitions/780.html): Use of RSA Algorithm without OAEP
- [CWE-916](https://cwe.mitre.org/data/definitions/916.html): Use of Password Hash With Insufficient Computational Effort
- [CWE-1240](https://cwe.mitre.org/data/definitions/1240.html): Use of a Cryptographic Primitive with a Risky Implementation
- [CWE-1241](https://cwe.mitre.org/data/definitions/1241.html): Use of Predictable Algorithm in Random Number Generator

Fuente: [OWASP Top 10:2025](https://top10.owasp.org/2025/A04_2025-Cryptographic_Failures/).

</details>
