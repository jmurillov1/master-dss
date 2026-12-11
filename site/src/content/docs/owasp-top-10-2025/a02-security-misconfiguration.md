---
title: A02:2025 Security Misconfiguration
description: Configuración de seguridad incorrecta, CIS y XXE.
sidebar:
  order: 2
---

Sube al puesto #2 en 2025 (antes era #5).

## Métricas 2025

16 CWEs mapeadas · tasa de incidencia máxima 27.70 % · promedio 3.00 % · 719,084 ocurrencias · 1,375 CVEs.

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
