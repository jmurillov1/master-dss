---
title: A01:2025 Broken Access Control
description: Control de acceso roto, incluyendo SSRF.
sidebar:
  order: 1
---

## Métricas 2025

| CWEs | Incidencia máx. / prom. | Cobertura máx. / prom. | Explotación / impacto | Ocurrencias | CVEs |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 40 | 20.15 % / 3.74 % | 100.00 % / 42.93 % | 7.04 / 3.84 | 1,839,701 | 32,654 |

## CWEs destacadas

- `CWE-200`: exposición de información confidencial a un actor no autorizado.
- `CWE-201`: inserción de información confidencial en datos enviados.
- `CWE-352`: falsificación de solicitudes entre sitios (CSRF).
- `CWE-918`: falsificación de solicitudes del lado del servidor (SSRF).

## Indicadores de vulnerabilidad

Violación de privilegio mínimo, bypass de chequeos, ver o editar la cuenta de otra persona (IDOR), APIs sin control en `POST`/`PUT`/`DELETE`, escalamiento de privilegios, manipulación de metadatos y CORS mal configurado.

## Prevención

- Denegar por defecto.
- Usar mecanismos reutilizables de control de acceso.
- Deshabilitar el listado de directorios.
- Registrar las fallas y alertar.
- Invalidar los identificadores de sesión en el servidor al hacer logout.

## Ejemplo de código

Roles codificados en duro (vulnerable):

```java
if (user.hasRole("ADMIN") || user.hasRole("MANAGER")) {
    deleteAccount();
}
```

Permisos granulares (recomendado):

```java
if (user.hasAccess("DELETE_ACCOUNT")) {
    deleteAccount();
}
```

## SSRF (CWE-918) dentro de A01

El servidor accede a recursos internos o externos que el usuario no debería alcanzar. Vectores comunes:

| Vector | Qué se busca |
| --- | --- |
| `http://127.0.0.1/admin` | Paneles de administración locales. |
| `http://192.168.1.10:8080` | Servicios de red interna no expuestos a Internet. |
| `http://169.254.169.254/latest/meta-data/` | Metadatos de nube (AWS, GCP, Azure) para obtener credenciales temporales. |
| `file:///etc/passwd` | Lectura de archivos locales si la librería acepta el esquema `file://`. |

**Mitigación:** lista de permitidos (*allowlist*) con dominios confiables y verificación estricta, sensible a mayúsculas y minúsculas.

## Relación con ASVS

Capítulo **V8 Authorization** (nivel 1: `8.2.1`, `8.2.2`, `8.3.1`; niveles 2 y 3: `8.2.3`, `8.4.2`).

## Según la ficha oficial de OWASP

**Medidas adicionales de la ficha oficial:**

- Implementar el control de acceso una sola vez y reutilizarlo en toda la aplicación.
- Hacer cumplir la propiedad de los registros: cada usuario solo opera sobre sus propios datos.
- Aplicar los límites de negocio en los modelos de dominio.
- Limitar la tasa de peticiones a APIs y controladores, y usar JWT de corta duración.
- Probar el control de acceso con pruebas unitarias y de integración.

**Para profundizar:**

