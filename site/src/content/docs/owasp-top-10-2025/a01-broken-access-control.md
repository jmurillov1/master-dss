---
title: A01:2025 Broken Access Control
description: Control de acceso roto, incluyendo SSRF.
sidebar:
  order: 1
---

## Métricas 2025

40 CWEs mapeadas · tasa de incidencia máxima 20.15 % · promedio 3.74 % · 1,839,701 ocurrencias · 32,654 CVEs.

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
