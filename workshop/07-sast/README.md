# Taller 7: Análisis estático de código con SonarQube

El mismo programa de inicio de sesión da 3, 10 o 0 hallazgos según las reglas y el código que se analicen.

## Archivos

| Documento | Enlace |
| --- | --- |
| Enunciado | [PDF](Taller%207_%20An%C3%A1lisis%20Est%C3%A1tico%20de%20C%C3%B3digo.pdf) |
| Informe | [MD](report-workshop7-sast.md) · [Word](DSS_Taller07_Grupo01.docx) · [PDF](DSS_Taller07_Grupo01.pdf) |
| Código vulnerable | [Carpeta](java-sonarqube) |
| Código corregido | [Carpeta](java-sonarqube-fixed) |
| Capturas de evidencia | [Carpeta](evidence) |

## Enunciado

Analizar `App.java` con SonarQube for IDE y con el scanner, revisar los hallazgos, corregir un defecto y volver a analizar. Práctica adicional: un Quality Gate más estricto y la corrección de todos los issues.

## Resumen del informe

Con el perfil por defecto hay 3 hallazgos (`S2077`, `S4790` y `S2245`) y el Quality Gate **Sonar way** pasa. Con el perfil **UPS Java Seguro** son 10, y con el gate **UPS Estricto** el análisis falla. `AppFixed.java` queda en 0 issues y solo incumple la cobertura de pruebas.

## OWASP (detalle en el informe, §4 y §5)

| Categoría (Top 10:2025) | Hallazgo |
| --- | --- |
| A04 – Fallos criptográficos | Hash MD5 (CWE-327) y `Random` para tokens (CWE-338). |
| A05 – Inyección | Consulta SQL concatenada (CWE-89). |
| A07 – Fallos de autenticación | Contraseña escrita en el código (CWE-798). |

## Infografía

![Infografía del taller 7](infographic.png)

## Diagramas por pregunta

### ¿Cómo se analiza?

```mermaid
flowchart LR
    I["VS Code: SonarQube for IDE"] <-->|modo conectado| S["SonarQube"]
    C["sonar-scanner-cli"] -->|código y clases| S
    S --> G{"Quality Gate"}
    G --> P["Passed"]
    G --> F["Failed"]
```

### ¿Qué cambia al corregir?

```mermaid
flowchart LR
    A["App.java: 3 hallazgos"] -->|MD5 por SHA-256| B["2 hallazgos"]
    A -->|reescritura en AppFixed.java| C["0 issues"]
```

SHA-256 cierra el aviso, pero no sirve para contraseñas. `AppFixed.java` usa PBKDF2 con sal.

## Conclusión

El resultado depende del código y de la configuración. Community Build no reportó la contraseña fija ni los recursos sin cerrar, así que hace falta revisión humana.

## Notas

Se usó Docker sobre WSL2 en lugar de Docker Desktop, y el scanner usa `--network host` con `http://localhost:9001`. La aplicación de `java-sonarqube/` es vulnerable a propósito: ejecútela solo en un entorno local.
