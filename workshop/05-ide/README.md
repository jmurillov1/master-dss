# Taller 5: Análisis local con SonarQube for IDE

SonarQube for IDE encuentra 10 problemas en un programa de inicio de sesión sin ejecutarlo.

## Archivos

| Documento | Enlace |
| --- | --- |
| Enunciado | [PDF](Taller%205%20-Analisis%20local.pdf) |
| Informe | [MD](report-workshop5-sonarqube-ide.md) · [Word](DSS_Taller05_JordanMurillo.docx) · [PDF](DSS_Taller05_JordanMurillo.pdf) |
| Código vulnerable | [Carpeta](taller-sonarqube) |
| Código corregido | [Carpeta](taller-sonarqube-fixed) |
| Capturas de evidencia | [Carpeta](evidence) |

## Enunciado

Instalar Visual Studio Code y las extensiones, crear un proyecto Java sin herramientas de build, identificar cuántos y cuáles defectos reporta SonarQube y responder seis preguntas de control.

## Resumen del informe

`App.java` tiene 3 Vulnerabilidades (`S2077`, `S4790` y `S2245`) y 7 Code Smells. `AppFixed.java` corrige 9 de los 10, incluidas las 3 vulnerabilidades; queda `S1220`, de mantenibilidad.

## OWASP (detalle en el informe, §2 y §3)

| Categoría (Top 10:2025) | Hallazgo |
| --- | --- |
| A04 – Fallos criptográficos | Hash MD5 (CWE-327) y `Random` para tokens (CWE-338). |
| A05 – Inyección | Consulta SQL concatenada (CWE-89). |

## Infografía

![Infografía del taller 5](infographic.png)

## Diagramas por pregunta

### ¿Cómo se analiza?

```mermaid
flowchart LR
    C["Código en el editor"] --> S["SonarQube for IDE (local)"]
    S --> H["Panel de hallazgos"]
    H --> D["Detalle de la regla"]
    D --> C
```

### ¿Cómo se corrige la inyección SQL?

```mermaid
flowchart LR
    U["Entrada del usuario"] --> P["PreparedStatement"]
    P --> Q["La base de datos la trata como dato"]
```

## Conclusión

El análisis en el IDE permite corregir antes del commit, pero no reportó la contraseña fija como credencial ni los recursos sin cerrar, así que hace falta revisión humana.

## Notas

Se usó Visual Studio Code conectado a WSL (Ubuntu 24.04), sin VM ni Docker. `App.java` es vulnerable a propósito: ejecútelo solo en un entorno local.
