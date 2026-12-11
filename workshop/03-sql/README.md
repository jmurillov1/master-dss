# Taller 3: Inyección SQL (A05:2025 Injection)

El login de un programa Java permite entrar sin una contraseña válida.

## Archivos

| Documento | Enlace |
| --- | --- |
| Enunciado | [PDF](Workshop%203%20-%20SQL%20Injection.pdf) |
| Informe | [MD](report-workshop3-sql.md) · [Word](DSS_Taller03_Grupo01.docx) · [PDF](DSS_Taller03_Grupo01.pdf) |
| Aplicación corregida | [Carpeta](3.8.1_sql_injections) |

## Enunciado

Diapositiva "Taller: SQL Injection, XML Injection y XSS". Tres fases: identificar las vulnerabilidades, explotar las vulnerabilidades y corregir.

## Resumen del informe

La consulta se construye concatenando el usuario y la contraseña dentro del texto SQL.

La contraseña `' OR '1'='1` hace que la condición siempre sea verdadera, incluso con un usuario inexistente. Se evade la autenticación y, con `UNION SELECT`, se podría leer la tabla de usuarios.

La corrección usa `PreparedStatement` y valida el nombre de usuario con una lista blanca.

## OWASP, propiedades y principios (detalle en el informe, §6 y §7)

### OWASP Top 10:2025

| Categoría | Nota |
| --- | --- |
| A05 – Inyección | 37 CWEs mapeadas, incluye `CWE-89` (SQL Injection). Máxima tasa de incidencia 13.77 %. |

### Propiedades del software seguro vulneradas

| Propiedad | Justificación |
| --- | --- |
| Confidencialidad | Con `UNION SELECT` se podría leer la tabla completa de usuarios, incluidas las contraseñas. |
| Integridad | El login se evade por completo: se actúa con una identidad no verificada, sin la contraseña real ni, en algunos casos, un usuario real. |

### Principios de diseño seguro incumplidos

| Principio | Cómo lo restaura el parche |
| --- | --- |
| Validación de datos de entrada | No había ninguna validación de lo que el usuario escribe antes de usarlo para construir la consulta. El parche usa `PreparedStatement` (el valor viaja siempre como dato, nunca como texto SQL) y valida el usuario contra una lista blanca. |
| Defensa en profundidad | No existía ninguna otra barrera que frenara la inyección si la construcción de la consulta fallaba. La lista blanca ahora actúa como segunda capa. |

## Infografía

![Infografía de taller 3](infographic.png)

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

La VM se ejecutó en un equipo macOS, por lo que las capturas muestran ese entorno alrededor de la VM. La aplicación es vulnerable a propósito: ejecútela solo en un entorno local.

