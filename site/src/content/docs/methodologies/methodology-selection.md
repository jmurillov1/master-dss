---
title: Cómo elegir una metodología
description: Proceso para comparar metodologías de desarrollo seguro contra el entorno de un proyecto.
sidebar:
  order: 5
---

Las metodologías de esta sección ([SAMM](../owasp-samm/), [Correctness by Construction](../correctness-by-construction/), [Microsoft SDL](../microsoft-sdl/) y [DevSecOps](../devsecops-toolchain/)) no son intercambiables. Para elegir una:

1. Leer la información del entorno del proyecto.
2. Hacer un análisis comparativo de las metodologías.
3. Contrastar cada metodología con el entorno del proyecto.
4. Evaluar cuál se acerca mejor a las necesidades.

## Qué mirar en el entorno

Un escenario ilustra el criterio: una empresa estatal de combustibles quiere un software para registrar y reportar controles de cisternas. Datos que pesan en la decisión:

- Ya existe software similar en otras áreas y plantas del mismo rubro.
- No hubo cambios sustanciales en las prácticas ni en los cálculos analíticos, estandarizados por reglamentos internacionales y gubernamentales.

Es decir, conviene preguntarse por la **estabilidad de los requisitos**, la **criticidad** del sistema, el **software previo** reutilizable y la **madurez** del equipo.

## Comparativa rápida

| Metodología | Foco | Encaja mejor cuando |
| --- | --- | --- |
| **SAMM** | Medir y mejorar la madurez de toda la organización. | Se quiere evaluar y hacer evolucionar prácticas existentes. |
| **Correctness by Construction** | Evitar errores con métodos formales. | El sistema es de seguridad crítica. |
| **Microsoft SDL** | Controles de seguridad por fase, con 16 procedimientos. | Hay un ciclo de desarrollo definido que reforzar. |
| **DevSecOps** | Automatizar la seguridad dentro del flujo CI/CD. | Se entrega de forma continua y ágil. |

*La columna "Encaja mejor cuando" es una síntesis de estudio a partir de los propósitos descritos en la página de cada metodología, no una cita literal.*
