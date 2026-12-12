---
title: A06:2025 Insecure Design
description: Diseño inseguro.
sidebar:
  order: 6
---

Riesgos de defectos de diseño y arquitectura, con énfasis en el modelado de amenazas, los patrones de diseño seguro y las arquitecturas de referencia.

## Métricas 2025

| CWEs | Incidencia máx. / prom. | Cobertura máx. / prom. | Explotación / impacto | Ocurrencias | CVEs |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 39 | 22.18 % / 1.86 % | 88.76 % / 35.18 % | 6.96 / 4.05 | 729,882 | 7,647 |

## CWEs incluidas

- `CWE-209`: mensaje de error que contiene información confidencial.
- `CWE-256`: almacenamiento desprotegido de credenciales.
- `CWE-501`: violación de límites de confianza.
- `CWE-522`: credenciales insuficientemente protegidas.

## ¿Soy vulnerable?

- Falta gestión de requisitos y recursos, o no hay requisitos de seguridad definidos.
- El diseño seguro no es parte de la cultura ni de la metodología (no se determinan flujos correctos ni estados de falla).
- El ciclo de vida de desarrollo no incorpora seguridad desde el inicio.

## ¿Cómo prevenirlo?

- Establecer y usar un ciclo de vida de desarrollo seguro ([SSDLC](../../secure-lifecycle/ssdlc-and-sdd/)).
- Usar patrones de diseño seguros y modelado de amenazas (ver [STRIDE](../../methodologies/microsoft-sdl/)).
- Escribir pruebas unitarias y de integración que validen que los flujos críticos resisten el modelo de amenazas.
- Mantener segregación en las capas de sistema y de red.
- Limitar el consumo de recursos por usuario o servicio.

## Escenario de ataque

Flujos de recuperación de credenciales basados en preguntas y respuestas secretas. Están prohibidos por NIST SP 800-63B, OWASP ASVS y OWASP Top 10 porque más de una persona puede conocer las respuestas; deben eliminarse y reemplazarse por un diseño seguro.

## Relación con ASVS

Capítulo **V2 Validation and Business Logic** (nivel 1: `2.1.1`, `2.2.1`, `2.2.2`, `2.3.1`; niveles 2 y 3: `2.3.3`, `2.3.4`, `2.4.1`, `2.3.5`). Cambio frente a 2021: era A04 y baja al puesto #6.

## Según la ficha oficial de OWASP

**Medidas adicionales de la ficha oficial:**

- Usar patrones de diseño seguros y componentes de «camino pavimentado» (*paved road*).
- Modelar las amenazas de los flujos críticos.
- Integrar la seguridad en las historias de usuario.
- Escribir pruebas de casos de abuso (*misuse cases*) además de las de uso normal.
- Segregar niveles y, en sistemas multiinquilino, a cada *tenant*.

**Para profundizar:**

