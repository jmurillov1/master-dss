---
title: A02:2025 Security Misconfiguration
description: Configuración de seguridad incorrecta, CIS y XXE.
sidebar:
  order: 2
---

Sube al puesto #2 en 2025 (antes era #5).

## Métricas 2025

| CWEs | Incidencia máx. / prom. | Cobertura máx. / prom. | Explotación / impacto | Ocurrencias | CVEs |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 16 | 27.70 % / 3.00 % | 100.00 % / 52.35 % | 7.96 / 3.97 | 719,084 | 1,375 |

## CWEs incluidas

- `CWE-16`: Configuration.
- `CWE-611`: Improper Restriction of XML External Entity Reference (XXE).

## ¿Soy vulnerable?

- Hay funciones innecesarias habilitadas o instaladas.
- Hay cuentas predeterminadas habilitadas con contraseñas sin cambiar.
- El manejo de errores revela *stack traces* o mensajes demasiado informativos.
- Servidores, frameworks, librerías y bases de datos no tienen valores seguros.

## ¿Cómo prevenirlo?

- Proceso de *hardening* repetible para desplegar entornos bloqueados.
- Plataforma mínima, sin características, muestras ni documentación innecesarias.
- Proceso automatizado que verifique la eficacia de las configuraciones en todos los entornos.

## Center for Internet Security (CIS)

- **CIS Controls v8.1:** 18 controles críticos de buenas prácticas (por ejemplo, Control 04 *Secure Configuration of Enterprise Assets and Software* y Control 16 *Application Software Security*).
- **CIS Benchmarks:** guías de configuración segura (*hardening*) e imágenes preconfiguradas.

## Escenario de ataque: CWE-611 (documentos XML demasiado grandes)

**Ataque:** denegación de servicio (DoS) que afecta la **disponibilidad**, con archivos XML de entidades recursivas o anidadas en profundidad que ralentizan o colapsan el *parsing*.

**Mitigación en Java (JAXP Security Guide):** configurar `SecurityManager` y límites estrictos en el parser (`SAXParser` / `SAXParserFactory`):

- `maxElementDepth` (por ejemplo, un límite de `10`; al superarlo lanza `SAXParseException: JAXP00010006`).
- `entityExpansionLimit`, `maxOccurLimit`, `totalEntitySizeLimit`, `maxGeneralEntitySizeLimit`, `maxParameterEntitySizeLimit`.

## Relación con ASVS

Capítulo **V13 Configuration** (nivel 1: `13.4.1`; nivel 2: `13.4.2`, `13.4.3`, `13.4.4`, `13.2.3`).

## Según la ficha oficial de OWASP

**Medidas adicionales de la ficha oficial:**

- Mantener configuraciones idénticas entre entornos, con credenciales distintas en cada uno.
- Revisar y actualizar las configuraciones como parte de la gestión de parches.
- Usar una arquitectura segmentada y enviar cabeceras de seguridad.
- Centralizar el manejo de errores.
- Preferir federación de identidad o credenciales de corta duración antes que secretos estáticos.

**Para profundizar:**

- Ficha oficial: <https://top10.owasp.org/2025/A02_2025-Security_Misconfiguration/>
- Capítulo ASVS: V13 Configuration

<details>
<summary>Lista completa de las 16 CWE mapeadas</summary>

- [CWE-5](https://cwe.mitre.org/data/definitions/5.html): J2EE Misconfiguration: Data Transmission Without Encryption
- [CWE-11](https://cwe.mitre.org/data/definitions/11.html): ASP.NET Misconfiguration: Creating Debug Binary
- [CWE-13](https://cwe.mitre.org/data/definitions/13.html): ASP.NET Misconfiguration: Password in Configuration File
- [CWE-15](https://cwe.mitre.org/data/definitions/15.html): External Control of System or Configuration Setting
- [CWE-16](https://cwe.mitre.org/data/definitions/16.html): Configuration
- [CWE-260](https://cwe.mitre.org/data/definitions/260.html): Password in Configuration File
- [CWE-315](https://cwe.mitre.org/data/definitions/315.html): Cleartext Storage of Sensitive Information in a Cookie
- [CWE-489](https://cwe.mitre.org/data/definitions/489.html): Active Debug Code
- [CWE-526](https://cwe.mitre.org/data/definitions/526.html): Exposure of Sensitive Information Through Environmental Variables
- [CWE-547](https://cwe.mitre.org/data/definitions/547.html): Use of Hard-coded, Security-relevant Constants
- [CWE-611](https://cwe.mitre.org/data/definitions/611.html): Improper Restriction of XML External Entity Reference
- [CWE-614](https://cwe.mitre.org/data/definitions/614.html): Sensitive Cookie in HTTPS Session Without 'Secure' Attribute
- [CWE-776](https://cwe.mitre.org/data/definitions/776.html): Improper Restriction of Recursive Entity References in DTDs ('XML Entity Expansion')
- [CWE-942](https://cwe.mitre.org/data/definitions/942.html): Permissive Cross-domain Policy with Untrusted Domains
- [CWE-1004](https://cwe.mitre.org/data/definitions/1004.html): Sensitive Cookie Without 'HttpOnly' Flag
- [CWE-1174](https://cwe.mitre.org/data/definitions/1174.html): ASP.NET Misconfiguration: Improper Model Validation

Fuente: [OWASP Top 10:2025](https://top10.owasp.org/2025/A02_2025-Security_Misconfiguration/).

</details>
