# Taller 3: Inyección SQL

El login de un programa Java permite entrar sin una contraseña válida.

## Archivos

| Documento | Enlace |
| --- | --- |
| Enunciado | [PDF](Workshop%203%20-%20SQL%20Injection.pdf) |
| Informe | [MD](report-workshop3-sql.md) |
| Aplicación corregida | [Carpeta](3.8.1_sql_injections) |

## Resumen del informe

La consulta se construye concatenando el usuario y la contraseña dentro del texto SQL.

La contraseña `' OR '1'='1` hace que la condición siempre sea verdadera, incluso con un usuario inexistente. Se evade la autenticación y, con `UNION SELECT`, se podría leer la tabla de usuarios.

La corrección usa `PreparedStatement` y valida el nombre de usuario con una lista blanca.

## Infografía

![Infografía de taller 3](infograf%C3%ADa.png)

## Diagramas por pregunta

### ¿Cómo funciona la inyección?

```mermaid
flowchart LR
    I["Texto con comilla"] --> C["Concatenado en la consulta"]
    C --> W["La condición queda siempre verdadera"]
    W --> L["Login exitoso"]
```

El texto del usuario deja de ser un dato y pasa a formar parte de la instrucción.

### ¿Cómo se corrige?

```mermaid
flowchart TD
    U["Usuario y contraseña"] --> V{"¿Usuario válido?"}
    V -- No --> F["Login rechazado"]
    V -- Sí --> P["Consulta con parámetros"]
    P --> R{"¿Coinciden?"}
    R -- Sí --> OK["Login exitoso"]
    R -- No --> F
```

Los parámetros se tratan siempre como datos. La lista blanca es una segunda barrera.

## Conclusión

La parametrización elimina la causa y la validación sirve de respaldo.

## Notas

Faltan 6 de las 6 capturas que cita el informe. Hay que agregarlas en `evidence/` antes de entregar.
