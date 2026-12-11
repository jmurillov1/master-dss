---
title: Los 17 capítulos de ASVS
description: Objetivo de cada capítulo y la categoría OWASP con la que se relaciona.
sidebar:
  order: 1
---

| Capítulo | Objetivo |
| --- | --- |
| **V1** Encoding and Sanitization | Prevenir la interpretación de datos no confiables mediante APIs seguras (consultas parametrizadas, *auto-escaping*), codificación contextual y sanitización. |
| **V2** Validation and Business Logic | Asegurar que las entradas cumplan las expectativas de negocio, que los flujos no puedan omitirse y que existan controles anti-automatización. |
| **V3** Web Frontend Security | Proteger aplicaciones en el navegador contra XSS, CSRF, secuestro de sesión en cookies, *clickjacking* y abuso de orígenes. |
| **V4** API and Web Service | Asegurar servicios web, estructuras HTTP, GraphQL y WebSockets contra *request smuggling*, manipulación de cabeceras y abusos de consultas. |
| **V5** File Handling | Mitigar riesgos de carga, almacenamiento, descompresión y descarga de archivos (RCE, *Path Traversal*, *Zip Slip*, DoS). |
| **V6** Authentication | Autenticación robusta frente a suplantación, fuerza bruta, *credential stuffing* y compromiso de credenciales. |
| **V7** Session Management | Sesiones únicas, no predecibles, con expiración controlada e invalidación efectiva. |
| **V8** Authorization | Mínimo privilegio a nivel de función, objeto y propiedad, mitigando IDOR, BOLA y BOPLA. |
| **V9** Self-contained Tokens | Integridad, validez temporal y alcance correcto en tokens autocontenidos (JWT, aserciones SAML). |
| **V10** OAuth and OIDC | Flujos de autorización delegada (OAuth 2.0/2.1) e identidad federada (OpenID Connect). |
| **V11** Cryptography | Criptografía moderna y ágil, con gestión del ciclo de vida de llaves y preparación post-cuántica. |
| **V12** Secure Communication | Proteger datos en tránsito, hacia usuarios y entre servicios, con TLS moderno y validación de certificados. |
| **V13** Configuration | Configuraciones seguras por defecto, gestión centralizada de secretos y ausencia de fuga de información técnica. |
| **V14** Data Protection | Clasificar datos sensibles y protegerlos en tránsito, caché de servidor, almacenamiento de navegador y metadatos. |
| **V15** Secure Coding and Architecture | Gestionar dependencias de terceros (SBOM), aislar componentes riesgosos y aplicar codificación defensiva y concurrencia segura. |
| **V16** Security Logging and Error Handling | Registrar eventos de seguridad estructurados, proteger la integridad de los logs y fallar de forma segura (*fail-closed*) sin revelar detalles internos. |
| **V17** WebRTC | Asegurar servidores TURN, servidores multimedia (SFU/MCU) y de señalización en comunicaciones en tiempo real. |

## Relación con el Top 10:2025

| OWASP Top 10:2025 | Capítulos ASVS |
| --- | --- |
| [A01 Broken Access Control](../../owasp-top-10-2025/a01-broken-access-control/) | V8 |
| [A02 Security Misconfiguration](../../owasp-top-10-2025/a02-security-misconfiguration/) | V13 |
| [A04 Cryptographic Failures](../../owasp-top-10-2025/a04-cryptographic-failures/) | V11, V12 |
| [A05 Injection](../../owasp-top-10-2025/a05-injection/) | V1 |
| A06 Insecure Design | V2 |
| A07 Authentication Failures | V6, V7 |
| A10 Mishandling of Exceptional Conditions | V16 |

*Las filas de A01, A02, A06, A07 y A10 provienen del mapeo de [requerimientos con ASVS](../../secure-lifecycle/security-requirements-asvs/); V11/V12 con A04 y V1 con A05 se deducen de los objetivos de cada capítulo.*

## Apéndice C: estándares de criptografía

- **Aprobados:** AES-256/192 (GCM, CCM), ChaCha20-Poly1305, AEGIS, SHA-256/384/512, SHA-3, BLAKE2/3, Argon2id, scrypt, bcrypt (costo ≥ 10), PBKDF2 (≥ 210,000 iteraciones con SHA-512), HKDF, ECDH, EdDSA, ECDSA, RSA-PSS (≥ 3072 bits) y los estándares post-cuánticos FIPS-203, FIPS-204 y FIPS-205.
- **Legacy:** AES-128, AES-CBC (solo con *Encrypt-then-MAC*), SHA-1, HMAC-SHA-1.
- **Prohibidos:** DES, 3DES, RC4, Blowfish, IDEA, AES-ECB, MD4, MD5, CRC, RSA-PKCS#1 v1.5, DSA.
