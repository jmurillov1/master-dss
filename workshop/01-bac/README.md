# Taller 1: Control de acceso roto (A01:2025 Broken Access Control)

La aplicación Tic-Tac-Toe permite que un usuario autenticado lea y modifique las estadísticas de otro.

## Archivos

| Documento | Enlace |
| --- | --- |
| Enunciado | [PDF](Workshop%201-%20Broken%20Access%20Control.pdf) |
| Informe | [MD](report-workshop1-bac.md) · [Word](DSS_Taller01_Grupo01.docx) · [PDF](DSS_Taller01_Grupo01.pdf) |
| Aplicación corregida | [Carpeta](tictactoe) |

## Enunciado

Diapositiva "Taller 1: A01 Broken Access Control". Tres fases: identificar las vulnerabilidades, explotar las vulnerabilidades y analizar opciones de mitigar las vulnerabilidades.

## Resumen del informe

El servidor valida el token de la sesión, pero usa el parámetro `user` que envía el cliente sin compararlo con la identidad autenticada. Es un IDOR horizontal.

Con la sesión de un usuario se leyeron las estadísticas de otro y se le inyectaron 5 derrotas. Se afectan la confidencialidad y la integridad.

El parche guarda la identidad del token verificado y responde 403 cuando no coincide con el usuario pedido. Los accesos cruzados quedan bloqueados y el uso legítimo sigue funcionando.

## OWASP, propiedades y principios (detalle en el informe, §6 y §7)

### OWASP Top 10:2025

| Categoría | Nota |
| --- | --- |
| A01 – Control de acceso roto | 40 CWEs mapeadas, Max Incidence Rate 20.15 %. Indicador: IDOR (acceder/modificar el recurso de otro usuario). |

### Propiedades del software seguro vulneradas

| Propiedad | Justificación |
| --- | --- |
| Confidencialidad | Se leen las estadísticas de otro usuario. |
| Integridad | Se le inyectan 5 derrotas a otro usuario sin su participación. |
| Disponibilidad (secundaria) | Sin límite de tasa, la automatización podría llenar el sistema de datos falsos. |
| Trazabilidad | El cambio queda registrado a nombre de la víctima, no de quien lo hizo. |

### Principios de diseño seguro incumplidos

| Principio | Cómo lo restaura el parche |
| --- | --- |
| Seguridad por defecto | Si el usuario pedido no coincide con la sesión, el servidor permitía en vez de denegar. El parche responde 403 por defecto. |
| Privilegios mínimos | Cualquier usuario autenticado podía leer y escribir los datos de todos los demás. El parche limita a cada usuario a sus propios datos. |
| Validación de datos de entrada | La identidad del recurso salía de un parámetro editable por el cliente. El parche la toma del token verificado en el servidor. |
| Defensa en profundidad | No había una segunda barrera, como registro de los accesos rechazados o límite de tasa. |
| Separación de funciones | No existía separación entre autenticación (quién eres) y autorización (a qué puedes acceder). El parche la introduce. |
| Evitar la seguridad por oscuridad | Se asumía que los nombres de usuario de otros no serían conocidos, pero son enumerables. |

## Infografía

![Infografía de taller 1](infographic.png)

## Diagramas por pregunta

### ¿Dónde está la vulnerabilidad?

```mermaid
flowchart LR
    C["Cliente envía user"] --> S{"¿Token válido?"}
    S -- Sí --> D["Usa user sin compararlo con la sesión"]
    D --> B["Datos de cualquier usuario"]
```

El token prueba quién es el usuario, pero nadie comprueba a qué puede acceder.

### ¿Cómo se explota?

```mermaid
sequenceDiagram
    participant A as Usuario 1
    participant S as Servidor
    A->>S: Inicia sesión y recibe su token
    A->>S: Pide estadísticas del usuario 2
    S-->>A: Entrega los datos
    A->>S: Envía 5 derrotas a nombre del usuario 2
    S-->>A: Responde 200
```

Basta con cambiar un parámetro de la petición.

### ¿Cómo se corrige?

```mermaid
flowchart LR
    T["Identidad tomada del token"] --> Q{"¿user coincide?"}
    Q -- Sí --> OK["200"]
    Q -- No --> NO["403"]
```

La decisión se toma en el servidor, que el atacante no controla.

## Conclusión

La autenticación no reemplaza a la autorización. Conviene eliminar el parámetro `user` de la API y centralizar el control de acceso.

## Notas

Tras el parche se verificaron el `GET` y el `POST`: los dos quedan bloqueados con 403 cuando `user` no coincide con la sesión. La aplicación es vulnerable a propósito: ejecútela solo en un entorno local.
