# Taller 2: Bomba XML (coercive parsing), A02:2025 Security Misconfiguration + A05:2025 Injection

Un archivo XML con anidamiento extremo agota la memoria de un parser Java sin límites.

## Archivos

| Documento | Enlace |
| --- | --- |
| Enunciado | [PDF](Workshop%202%20-%20XML%20Injection%20bomb%20attacks.pdf) |
| Informe | [MD](report-workshop2-xml.md) · [Word](DSS_Taller02_Grupo01.docx) · [PDF](DSS_Taller02_Grupo01.pdf) |
| Aplicación corregida | [Carpeta](3.8.4_XML_Injections) |

## Enunciado

Diapositiva "Taller: SQL Injection, XML Injection y XSS". Tres fases: identificar las vulnerabilidades, explotar las vulnerabilidades y corregir.

## Resumen del informe

El parser SAX se crea con la configuración por defecto, sin límites de procesamiento.

Con `largeFile.xml`, de 905 MB y 80 millones de etiquetas, el proceso abrió más de 5,4 millones de ellas antes de terminar con `OutOfMemoryError`. La propiedad vulnerada es la disponibilidad.

La corrección fija límites JAXP antes de crear el parser, deshabilita DOCTYPE y entidades externas, y añade un hilo con tiempo máximo de 10 segundos. El archivo se rechaza al llegar al elemento 64, antes de agotar el heap.

## OWASP, propiedades y principios (detalle en el informe, §6 y §7)

### OWASP Top 10:2025

| Categoría | Nota |
| --- | --- |
| A02 – Configuración de seguridad incorrecta | 16 CWEs mapeadas, incluye `CWE-611` (XXE). El parser se usa sin configuración de seguridad. |
| A05 – Inyección | 37 CWEs mapeadas. La entrada XML no confiable se procesa sin restricciones. |

### Propiedades del software seguro vulneradas

| Propiedad | Justificación |
| --- | --- |
| Disponibilidad (proceso) | Un solo archivo agota el heap y termina el proceso con `OutOfMemoryError`. |
| Disponibilidad (máquina anfitriona) | El consumo de recursos no queda contenido al proceso: puede bloquear toda la máquina. |

### Principios de diseño seguro incumplidos

| Principio | Cómo lo restaura el parche |
| --- | --- |
| Minimizar el área de ataque | El parser tenía habilitadas capacidades que la tarea no necesita: DOCTYPE, entidades externas, anidamiento sin límite. El parche las deshabilita. |
| Seguridad por defecto | El parser se crea con la configuración por defecto de `SAXParserFactory`, que no impone ningún límite. |
| Validación de datos de entrada | El archivo se procesaba sin verificar su tamaño, profundidad o complejidad antes de consumir recursos. El parche lo rechaza en cuanto excede un límite. |
| Defensa en profundidad | No había una segunda barrera (como un tiempo máximo) que contuviera el daño. El parche añade un hilo con límite de 10 segundos. |

## Infografía

![Infografía de taller 2](infographic.png)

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

Las dos técnicas quedan verificadas con captura: los límites JAXP rechazan `largeFile.xml` y el hilo con timeout se probó forzándolo a 1 ms contra `books.xml`, un archivo legítimo que así termina abortado. No ejecute el ataque fuera de un entorno aislado: puede bloquear la máquina.
