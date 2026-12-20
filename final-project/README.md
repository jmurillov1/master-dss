# Proyecto final: A01:2025 Broken Access Control

Un banco ficticio en el que una sesión válida basta para ver y mover lo que no es propio, y la misma API corregida.

## Archivos

| Documento | Enlace |
| --- | --- |
| Enunciado | [PDF](Proyecto-%20Desarrollo%20Dise%C3%B1o%20y%20Desarrollo%20Seguro.pdf) |
| Informe | [MD](report-final-project-a01.md) · [Word](DSS_Proyecto_Grupo01.docx) · [PDF](DSS_Proyecto_Grupo01.pdf) |
| Presentación | [PPTX](presentation-a01.pptx) · [Guía](presentation-guide.md) · [Guion](presentation-script.md) |
| API vulnerable | [Carpeta](vulnerable) |
| API corregida | [Carpeta](fixed) |
| Ataques automatizados | [Carpeta](e2e) · [Salida](evidence/attacks.txt) |
| Capturas de evidencia | [Carpeta](evidence) |

## Enunciado

Identificar los riesgos de OWASP, demostrar su presencia con un ejemplo práctico en SonarQube y aplicar el SSDLC para prevenirlos.

## Resumen del informe

El banco tiene dos versiones de la misma API: el servidor vulnerable comprueba quién es el usuario, pero no qué puede hacer. Los 11 ataques de `e2e/attacks.js` funcionan contra la versión vulnerable y ninguno contra la corregida; 5 usos legítimos responden igual en las dos.

SonarQube encontró 3 vulnerabilidades (`S4502`, `S5804` y `S2092`) y la versión corregida queda en 0. Las fallas de lógica de negocio, como el IDOR, no las detecta: hacen falta pruebas y revisión de código.

## Infografía

![Infografía del proyecto final](infographic.png)

## Diagramas por pregunta

### ¿Qué permite la falla?

```mermaid
flowchart LR
    M["Mallory con sesión o sitio atacante"] --> V["API vulnerable :8080"]
    V --> A["Cuenta de otro usuario (IDOR)"]
    V --> C["Transferencia forzada (CSRF)"]
    V --> S["Secreto de la intranet (SSRF)"]
```

### ¿Cómo se corrige?

```mermaid
flowchart LR
    P["Petición"] --> R{"¿Ruta permitida para el rol?"}
    R -->|No| D["401 o 403"]
    R -->|Sí| O{"¿Es el dueño y el token es válido?"}
    O -->|No| E["403 o 404"]
    O -->|Sí| K["Respuesta con los datos necesarios"]
```

### ¿Qué dice SonarQube?

```mermaid
flowchart LR
    V["Vulnerable: 3 vulnerabilidades, gate fallido"] -->|corregir y volver a analizar| F["Corregida: 0 vulnerabilidades, gate aprobado"]
```

### ¿Dónde entra el SSDLC?

```mermaid
flowchart LR
    A["Análisis: ASVS y permisos"] --> D["Diseño: STRIDE"]
    D --> I["Desarrollo: SonarQube for IDE"]
    I --> T["Pruebas: rol, dueño y SAST"]
    T --> O["Operación: registro y alertas"]
```

## Conclusión

El análisis estático complementa las pruebas y la revisión de código, pero no las reemplaza. El permiso se define antes de programar y se comprueba con una prueba que intente el acceso prohibido.

## Notas

Los contenedores corren en Docker sobre WSL2, no en la VM de VirtualBox, y los puertos solo se publican en `127.0.0.1`. `vulnerable/` es vulnerable a propósito: ejecútela solo en un entorno local. Para levantarlo, ver la sección 1 del [informe](report-final-project-a01.md).
