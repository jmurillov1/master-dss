# Taller 4: XSS Comment Killer

Un comentario con un script se ejecuta en el navegador de cualquier visitante.

## Archivos

| Documento | Enlace |
| --- | --- |
| Enunciado | [PDF](Workshop%204%20-%20XSS%20-%20Comment%20Killer.pdf) |
| Informe | [MD](report-workshop4-xss.md) |
| Aplicación corregida | [Carpeta](comment-killer) |
| Capturas de evidencia | [Carpeta](evidence) |

## Resumen del informe

`Comment.js` toma el texto de cada comentario y lo ejecuta con `eval()`, aunque React ya lo mostraba escapado.

Un comentario malicioso pide el correo al visitante y lo envía a un servidor del atacante. Se afectan la confidencialidad, la integridad y la disponibilidad.

La corrección elimina el `eval()` y añade una Content-Security-Policy.

## Infografía

![Infografía de taller 4](infograf%C3%ADa.png)

## Diagramas por pregunta

### ¿Cómo se explota?

```mermaid
sequenceDiagram
    participant A as Atacante
    participant B as Blog
    participant V as Visitante
    A->>B: Publica un comentario con script
    V->>B: Carga la página
    B-->>V: El front ejecuta el comentario
    V->>A: Envía su correo
```

El comentario queda guardado, así que el ataque se repite en cada visita.

### ¿Cómo se corrige?

```mermaid
flowchart LR
    C["Comentario"] --> T["Se muestra como texto"]
    T --> P{"¿Intenta ejecutarse un script no permitido?"}
    P -- Sí --> B["La política de contenido lo bloquea"]
    P -- No --> OK["Página normal"]
```

Quitar el `eval()` elimina la causa. La política de contenido protege si alguien reintroduce un fallo parecido.

## Conclusión

La corrección de más impacto es eliminar el `eval()`.

## Notas

Faltan 9 de las 10 capturas que cita el informe. Hay que agregarlas en `evidence/` antes de entregar. La aplicación es vulnerable a propósito: ejecútela solo en un entorno local.
