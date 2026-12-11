---
title: A08:2025 Software or Data Integrity Failures
description: Fallos de integridad de software y datos.
sidebar:
  order: 8
---

Una de las categorías con mayor impacto ponderado. Se relaciona con código e infraestructura que no protegen contra violaciones de integridad.

## Métricas 2025

14 CWEs mapeadas · incidencia máxima 8.98 % · promedio 2.75 % · explotación ponderada promedio 7.11 · impacto ponderado promedio 4.79 · cobertura máxima 78.52 % · cobertura promedio 45.49 % · 501,327 ocurrencias · 3,331 CVEs.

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
