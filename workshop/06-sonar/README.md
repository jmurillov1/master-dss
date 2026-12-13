# Taller 6: Instalación de SonarQube

SonarQube y PostgreSQL levantados con Docker Compose, con la contraseña de administrador cambiada y el plugin OWASP Dependency-Check instalado.

## Archivos

| Documento | Enlace |
| --- | --- |
| Enunciado | [PDF](Taller%206%20-%20Instalaci%C3%B3n%20de%20SonarQube.pdf) |
| Informe | [MD](report-workshop6-sonarqube-install.md) · [Word](DSS_Taller06_Grupo01.docx) · [PDF](DSS_Taller06_Grupo01.pdf) |
| Definición de los contenedores | [docker-compose.yml](docker-compose.yml) |
| Capturas de evidencia | [Carpeta](evidence) |

## Enunciado

Instalar SonarQube con Docker como herramienta de inspección continua del código y activar el plugin de OWASP.

## Resumen del informe

El [`docker-compose.yml`](docker-compose.yml) define dos servicios: `sonarqube`, publicado en `http://localhost:9001`, y `sonar_db` (PostgreSQL 17). Se inició con volúmenes nuevos, se cambió la contraseña de `admin` en el primer ingreso y se instaló Dependency-Check 6.0.0 desde el Marketplace.

## Seguridad del servidor

| Riesgo | Medida |
| --- | --- |
| Credenciales por defecto (`admin`/`admin`) | Cambiarlas en el primer ingreso. |
| Claves de PostgreSQL en el `docker-compose.yml` | Válidas solo para el laboratorio; en un entorno real van en un gestor de secretos. |
| Puerto `9001` | No exponerlo a una red no confiable. |
| Plugins de terceros | Revisar el origen antes de aceptar el riesgo. |

## Infografía

![Infografía del taller 6](infographic.png)

## Diagramas por pregunta

### ¿Cómo se despliega?

```mermaid
flowchart LR
    N["Navegador"] -->|localhost:9001| S["Contenedor sonarqube"]
    S --> D["Contenedor sonar_db (PostgreSQL 17)"]
    D --> V[("Volumen con nombre")]
```

### ¿Cómo se deja listo el servidor?

```mermaid
flowchart LR
    A["docker compose up -d"] --> B["Ingreso admin/admin"]
    B --> C["Cambio de contraseña"]
    C --> M["Marketplace"]
    M --> P["Instalar Dependency-Check"]
    P --> R["Reiniciar el servidor"]
```

## Conclusión

Con un solo archivo se obtiene un servidor de análisis estático reproducible, que es la base del [Taller 7](../07-sast).

## Notas

Se usó Docker sobre WSL2 en lugar de Docker Desktop para Windows, así que no hay capturas de su instalación. El servidor se recreó después para el Taller 7 y ya no tiene instalado Dependency-Check; las capturas corresponden a la instalación del Taller 6.