- Ficha oficial: <https://top10.owasp.org/2025/A01_2025-Broken_Access_Control/>
- Capítulo ASVS: V8 Authorization
- OWASP Cheat Sheets: [Authorization](https://cheatsheetseries.owasp.org/cheatsheets/Authorization_Cheat_Sheet.html)

<details>
<summary>Lista completa de las 40 CWE mapeadas</summary>

- [CWE-22](https://cwe.mitre.org/data/definitions/22.html): Path Traversal
- [CWE-23](https://cwe.mitre.org/data/definitions/23.html): Relative Path Traversal
- [CWE-36](https://cwe.mitre.org/data/definitions/36.html): Absolute Path Traversal
- [CWE-59](https://cwe.mitre.org/data/definitions/59.html): Link Following
- [CWE-61](https://cwe.mitre.org/data/definitions/61.html): UNIX Symbolic Link (Symlink) Following
- [CWE-65](https://cwe.mitre.org/data/definitions/65.html): Windows Hard Link
- [CWE-200](https://cwe.mitre.org/data/definitions/200.html): Exposure of Sensitive Information to an Unauthorized Actor
- [CWE-201](https://cwe.mitre.org/data/definitions/201.html): Exposure of Sensitive Information Through Sent Data
- [CWE-219](https://cwe.mitre.org/data/definitions/219.html): Storage of File with Sensitive Data Under Web Root
- [CWE-276](https://cwe.mitre.org/data/definitions/276.html): Incorrect Default Permissions
- [CWE-281](https://cwe.mitre.org/data/definitions/281.html): Improper Preservation of Permissions
- [CWE-282](https://cwe.mitre.org/data/definitions/282.html): Improper Ownership Management
- [CWE-283](https://cwe.mitre.org/data/definitions/283.html): Unverified Ownership
- [CWE-284](https://cwe.mitre.org/data/definitions/284.html): Improper Access Control
- [CWE-285](https://cwe.mitre.org/data/definitions/285.html): Improper Authorization
- [CWE-352](https://cwe.mitre.org/data/definitions/352.html): Cross-Site Request Forgery (CSRF)
- [CWE-359](https://cwe.mitre.org/data/definitions/359.html): Exposure of Private Personal Information to an Unauthorized Actor
- [CWE-377](https://cwe.mitre.org/data/definitions/377.html): Insecure Temporary File
- [CWE-379](https://cwe.mitre.org/data/definitions/379.html): Creation of Temporary File in Directory with Insecure Permissions
- [CWE-402](https://cwe.mitre.org/data/definitions/402.html): Transmission of Private Resources into a New Sphere ('Resource Leak')
- [CWE-424](https://cwe.mitre.org/data/definitions/424.html): Improper Protection of Alternate Path
- [CWE-425](https://cwe.mitre.org/data/definitions/425.html): Direct Request ('Forced Browsing')
- [CWE-441](https://cwe.mitre.org/data/definitions/441.html): Unintended Proxy or Intermediary ('Confused Deputy')
- [CWE-497](https://cwe.mitre.org/data/definitions/497.html): Exposure of Sensitive System Information to an Unauthorized Control Sphere
- [CWE-538](https://cwe.mitre.org/data/definitions/538.html): Insertion of Sensitive Information into Externally-Accessible File or Directory
- [CWE-540](https://cwe.mitre.org/data/definitions/540.html): Inclusion of Sensitive Information in Source Code
- [CWE-548](https://cwe.mitre.org/data/definitions/548.html): Exposure of Information Through Directory Listing
- [CWE-552](https://cwe.mitre.org/data/definitions/552.html): Files or Directories Accessible to External Parties
- [CWE-566](https://cwe.mitre.org/data/definitions/566.html): Authorization Bypass Through User-Controlled SQL Primary Key
- [CWE-601](https://cwe.mitre.org/data/definitions/601.html): URL Redirection to Untrusted Site ('Open Redirect')
- [CWE-615](https://cwe.mitre.org/data/definitions/615.html): Inclusion of Sensitive Information in Source Code Comments
- [CWE-639](https://cwe.mitre.org/data/definitions/639.html): Authorization Bypass Through User-Controlled Key
- [CWE-668](https://cwe.mitre.org/data/definitions/668.html): Exposure of Resource to Wrong Sphere
- [CWE-732](https://cwe.mitre.org/data/definitions/732.html): Incorrect Permission Assignment for Critical Resource
- [CWE-749](https://cwe.mitre.org/data/definitions/749.html): Exposed Dangerous Method or Function
- [CWE-862](https://cwe.mitre.org/data/definitions/862.html): Missing Authorization
- [CWE-863](https://cwe.mitre.org/data/definitions/863.html): Incorrect Authorization
- [CWE-918](https://cwe.mitre.org/data/definitions/918.html): Server-Side Request Forgery (SSRF)
- [CWE-922](https://cwe.mitre.org/data/definitions/922.html): Insecure Storage of Sensitive Information
- [CWE-1275](https://cwe.mitre.org/data/definitions/1275.html): Sensitive Cookie with Improper SameSite Attribute

Fuente: [OWASP Top 10:2025](https://top10.owasp.org/2025/A01_2025-Broken_Access_Control/).

</details>
