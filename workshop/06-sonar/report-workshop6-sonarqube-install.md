# Taller 6: Instalación de SonarQube

Asignatura: Diseño y Desarrollo de Software Seguro
Herramientas: Docker Engine 29.10.1 y Docker Compose v5.8.1 en WSL2, SonarQube Community Build 26.12.0.136340, PostgreSQL 17
Ambiente: Docker sobre WSL2, no Docker Desktop para Windows como indica el PDF. El resultado es el mismo (los mismos contenedores y el mismo `docker-compose.yml`), pero los pasos de instalación de Docker Desktop (sección 1 del PDF) no se ejecutaron.
Archivo de la definición: [`docker-compose.yml`](docker-compose.yml) (copiado del enunciado, sin cambios)

## 1. Docker

Docker ya estaba instalado y en ejecución en WSL2 (Engine 29.10.1, Compose v5.8.1), por eso no se repitió la instalación de Docker Desktop.

## 2. Despliegue con Docker Compose

El [`docker-compose.yml`](docker-compose.yml) define dos servicios:

| Servicio | Imagen | Función |
|---|---|---|
| `sonarqube` | `sonarqube:community` | Servidor de análisis, expuesto en `http://localhost:9001` |
| `sonar_db` | `postgres:17` | Base de datos donde SonarQube guarda los resultados |

Los volúmenes con nombre conservan los datos entre reinicios. El laboratorio se inició desde cero (volúmenes nuevos):

```bash
docker compose up -d
docker compose ps
```

![Captura 1: volúmenes creados y contenedores `sonarqube` y `sonar_db` en estado `Up`](evidence/01-compose-up.png)

*Captura 1: volúmenes creados y contenedores `sonarqube` y `sonar_db` en estado `Up`.*

## 3. Primer ingreso

Abrir `http://localhost:9001` e ingresar con `admin` / `admin`.

![Captura 2: pantalla de inicio de sesión](evidence/02-login.png)

*Captura 2: pantalla de inicio de sesión.*

SonarQube obliga a cambiar la contraseña por defecto.

![Captura 3: cambio obligatorio de la contraseña](evidence/03-update-password.png)

*Captura 3: cambio obligatorio de la contraseña.*

Después aparece el sitio principal, sin ningún proyecto.

![Captura 4: sitio principal de SonarQube vacío](evidence/04-sonarqube-home-empty.png)

*Captura 4: sitio principal de SonarQube vacío.*

## 4. Activación de OWASP

En `Administration → Marketplace`, aceptar *I understand the risk* y buscar "dependency". Aparece **Dependency-Check 6.0.0**, de OWASP.

![Captura 5: plugin Dependency-Check antes de instalarlo](evidence/05-marketplace-dependency-check.png)

*Captura 5: plugin Dependency-Check antes de instalarlo.*

Al pulsar *Install*, SonarQube pide reiniciar el servidor.

![Captura 6: aviso de reinicio pendiente](evidence/06-restart-server.png)

*Captura 6: aviso de reinicio pendiente.*

Tras pulsar *Restart Server* y confirmar, el plugin queda instalado.

![Captura 7: Dependency-Check 6.0.0 instalado](evidence/07-plugin-installed.png)

*Captura 7: Dependency-Check 6.0.0 instalado.*

## 5. Observaciones de seguridad

- Las credenciales de PostgreSQL (`sonar` / `sonar`) y la inicial `admin` / `admin` sirven solo para un laboratorio local. En un entorno real se cambian y se guardan en un gestor de secretos, no en el `docker-compose.yml`.
- La cuenta `admin` puede crear proyectos, generar tokens y configurar reglas, por eso su contraseña se cambia en el primer ingreso.
- El puerto `9001` no debe exponerse a una red no confiable.
- El plugin es de terceros y exige aceptar un riesgo antes de instalarlo.

## 6. Conclusión

Con dos contenedores y un solo archivo se obtiene un servidor de análisis estático reproducible: `docker compose up -d` lo levanta sin instalar SonarQube ni PostgreSQL en el equipo. El servidor quedó funcionando, con la contraseña de administrador cambiada y el plugin de OWASP instalado. Es la base del Taller 7.
