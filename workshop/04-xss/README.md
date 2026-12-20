# Taller 4: XSS Comment Killer (A05:2025 Injection)

Un comentario con un script se ejecuta en el navegador de cualquier visitante.

## Archivos

| Documento | Enlace |
| --- | --- |
| Enunciado | [PDF](Workshop%204%20-%20XSS%20-%20Comment%20Killer.pdf) |
| Informe | [MD](report-workshop4-xss.md) · [Word](DSS_Taller04_Grupo01.docx) · [PDF](DSS_Taller04_Grupo01.pdf) |
| Aplicación corregida | [Carpeta](comment-killer) |
| Copia del repositorio de la docente (`liliantbo/UPS-A03-Taller3`), solo de referencia | [Carpeta](UPS-A03-Taller3) |
| Capturas de evidencia | [Carpeta](evidence) |

## Enunciado

Diapositiva "Taller: SQL Injection, XML Injection y XSS". Tres fases: identificar las vulnerabilidades, explotar las vulnerabilidades y corregir.

## Resumen del informe

`Comment.js` toma el texto de cada comentario y lo ejecuta con `eval()`, aunque React ya lo mostraba escapado.

Un comentario malicioso pide el correo al visitante y lo envía a un servidor del atacante. Se afectan la confidencialidad, la integridad y la disponibilidad.

La corrección elimina el `eval()` y añade una Content-Security-Policy.

## OWASP, propiedades y principios (detalle en el informe, §5 y §6)

### OWASP Top 10:2025

| Categoría | Nota |
| --- | --- |
| A05 – Inyección | 37 CWEs mapeadas, incluye `CWE-79` (Cross-site Scripting). |

### Propiedades del software seguro vulneradas

| Propiedad | Justificación |
| --- | --- |
| Confidencialidad | El payload envía el correo del visitante a un servidor del atacante. |
| Integridad | El atacante controla qué código corre y qué hace la página en el navegador de la víctima. |
| Disponibilidad | El diálogo (`prompt()`/`alert()`) bloquea el render de la página hasta que alguien responde. |

### Principios de diseño seguro incumplidos

| Principio | Cómo lo restaura el parche |
| --- | --- |
| Minimizar el área de ataque | `eval()` es una función innecesaria para mostrar comentarios y amplía lo que el atacante puede ejecutar. El parche la elimina. |
| Validación de datos de entrada | El comentario, escrito por cualquiera, se trataba como código de confianza. El parche lo trata siempre como texto. |
| Defensa en profundidad | No había otra capa (política de contenido) que frenara la ejecución aunque el `eval()` se colara. El parche añade una Content-Security-Policy. |

## Infografía

![Infografía de taller 4](infographic.png)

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

Las capturas muestran la pantalla completa del equipo anfitrión (Windows, con su barra de tareas) y la VM de Kali abierta en VirtualBox. Las dos técnicas quedan verificadas: sin el `eval()` no hay diálogos ni peticiones nuevas a `evil-api` (Capturas 8 a 10), y con el `eval()` restaurado la CSP lo bloquea (Captura 11). La restricción `connect-src` no se probó por separado. La aplicación es vulnerable a propósito: ejecútela solo en un entorno local.
