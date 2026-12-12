---
title: A08:2025 Software or Data Integrity Failures
description: Fallos de integridad de software y datos.
sidebar:
  order: 8
---

Una de las categorías con mayor impacto ponderado. Se relaciona con código e infraestructura que no protegen contra violaciones de integridad.

## Métricas 2025

| CWEs | Incidencia máx. / prom. | Cobertura máx. / prom. | Explotación / impacto | Ocurrencias | CVEs |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 14 | 8.98 % / 2.75 % | 78.52 % / 45.49 % | 7.11 / 4.79 | 501,327 | 3,331 |

## CWEs incluidas

- `CWE-829`: inclusión de funcionalidad no confiable.
- `CWE-494`: descarga de código sin verificación de integridad.
- `CWE-502`: deserialización de datos no confiables.

## ¿Soy vulnerable?

- Depende de complementos, bibliotecas o módulos de fuentes, repositorios o CDNs no confiables.
- Tiene pipelines CI/CD inseguros que permiten acceso no autorizado o inserción de código malicioso.
- Descarga actualizaciones automáticas sin verificar su integridad.

## ¿Cómo prevenirlo?

- Usar firmas digitales para verificar que el software o los datos vienen de la fuente esperada y no fueron alterados (ver [firmas digitales](../a04-cryptographic-failures/)).
- Consumir solo repositorios de confianza y verificar vulnerabilidades conocidas.
- Revisar los cambios de código y de configuración.
- Asegurar la configuración y el control de acceso del pipeline CI/CD (relacionado con [A03](../a03-software-supply-chain-failures/)).

## Escenario de ataque

Actualizaciones sin firma (`CWE-502`): routers domésticos, decodificadores y firmware de dispositivos que aplican actualizaciones sin validar firmas digitales.

## Según la ficha oficial de OWASP

**Medidas adicionales de la ficha oficial:**

- No confiar en datos serializados sin firma o sin verificación de integridad.
- Usar, si es posible, un repositorio interno revisado como espejo de los externos.

**Para profundizar:**

- Ficha oficial: <https://top10.owasp.org/2025/A08_2025-Software_or_Data_Integrity_Failures/>
- OWASP Cheat Sheets: [Software Supply Chain Security](https://cheatsheetseries.owasp.org/cheatsheets/Software_Supply_Chain_Security_Cheat_Sheet.html), [Infrastructure as Code Security](https://cheatsheetseries.owasp.org/cheatsheets/Infrastructure_as_Code_Security_Cheat_Sheet.html), [Deserialization](https://cheatsheetseries.owasp.org/cheatsheets/Deserialization_Cheat_Sheet.html)

<details>
<summary>Lista completa de las 14 CWE mapeadas</summary>

- [CWE-345](https://cwe.mitre.org/data/definitions/345.html): Insufficient Verification of Data Authenticity
- [CWE-353](https://cwe.mitre.org/data/definitions/353.html): Missing Support for Integrity Check
- [CWE-426](https://cwe.mitre.org/data/definitions/426.html): Untrusted Search Path
- [CWE-427](https://cwe.mitre.org/data/definitions/427.html): Uncontrolled Search Path Element
- [CWE-494](https://cwe.mitre.org/data/definitions/494.html): Download of Code Without Integrity Check
- [CWE-502](https://cwe.mitre.org/data/definitions/502.html): Deserialization of Untrusted Data
- [CWE-506](https://cwe.mitre.org/data/definitions/506.html): Embedded Malicious Code
- [CWE-509](https://cwe.mitre.org/data/definitions/509.html): Replicating Malicious Code (Virus or Worm)
- [CWE-565](https://cwe.mitre.org/data/definitions/565.html): Reliance on Cookies without Validation and Integrity Checking
- [CWE-784](https://cwe.mitre.org/data/definitions/784.html): Reliance on Cookies without Validation and Integrity Checking in a Security Decision
- [CWE-829](https://cwe.mitre.org/data/definitions/829.html): Inclusion of Functionality from Untrusted Control Sphere
- [CWE-830](https://cwe.mitre.org/data/definitions/830.html): Inclusion of Web Functionality from an Untrusted Source
- [CWE-915](https://cwe.mitre.org/data/definitions/915.html): Improperly Controlled Modification of Dynamically-Determined Object Attributes
- [CWE-926](https://cwe.mitre.org/data/definitions/926.html): Improper Export of Android Application Components

Fuente: [OWASP Top 10:2025](https://top10.owasp.org/2025/A08_2025-Software_or_Data_Integrity_Failures/).

</details>
