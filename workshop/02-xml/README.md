# Taller 2: Bomba XML (coercive parsing)

Un archivo XML con anidamiento extremo agota la memoria de un parser Java sin límites.

## Archivos

| Documento | Enlace |
| --- | --- |
| Enunciado | [PDF](Workshop%202%20-%20XML%20Injection%20bomb%20attacks.pdf) |
| Informe | [MD](report-workshop2-xml.md) |
| Aplicación corregida | [Carpeta](3.8.4_XML_Injections) |

## Resumen del informe

El parser SAX se crea con la configuración por defecto, sin límites de procesamiento.

Con `largeFile.xml`, de 905 MB y 80 millones de etiquetas, el proceso terminó con `OutOfMemoryError` en 2,5 segundos, con el heap limitado a 256 MB y el límite de profundidad del JDK desactivado. La propiedad vulnerada es la disponibilidad.

La corrección fija límites JAXP antes de crear el parser, deshabilita DOCTYPE y entidades externas, y añade un hilo con tiempo máximo de 10 segundos. El archivo se rechaza en 61 milisegundos.

## Infografía

![Infografía de taller 2](infograf%C3%ADa.png)

## Diagramas por pregunta

### ¿Cómo funciona el ataque?

```mermaid
flowchart LR
    A["XML con millones de etiquetas anidadas"] --> P["Parser sin límites"]
    P --> M["Consume la memoria"]
    M --> E["OutOfMemoryError"]
```

El atacante solo necesita que el sistema procese su archivo.

### ¿Cómo se mitiga?

```mermaid
flowchart TD
    X["Archivo XML"] --> L{"¿Supera los límites JAXP?"}
    L -- Sí --> R["Se rechaza"]
    L -- No --> T{"¿Termina en 10 segundos?"}
    T -- Sí --> OK["Parsing completado"]
    T -- No --> F["Se corta el proceso"]
```

Los límites cortan el ataque y el tiempo máximo queda como respaldo.

## Conclusión

La causa fue una configuración insegura por omisión. Los límites explícitos y el tiempo máximo la corrigen.

## Notas

Faltan 5 de las 5 capturas que cita el informe. Hay que agregarlas en `evidence/` antes de entregar. No ejecute el ataque fuera de un entorno aislado: puede bloquear la máquina.
