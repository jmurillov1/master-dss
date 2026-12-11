# Caso 2: Incidente de CrowdStrike Falcon (Channel File 291)

El 19 de julio de 2024 una actualización de contenido de CrowdStrike Falcon provocó pantallazos azules en equipos Windows de todo el mundo. El caso analiza su causa, su impacto y los principios de seguridad que fallaron.

## Archivos

| Documento | Enlace |
| --- | --- |
| Fuente: análisis de causa raíz de CrowdStrike | [PDF](Channel-File-291-Incident-Root-Cause-Analysis-08.06.2024_es-LA.pdf) |
| Fuente: artículo de Computer Weekly | [PDF](Explicacio%CC%81n%20del%20caos%20de%20actualizaciones%20de%20CrowdStrike_%20Lo%20que%20necesita%20saber%20_%20Computer%20Weekly.pdf) |
| Solución | [PDF](DSS_Caso_02_Grupo01.pdf) · [Word](DSS_Caso_02_Grupo01.docx) |

## Enunciado

Diapositiva "Caso de estudio 2: CrowdStrike". Tres actividades:

1. Analizar causa e impacto.
2. Identificar las propiedades de ciberseguridad que se vieron afectadas.
3. Identificar los principios de diseño seguro que no se cumplieron a cabalidad.

## Resumen del informe

La actualización defectuosa se distribuyó entre las 04:09 y las 05:27 UTC y afectó a unos 8,5 millones de dispositivos Windows, menos del 1 % del total. Mac y Linux no se vieron afectados. La causa fue un fallo de software de CrowdStrike: la plantilla definía 21 parámetros, el sensor proporcionaba 20 y la lectura del parámetro faltante bloqueó el sistema.

El impacto alcanzó al transporte, la banca, la salud, el comercio y los medios. Algunos equipos requirieron recuperación manual, y la interrupción abrió oportunidades para intentos de phishing con falso soporte técnico.

La disponibilidad fue vulnerada, la integridad se afectó en la consistencia de la configuración y la trazabilidad pudo verse limitada. No se consideran vulneradas la confidencialidad ni el no repudio.

No se cumplieron la validación de entrada ni el error seguro, la defensa en profundidad no se cumplió a cabalidad y la seguridad por defecto tiene una oportunidad de mejora.

## Infografía

![Infografía del caso 2](infographic.png)

## Diagramas por pregunta

### 1. ¿Cuál fue la problemática?

```mermaid
flowchart LR
    P["La plantilla espera 21 parámetros"] --> I["Inconsistencia en Channel File 291"]
    S["El sensor entrega 20"] --> I
    I --> L["Lectura de memoria fuera de límites"]
    L --> B["Pantalla azul en Windows"]
```

Las pruebas anteriores usaban un comodín que no consultaba el parámetro 21. No fue un ciberataque ni una actualización de Microsoft.

### 2. ¿Cuál fue el impacto?

```mermaid
flowchart TD
    F["Actualización defectuosa: 8,5 millones de dispositivos"] --> T["Transporte: interrupciones"]
    F --> B["Banca: problemas de operación"]
    F --> S["Salud: acceso a sistemas afectado"]
    F --> A["Administradores de TI: recuperación, en parte manual"]
    F --> U["Usuarios finales: retrasos"]
```

El cambio se revirtió a los 78 minutos, pero algunos equipos ya bloqueados no podían recibir la corrección.

### 3. ¿Qué propiedades del software seguro se afectaron?

```mermaid
flowchart TD
    I["Incidente"] --> D["Disponibilidad: vulnerada"]
    I --> G["Integridad: afectada en la consistencia"]
    I --> T["Trazabilidad: posible afectación"]
    I --> N["Confidencialidad y no repudio: no se consideran vulnerados"]
```

La afectación principal fue la disponibilidad, porque los equipos y servicios no se podían usar.

### 4. ¿Qué principios de diseño seguro no se cumplieron?

```mermaid
flowchart LR
    R["Regla con 21 parámetros"] --> V["Validación de entrada: no la rechazó"]
    V --> D["Defensa en profundidad: pruebas y límites no la contuvieron"]
    D --> E["Error seguro: no hubo rechazo controlado"]
    E --> B["Bloqueo del sistema"]
```

La seguridad por defecto queda como oportunidad de mejora: las configuraciones incompatibles debieron rechazarse.

### 5. ¿Qué se recomienda?

```mermaid
flowchart LR
    A["Validar parámetros y límites"] --> B["Ampliar las pruebas"]
    B --> C["Desplegar por etapas y monitorear"]
    C --> D{"¿Hay fallos?"}
    D -- Sí --> E["Detener o revertir y recuperar"]
    D -- No --> F["Extender el despliegue"]
```

Además, el sensor debe rechazar de forma controlada el contenido inválido, y las organizaciones deben tener planes de continuidad.

## Conclusión

Las actualizaciones sin validación suficiente pueden comprometer los sistemas que protegen. La solución recomienda validar parámetros y límites de memoria, ampliar las pruebas, desplegar por etapas y mantener mecanismos de recuperación.

## Notas

La carpeta no incluye el enunciado del docente, así que los apartados "Resultado de aprendizaje" e "Instrucciones" se redactaron a partir de la solución. Compárelos con el enunciado original antes de entregar.
