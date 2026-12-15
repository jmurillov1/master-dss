# Plan: lo que falta del proyecto final A01:2025 (Grupo 01)

## Qué pide el docente

Enunciado: identificar el riesgo, demostrarlo con un ejemplo en SonarQube for IDE y SonarQube, corregirlo y volver a analizar, y explicar propiedades afectadas, principios de diseño y prácticas del SDLC. Entregables: documento, código con riesgo y corregido, y presentación con el SSDLC.

Indicación adicional: construir el documento SDLC y SSDLC, contar cómo se abordó y cómo se detectó cada problema, y aplicar *software security*.

## Estado

| Parte | Estado |
|---|---|
| Versión vulnerable y corregida | Hechas y probadas |
| Docker Compose sin root | Hecho |
| Infisical (opcional, no se califica) | Configurado |
| Fase A: pruebas, script de ataques y configuración de SonarQube | Hecha |
| Fase A2: seis casos más de A01 | Hecha; código congelado |
| SonarQube y capturas, documento, presentación | Pendiente |

## Fases

**Fase A. Preparar el análisis** (asistente)
- Pruebas JUnit/MockMvc en las dos API, con cobertura JaCoCo.
- `e2e/`: script que ejecuta los mismos ataques contra las dos API e imprime el resultado.
- Dos proyectos con el mismo alcance: `bank-a01-vulnerable` y `bank-a01-fixed`. `scan.sh` compila, prueba, escanea y guarda los resultados.
- Al terminar, **el código queda congelado**: un cambio posterior obliga a repetir capturas.

**Fase A2. Cubrir las formas de fallo de A01** (asistente; hecha)

No es posible demostrar las 40 CWE. Se cubren las formas de fallo que describe OWASP, más SSRF. Ya están IDOR, CSRF y CORS. Se añaden seis casos, iguales en funciones en las dos API:

| # | Caso y petición | Versión vulnerable | Versión corregida | CWE | ASVS |
|---|---|---|---|---|---|
| 1 | Transferir desde otra cuenta: `POST /api/transfers` con `from` | Acepta cualquier origen | Verifica el dueño; 404 | 639, 862 | 8.2.2 |
| 2 | Navegación forzada a administración: `GET /api/admin/users` | Basta con iniciar sesión | Rol `ADMIN`; denegar por defecto; 403 | 425, 862 | 8.2.1 |
| 3 | Manipular la cookie de rol: `GET /api/admin/audit` | Confía en la cookie `role` | Usa el rol de la sesión en el servidor; 403 | 863 | 8.3.1 |
| 4 | SSRF: `POST /api/receipts/import` con `url` | Visita cualquier URL, incluida la intranet | Lista de destinos permitidos, sin redirecciones | 918 | 1.3.6 |
| 5 | Path traversal: `GET /api/statements` con `file` | Lee archivos fuera de la carpeta | Ruta normalizada dentro de la carpeta y dueño verificado | 22 | 5.3.2 |
| 6 | Exposición de datos: `GET /api/recipients` | Devuelve cédula y saldo | Solo nombre y cuenta enmascarada | 201, 359 | 15.3.1 |

Cambios necesarios:
- Usuario `admin` y columna de cédula, con datos ficticios.
- Servicio `intranet` para SSRF: contenedor Node sin puertos publicados, con un destino permitido y otro secreto.
- Estados de cuenta de ejemplo y un archivo "secreto" ficticio dentro de la imagen.
- Correcciones en clases separadas y reutilizables (política de acceso, validador de destinos).
- Por cada caso: prueba en las dos API y una fila en el script de ataques.
- El laboratorio sigue solo en `127.0.0.1`; las versiones vulnerables de SSRF y path traversal no deben publicarse nunca.

Criterio de término: cada ataque funciona en la vulnerable y falla en la corregida, el uso legítimo funciona en ambas y las pruebas pasan. Después el código vuelve a congelarse.

Las CWE restantes van en una tabla del documento, con el motivo por el que no se demuestran.

SonarQube: no se asume qué detectará en los casos nuevos; se anota lo que reporte y lo que no.

**Fase B. SonarQube y capturas** (usuario, con la guía de abajo; después de la fase A2)

