# Taller 1: Control de acceso roto

La aplicación Tic-Tac-Toe permite que un usuario autenticado lea y modifique las estadísticas de otro.

## Archivos

| Documento | Enlace |
| --- | --- |
| Enunciado | [PDF](Workshop%201-%20Broken%20Access%20Control.pdf) |
| Informe | [MD](report-workshop1-bac.md) |
| Aplicación corregida | [Carpeta](tictactoe) |

## Resumen del informe

El servidor valida el token de la sesión, pero usa el parámetro `user` que envía el cliente sin compararlo con la identidad autenticada. Es un IDOR horizontal.

Con la sesión de un usuario se leyeron las estadísticas de otro y se le inyectaron 5 derrotas. Se afectan la confidencialidad y la integridad.

El parche guarda la identidad del token verificado y responde 403 cuando no coincide con el usuario pedido. Los accesos cruzados quedan bloqueados y el uso legítimo sigue funcionando.

## Infografía

![Infografía de taller 1](infograf%C3%ADa.png)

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

Faltan 8 de las 8 capturas que cita el informe. Hay que agregarlas en `evidence/` antes de entregar. La aplicación es vulnerable a propósito: ejecútela solo en un entorno local.