- Ficha oficial: <https://top10.owasp.org/2025/A06_2025-Insecure_Design/>
- Capítulo ASVS: V2 Validation and Business Logic (según el mapeo del sitio)
- OWASP Cheat Sheets: [Secure Product Design](https://cheatsheetseries.owasp.org/cheatsheets/Secure_Product_Design_Cheat_Sheet.html)

<details>
<summary>Lista completa de las 39 CWE mapeadas</summary>

- [CWE-73](https://cwe.mitre.org/data/definitions/73.html): External Control of File Name or Path
- [CWE-183](https://cwe.mitre.org/data/definitions/183.html): Permissive List of Allowed Inputs
- [CWE-256](https://cwe.mitre.org/data/definitions/256.html): Plaintext Storage of a Password (Unprotected Storage of Credentials)
- [CWE-266](https://cwe.mitre.org/data/definitions/266.html): Incorrect Privilege Assignment
- [CWE-269](https://cwe.mitre.org/data/definitions/269.html): Improper Privilege Management
- [CWE-286](https://cwe.mitre.org/data/definitions/286.html): Incorrect User Management
- [CWE-311](https://cwe.mitre.org/data/definitions/311.html): Missing Encryption of Sensitive Data
- [CWE-312](https://cwe.mitre.org/data/definitions/312.html): Cleartext Storage of Sensitive Information
- [CWE-313](https://cwe.mitre.org/data/definitions/313.html): Cleartext Storage in a File or on Disk
- [CWE-316](https://cwe.mitre.org/data/definitions/316.html): Cleartext Storage of Sensitive Information in Memory
- [CWE-362](https://cwe.mitre.org/data/definitions/362.html): Concurrent Execution using Shared Resource with Improper Synchronization ('Race Condition')
- [CWE-382](https://cwe.mitre.org/data/definitions/382.html): J2EE Bad Practices: Use of System.exit()
- [CWE-419](https://cwe.mitre.org/data/definitions/419.html): Unprotected Primary Channel
- [CWE-434](https://cwe.mitre.org/data/definitions/434.html): Unrestricted Upload of File with Dangerous Type
- [CWE-436](https://cwe.mitre.org/data/definitions/436.html): Interpretation Conflict
- [CWE-444](https://cwe.mitre.org/data/definitions/444.html): Inconsistent Interpretation of HTTP Requests ('HTTP Request Smuggling')
- [CWE-451](https://cwe.mitre.org/data/definitions/451.html): User Interface (UI) Misrepresentation of Critical Information
- [CWE-454](https://cwe.mitre.org/data/definitions/454.html): External Initialization of Trusted Variables or Data Stores
- [CWE-472](https://cwe.mitre.org/data/definitions/472.html): External Control of Assumed-Immutable Web Parameter
- [CWE-501](https://cwe.mitre.org/data/definitions/501.html): Trust Boundary Violation
- [CWE-522](https://cwe.mitre.org/data/definitions/522.html): Insufficiently Protected Credentials
- [CWE-525](https://cwe.mitre.org/data/definitions/525.html): Use of Web Browser Cache Containing Sensitive Information
- [CWE-539](https://cwe.mitre.org/data/definitions/539.html): Use of Persistent Cookies Containing Sensitive Information
- [CWE-598](https://cwe.mitre.org/data/definitions/598.html): Use of GET Request Method With Sensitive Query Strings
- [CWE-602](https://cwe.mitre.org/data/definitions/602.html): Client-Side Enforcement of Server-Side Security
- [CWE-628](https://cwe.mitre.org/data/definitions/628.html): Function Call with Incorrectly Specified Arguments
- [CWE-642](https://cwe.mitre.org/data/definitions/642.html): External Control of Critical State Data
- [CWE-646](https://cwe.mitre.org/data/definitions/646.html): Reliance on File Name or Extension of Externally-Supplied File
- [CWE-653](https://cwe.mitre.org/data/definitions/653.html): Improper Isolation or Compartmentalization
- [CWE-656](https://cwe.mitre.org/data/definitions/656.html): Reliance on Security Through Obscurity
- [CWE-657](https://cwe.mitre.org/data/definitions/657.html): Violation of Secure Design Principles
- [CWE-676](https://cwe.mitre.org/data/definitions/676.html): Use of Potentially Dangerous Function
- [CWE-693](https://cwe.mitre.org/data/definitions/693.html): Protection Mechanism Failure
- [CWE-799](https://cwe.mitre.org/data/definitions/799.html): Improper Control of Interaction Frequency
- [CWE-807](https://cwe.mitre.org/data/definitions/807.html): Reliance on Untrusted Inputs in a Security Decision
- [CWE-841](https://cwe.mitre.org/data/definitions/841.html): Improper Enforcement of Behavioral Workflow
- [CWE-1021](https://cwe.mitre.org/data/definitions/1021.html): Improper Restriction of Rendered UI Layers or Frames
- [CWE-1022](https://cwe.mitre.org/data/definitions/1022.html): Use of Web Link to Untrusted Target with window.opener Access
- [CWE-1125](https://cwe.mitre.org/data/definitions/1125.html): Excessive Attack Surface

Fuente: [OWASP Top 10:2025](https://top10.owasp.org/2025/A06_2025-Insecure_Design/).

</details>
