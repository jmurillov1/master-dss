# Taller 6: Instalación de SonarQube

Asignatura: Diseño y Desarrollo de Software Seguro
Herramientas: Docker Engine 29.10.1 y Docker Compose v5.8.1 en WSL2, SonarQube Community Build 26.12.0.136340, PostgreSQL 17
Ambiente: **Docker sobre WSL2**, no Docker Desktop para Windows como indica el PDF. El resultado es el mismo (los mismos contenedores y el mismo `docker-compose.yml`), pero los pasos de instalación de Docker Desktop (sección 1 del PDF) no se ejecutaron.
Archivo de la definición: [`docker-compose.yml`](docker-compose.yml) (copiado del enunciado, sin cambios)

## 1. Docker

Docker ya estaba instalado y en ejecución en WSL2.

```bash
docker version --format '{{.Server.Version}}'   # 29.10.1
docker compose version                          # v5.8.1
cat /proc/sys/vm/max_map_count                  # 1048576
```

`vm.max_map_count` es 1 048 576, mayor que el mínimo de 524 288 que exige el motor de búsqueda interno de SonarQube (Elasticsearch), así que no hizo falta el ajuste del apartado de problemas del PDF.

![Captura 1: versiones de Docker y max_map_count](evidence/01-docker-versions.png)

*Captura 1: Docker y Docker Compose disponibles, y `vm.max_map_count` suficiente.*

## 2. Despliegue con Docker Compose

SonarQube necesita una base de datos para guardar los resultados. El `docker-compose.yml` define dos servicios:

| Servicio | Imagen | Función |
|---|---|---|
| `sonarqube` | `sonarqube:community` | Servidor de análisis, expuesto en `http://localhost:9001` |
| `sonar_db` | `postgres:17` | Base de datos donde SonarQube guarda los resultados |

Y seis volúmenes con nombre (`sonarqube_conf`, `_data`, `_extensions`, `_logs`, `_temp` y `sonar_db_data`), para que los datos sobrevivan al reinicio de los contenedores.

```bash
docker compose up -d
docker compose ps
```

Los dos contenedores quedaron en estado `Up` y `GET /api/system/status` respondió `{"version":"26.12.0.136340","status":"UP"}`.

![Captura 2: docker compose ps con los dos servicios Up](evidence/02-compose-up.png)

*Captura 2: contenedores `sonarqube` y `sonar_db` en ejecución.*

## 3. Primer ingreso

1. Abrir `http://localhost:9001` en el navegador.
2. Entrar con el usuario `admin` y la contraseña `admin`.
3. Cambiar la contraseña cuando el sistema lo pida.

La contraseña de `admin` se cambió en el primer ingreso (por la API `change_password`, con respuesta 204) por una generada aleatoriamente que no se guarda en el repositorio. Después se validó con `GET /api/authentication/validate` → `{"valid":true}`.

![Captura 3: sitio principal de SonarQube](evidence/03-sonarqube-home.png)

*Captura 3: SonarQube en `localhost:9001` tras iniciar sesión.*

## 4. Activación de OWASP (plugin de dependencias)

En `Administration → Marketplace` se buscó "dependency". Apareció **Dependency-Check 6.0.0** (OWASP, licencia LGPL 3, compatible con esta versión de SonarQube). Para instalar un plugin de terceros SonarQube exige aceptar el consentimiento de riesgo (*I understand the risk*): sin aceptarlo, la instalación devuelve `Can't install plugin without accepting firstly plugins risk consent`. Se aceptó, se instaló y se reinició el servidor.

Verificación: `GET /api/plugins/installed` lista `Dependency-Check 6.0.0`.

![Captura 4: plugin Dependency-Check instalado](evidence/04-plugin-installed.png)

*Captura 4: Dependency-Check 6.0.0 instalado en el Marketplace.*

## 5. Problemas encontrados

- **Ninguno bloqueante.** El contenedor arrancó a la primera, sin el problema de `vm.max_map_count` ni el de WSL del PDF.
- La instalación del plugin por API exige primero aceptar el consentimiento de riesgo, igual que en la interfaz.

## 6. Observaciones de seguridad

- Las credenciales de PostgreSQL (`sonar` / `sonar`) y la de administrador inicial (`admin` / `admin`) son las del laboratorio: sirven solo en un equipo local. En un entorno real se cambian y se guardan en un gestor de secretos, no en el `docker-compose.yml`.
- La contraseña de `admin` se cambia en el primer ingreso: es la cuenta que puede crear proyectos, generar tokens y configurar reglas.
- El puerto `9001` queda publicado en el equipo; no debe exponerse a una red no confiable.
- El plugin Dependency-Check es de terceros y exige aceptar un riesgo: conviene instalarlo solo si se va a usar.

## 7. Conclusión

Con dos contenedores y un solo archivo se obtiene un servidor de análisis estático reproducible: `docker compose up -d` lo levanta y `docker compose down` lo retira, sin instalar SonarQube ni PostgreSQL en el equipo. Los volúmenes conservan los datos entre reinicios. El servidor quedó en `UP`, con la contraseña de administrador cambiada y el plugin de OWASP instalado, y es la base del Taller 7, donde se conecta el IDE y se ejecuta el scanner sobre el proyecto Java.
