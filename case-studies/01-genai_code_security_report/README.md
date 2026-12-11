# Caso 1: Seguridad del código generado por IA

El Banco Meridiano, ficticio, quiere usar asistentes de código en su módulo de transferencias interbancarias. El caso analiza qué modelo aprobar y con qué controles.

## Archivos

| Documento | Enlace |
| --- | --- |
| Enunciado | [PDF](Caso1_Seguridad_Codigo_IA_Veracode.pdf) |
| Fuente: captura de la página del informe de Veracode | [PDF](GenAI%20Code%20Security%20Report%202026%20-%20veracode.pdf) |
| Solución | [PDF](DSS_Caso_01_Grupo01.pdf) · [Word](DSS_Caso_01_Grupo01.docx) |

## Enunciado

Diapositiva "Caso de estudio 1: GenAI Code Security Report" (Veracode). Fases: Interpretación de datos y Análisis de decisión. El detalle de las preguntas está en el PDF del caso de la carpeta.

## Resumen del informe

La seguridad promedio del código generado por IA subió del 56 % al 62 %, pero Java (31 %) y la inyección de logs (12,55 %) siguen siendo un riesgo alto para el módulo de transferencias. El cross-site scripting, con una media del 18 %, afecta al frontend en JavaScript.

La tasa solo mide si el código de una tarea introdujo una vulnerabilidad detectable. No dice cuántas hay, qué tan graves son ni cómo se comportará el módulo del banco. Por eso el informe usa el reporte de Veracode para preseleccionar modelos y decidir dónde poner controles.

Para elegir el modelo, la seguridad pesa un 40 %, el cumplimiento normativo un 30 %, el costo total un 20 % y la integración un 10 %. Incumplir un requisito normativo obligatorio descarta al candidato. Los candidatos son Claude Opus 5.5 y GPT-6-Sol.

La política propuesta tiene tres puntos: aprobar modelos y versiones antes de usarlos, exigir revisión humana y análisis de seguridad en autenticación, autorización y registro de operaciones, y medir resultados cada mes con una evaluación a los seis meses.

## Infografía

![Infografía del caso 1](infographic.png)

## Diagramas por pregunta

### 1.1 ¿Qué mide la tasa de seguridad del 62 %?

```mermaid
flowchart LR
    T["80 tareas de programación"] --> M["Código de 17 modelos"]
    M --> P{"¿Tiene una vulnerabilidad detectable?"}
    P -- No --> S["Segura: 62 % en promedio"]
    P -- Sí --> V["Vulnerable: cerca del 38 %"]
```

La tasa cuenta las tareas que superan o no la prueba. No indica cuántas vulnerabilidades hay ni su gravedad, y no cubre fallas como los errores de autorización.

### 1.2 ¿Por qué la sintaxis correcta no es seguridad?

```mermaid
flowchart LR
    C["Consulta SQL que concatena la entrada del usuario"] --> A["Compila y devuelve resultados: sintaxis correcta"]
    C --> B["Permite inyección SQL: código inseguro"]
```

El modelo líder tiene 100 % de sintaxis y 73 % de seguridad, así que cerca del 27 % de sus tareas no pasa la prueba.

### 1.3 ¿Qué conclusiones sostiene el reporte?

```mermaid
flowchart TD
    R["Reporte de Veracode"] --> SI["Sí sostiene"]
    R --> NO["No sostiene"]
    SI --> S1["Los modelos difieren en seguridad"]
    SI --> S2["Java e inyección de logs son las áreas de mayor riesgo"]
    SI --> S3["El código generado necesita verificación"]
    NO --> N1["La tasa de vulnerabilidades del módulo del banco"]
    NO --> N2["Que un 73 % baste para producción"]
    NO --> N3["Costo, privacidad o estabilidad del proveedor"]
```

El reporte sirve para preseleccionar modelos y decidir dónde poner controles. El banco necesita además pruebas propias.

### 2.1 y 2.2 ¿Cómo se elige el modelo?

```mermaid
flowchart TD
    K["Criterios: seguridad 40 %, cumplimiento 30 %, costo 20 %, integración 10 %"] --> C["Candidatos: Claude Opus 5.5 y GPT-6-Sol, 73 % cada uno"]
    C --> P["Piloto en Java y JavaScript"]
    P --> N{"¿Cumple la normativa?"}
    N -- No --> X["Se descarta"]
    N -- Sí --> E["Con resultados similares, gana el menor costo total"]
```

No se elige el primer lugar de forma automática: hay empate en 73 %, faltan precios y no hay datos de estos modelos en Java ni en inyección de logs.

### 2.3 y 2.4 ¿Qué pasa con el tamaño, la especialización y la advertencia sobre proveedores?

```mermaid
flowchart TD
    A["Grandes 54,98 % y pequeños 51,45 %"] --> R["Se aprueba por resultados medidos, no por categoría"]
    B["Especializados 51,34 % y generales 53,62 %"] --> R
    W["Advertencia sin fuente sobre ciertos modelos"] --> V["Riesgo sin verificar, aplicado a todos los candidatos"]
    V --> E["Pedir evidencia al proveedor antes de aprobar"]
```

La evidencia incluye auditorías, el compromiso de no entrenar con datos del banco, la ubicación de los datos, los controles de acceso y el aviso de cambios de versión.

### 4.1 y 4.2 ¿Cómo se controla y se mide la política?

```mermaid
flowchart LR
    A["Modelo aprobado por el Comité"] --> B["Código asistido, identificado en el repositorio"]
    B --> C["Revisión humana y análisis de seguridad"]
    C --> D["Integración sin vulnerabilidades altas o críticas"]
    D --> E["Evaluación a los seis meses"]
    E --> F["Proceso: cumplimiento de controles, meta 100 %"]
    E --> G["Resultado: vulnerabilidades graves en producción por cada 100 cambios"]
```

La métrica de proceso muestra si se aplican los controles, y la de resultado, si bajan las vulnerabilidades. Ninguna garantiza que se detecte todo.

## Conclusión

Antes de aprobar un modelo, la solución recomienda probar Claude Opus 5.5 y GPT-6-Sol, ambos con 73 % de seguridad, en un piloto en Java y JavaScript. También pide controles automatizados y revisión humana.

## Notas

El documento sigue el formato de ejemplo de la universidad.
