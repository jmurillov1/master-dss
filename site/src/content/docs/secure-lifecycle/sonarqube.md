---
title: Análisis estático con SonarQube
description: Métricas, tipos de issue, severidades, calificaciones, perfiles de calidad y Quality Gates.
sidebar:
  order: 6
---

**SonarQube** analiza el código fuente en más de 40 lenguajes para detectar **bugs**, **vulnerabilidades** y **code smells**. Es la parte de [análisis estático](../risk-and-devsecops/) del flujo DevSecOps.

## Componentes

| Componente | Qué hace |
| --- | --- |
| **SonarQube Community Build** (26.12) | Servidor gratuito de verificación de código; bloquea el código que no cumple las condiciones definidas. |
| **SonarQube Cloud** | La plataforma en la nube. |
| **SonarQube for IDE** | Analiza el código mientras se escribe; se instala desde el *marketplace* de cada IDE. |

En **modo conectado**, el IDE aplica las mismas reglas que el servidor y recibe aviso cuando cambia el estado del *Quality Gate*. Algunos hallazgos, como las inyecciones, solo aparecen con la conexión activa.

```mermaid
flowchart LR
  I["IDE<br/>detección temprana"] <-->|modo conectado| S["Servidor<br/>validación final"]
  S --> G{"Quality Gate"}
  G --> P["Passed"]
  G --> F["Failed"]
```

## Métricas principales

| Métrica | Qué mide |
| --- | --- |
| **Complejidad ciclomática** | Puntos de decisión de cada función (`if`, bucles, `case`, `&&`, `\|\|`). |
| **Código duplicado** | Líneas o bloques repetidos. |
| **Cobertura** | Porcentaje de líneas ejecutables y condiciones que cubren las pruebas. |
| **Issues** | Problemas detectados por las reglas; cada uno afecta una o más cualidades del software. |

## Tipos de issue y cualidades

| Cualidad | Pregunta que responde | Tipo de problema |
| --- | --- | --- |
| **Seguridad** | ¿Puede explotarlo un atacante? | Vulnerabilidad y *Security Hotspot* (código sensible que requiere revisión humana) |
| **Confiabilidad** | ¿Puede fallar en ejecución? | *Bug* |
| **Mantenibilidad** | ¿Es difícil de entender, modificar o probar? | *Code Smell* |

## Severidad y calificación

La calificación de cada cualidad depende del peor *issue* abierto.

| Severidad | Qué implica | Calificación |
| --- | --- | :---: |
| *(ninguna o* Info*)* | Recomendaciones sin impacto esperado. | **A** |
| **Low** | Impacto leve; puede corregirse en una iteración futura. | **B** |
| **Medium** | Impacto moderado; corregir en el ciclo actual. | **C** |
| **High** | Corregir antes de llevar el código a producción. | **D** |
| **Blocker** | Alta probabilidad de afectar el comportamiento; corregir de inmediato. | **E** |

## Perfiles de calidad e informes

Un **perfil de calidad** (*Quality Profile*) es el conjunto de reglas que se aplican en cada análisis. Cada lenguaje tiene el suyo; *Sonar way* es el predeterminado y puede personalizarse.

Los informes muestran *issues* por cualidad y severidad, vulnerabilidades y *Security Hotspots*, cobertura, código duplicado y complejidad ciclomática y cognitiva.

## Quality Gates

Un **Quality Gate** decide si el proyecto pasa o no. Cada condición define:

1. Si aplica al código nuevo (*New Code*) o a todo el código (*Overall Code*).
2. La métrica (cobertura, líneas duplicadas, complejidad, calificación de seguridad, etc.).
3. El operador de comparación (mayor que, menor que, peor que).
4. El valor de error.

También se indica a qué proyectos se aplica.

| Criticidad | Ejemplo de condiciones (modo MQR) |
| --- | --- |
| **Baja** (herramientas internas, prototipos) | Sin *issues* nuevos *Blocker*; cobertura del código nuevo ≥ 60 %. |
| **Media** (aplicaciones de negocio) | Sin *issues* nuevos *Blocker* ni *High*; *Security Hotspots* revisados; cobertura del código nuevo ≥ 80 %; duplicación del código nuevo < 3 %. |
| **Alta** (finanzas, datos sensibles, sistemas críticos) | Lo anterior, más calificación **A** de seguridad y confiabilidad en todo el código; sin *issues* de seguridad *Medium* o superiores; cobertura general mínima definida. |