**Fase C. Documento `report-final-project-a01.md`** (asistente)
1. Introducción: A01:2025, CWE (incluida la mención de SSRF) y alcance del ejemplo.
2. Cómo se abordó: el proceso tal como ocurrió.
3. SDLC y SSDLC por fase (Análisis, Diseño, Desarrollo, Pruebas, Operaciones), con lo que añade la seguridad y su evidencia.
4. Requisitos ASVS 5.0 (V8 y los relacionados) con matriz de trazabilidad.
5. Modelado de amenazas y todos los actores.
6. Ejemplo vulnerable y ataques reproducidos.
7. Cómo se detectó cada fallo: SonarQube frente a prueba manual y revisión (el IDOR no lo detecta la herramienta).
8. Correcciones (más de una técnica) y la fase del SDLC de cada una.
9. Propiedades afectadas y principios de diseño.
10. Prácticas para detectar, prevenir y corregir; límites; conclusiones.

**Fase D. Entrega** (asistente; el grupo revisa): Word y PDF (skill `caso-estudio-docx`), presentación de 10 a 12 diapositivas con el SSDLC, README con diagramas Mermaid e infografía.

**Fase E. Solo si sobra tiempo:** plataforma web con los tres modos, comparador, Nginx y Cloudflare.

## Guía de la fase B

Reglas para todas las capturas: monitor completo con la barra de tareas (tecla Windows + Impr Pant), sin correos, chats, tokens ni claves a la vista, y declarando Docker sobre WSL2. Se guardan en `evidence/` con estos nombres.

| # | Archivo | Qué hacer | Qué debe verse |
|---|---|---|---|
| 1 | `01-lab-running.png` | `docker compose ps` | Cinco servicios *healthy* |
| 2 | `02-attack-idor.png` | En `:3000`, entrar como `mallory` y consultar la cuenta 1 | Saldo de `ana` |
| 3 | `03-attack-cors.png` | Con esa sesión, en `:4000` robar datos | Datos leídos por el sitio atacante |
| 4 | `04-attack-csrf.png` | En `:4000` lanzar la transferencia y volver a `:3000` | Saldo reducido |
| 5 | `05-ide-vulnerable.png` | VS Code con SonarQube for IDE, `vulnerable/.../SecurityConfig.java` | Avisos en el código |
| 6 | `06-quality-gate.png` | SonarQube, *Quality Gates*, `UPS Estricto` | Condiciones del gate |
| 7 | `07-vulnerable-scan.png` | `./scan.sh vulnerable` | Fin del análisis y estado del gate |
| 8 | `08-vulnerable-dashboard.png` | Panel de `bank-a01-vulnerable`, *Overall Code* | Gate y totales |
| 9 | `09-vulnerable-issues.png` | Pestaña de issues y hotspots | Lista de hallazgos |
| 10 | `10-rule-csrf.png` | Abrir `java:S4502` | Línea y explicación |
| 11 | `11-rule-cors.png` | Abrir `java:S5122` | Línea y explicación |
| 12 | `12-ide-fixed.png` | VS Code, `fixed/.../SecurityConfig.java` | Sin esos avisos |
| 13 | `13-fixed-scan.png` | `./scan.sh fixed` | Fin del análisis y estado del gate |
| 14 | `14-fixed-dashboard.png` | Panel de `bank-a01-fixed` | Gate y totales |
| 15 | `15-fixed-issues.png` | Issues y hotspots | Sin S4502 ni S5122 |
| 16 | `16-attacks-compared.png` | `npm --prefix e2e run attacks` | Mismos ataques: pasan en una y fallan en la otra |
| 17 | `17-audit-log.png` | Registro de la API corregida | Líneas `DENIED` |

Las capturas 2 a 4 cubren IDOR, CORS y CSRF desde la web. Los casos de la fase A2 se evidencian con el script (captura 16) y el registro (captura 17), que muestra una línea `DENIED` por cada rechazo. La lista de hallazgos (capturas 9 y 15) se ajusta a lo que reporte el nuevo escaneo.

Preparación:
1. `docker compose -f ../workshop/06-sonar/docker-compose.yml up -d` y abrir `http://localhost:9001`.
2. *My Account → Security*: token de tipo **User Token**, guardado en Infisical como `SONAR_TOKEN`.
3. Comprobar que existe `UPS Estricto` (Taller 7) y asignarlo a los dos proyectos.
4. Escanear con `infisical run --env=dev -- ./scan.sh vulnerable` (y `fixed`).

## Reglas de trabajo

- Parar al final de cada fase y esperar el visto bueno.
- Commit solo cuando el usuario lo pida; el `push` lo hace el usuario.
- No presentar resultados que no se hayan obtenido de verdad.

## Pendiente del grupo

Fecha de presentación y quién defiende cada parte.
