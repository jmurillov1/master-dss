# Validación del proyecto frente al enunciado de la plataforma A01:2025

Fecha: 13 de diciembre de 2026. Alcance: `final-project/`. Solo análisis: no se modificó código.
Nivel ASVS asumido: 2 (el proyecto no declara ninguno).

Marcas: **[V]** verificado en el repositorio o en el laboratorio local, **[H]** hipótesis sin comprobar, **[P]** propuesta.

## 1. Veredicto

El proyecto cubre el núcleo (tres defectos reales y reproducibles), pero está lejos de la plataforma pedida. No hay versión corregida, pruebas, laboratorio real, comparador ni sección SSDLC.

| Punto del enunciado | Estado | Falta |
|---|---|---|
| 1. Diagnóstico | Cubierto en este documento | — |
| 2. Validación A01 | Parcial | Control vertical (no hay roles), movimientos, administración |
| 3. Dos versiones | Solo la vulnerable | `fixed/` completa |
| 4. Tres modos en la web | No | Solo hay maquetas en Claude Design, sin modo comparativo |
| 5. Laboratorio real | No | El laboratorio diseñado usa resultados simulados |
| 6. Comparador de código | No | Todo |
| 7. SonarQube | Parcial | Análisis de la corregida y resultados en la web |
| 8. Pruebas | No | No existe ningún test **[V]** |
| 9. SSDLC | Solo en el plan | Sección en la web |
| 10. Arquitectura | Parcial | Auditoría, versión segura aislada |
| 11. Entregables | Este documento | — |
| 12. Restricciones | Se cumplen en esta validación | — |

## 2. Conflictos y correcciones

1. **Los interruptores contradicen el enunciado.** El punto 3 pide no introducir mecanismos que activen comportamientos vulnerables en la versión segura. El `demo/` previsto (una sola API con interruptores) lo hace. **[P]** Usar dos servicios separados y que el control de la web elija *contra cuál* se ejecuta: Vulnerable, Corregido o Comparar.
2. **CWE-942 no está en A01.** La lista de CWE de OWASP 2025 lo sitúa en A02. Los apuntes del día 2 (`docs/slides/unidad_1_d_a_2.md:121`) sí citan "CORS mal configurado" como indicador de A01. **[P]** Presentarlo así y no como CWE de A01. El plan y la maqueta lo daban como A01 sin esta aclaración.
3. **Evidencia de SonarQube desactualizada.** `evidence/sonar-vulnerable.txt` apunta al paquete antiguo `ec/edu/ups/banca`. Hay que volver a escanear (SonarQube está apagado) **[V]**.

## 3. Estado actual

```mermaid
flowchart LR
  U[Navegador] --> W[web :3000<br/>Node estático]
  U --> X[attacker :4000<br/>Node estático]
  W -->|fetch con cookie| A[api :8080<br/>Spring Boot 4.2, Java 25]
  X -->|origen distinto| A
  A --> H[(H2 en memoria)]
  S[scan.sh] --> Q[SonarQube :9001]
```

| Aspecto | Situación **[V]** | Evidencia |
|---|---|---|
| Endpoints | `POST /login`, `GET/POST /logout`, `GET /api/me`, `GET /api/accounts/{id}`, `POST /api/transfers` | `AccountController.java:27,33,43` |
| Modelo | Una tabla `account(id, owner, balance)`. Sin transacciones, movimientos ni roles | `schema.sql:1-5` |
| Autenticación | Sesión por cookie `VULN_SESSION`, usuarios en memoria, contraseña común | `SecurityConfig.java:51-57` |
| Autorización | Solo "estar autenticado" | `SecurityConfig.java:26` |
| Transferencia | Origen tomado de la sesión, débito atómico con condición de saldo | `AccountController.java:42-64` |
| Despliegue | Docker Compose, puertos solo en `127.0.0.1`, sin volúmenes | `docker-compose.yml` |
| Pruebas | Ninguna | — |

Lo que ya está bien y se conserva: SQL parametrizado, `textContent` en la web, lista cerrada de archivos en `server.js:7-16`, usuario sin privilegios en los contenedores, 401 en rutas no declaradas.

## 4. Hallazgos

### De control de acceso

| Id | Severidad | Hallazgo | CWE | ASVS | Ubicación | Evidencia **[V]** | SonarQube |
|---|---|---|---|---|---|---|---|
| V1 | Alta | IDOR: se lee cualquier cuenta | 639 | v5.0.0-8.2.2 | `AccountController.java:32-40` | `mallory` obtiene la cuenta 2 con 200 | No |
| V2 | Alta | CSRF: transferencia desde otro sitio | 352 | v5.0.0-3.5.1 | `SecurityConfig.java:28` | El saldo baja de 1500 a 1400 | `java:S4502` |
| V3 | Alta | CORS refleja cualquier origen con credenciales | 942 (A02) | v5.0.0-3.4.2 | `SecurityConfig.java:38-48` | El atacante lee `/api/me` | `java:S5122` |
| V4 | Baja | Otro sitio cierra la sesión con un GET | 352 | v5.0.0-3.5.3 | `SecurityConfig.java:28` (consecuencia) | `GET /logout` y después `/api/me` da 401 | Cubierto por `S4502` |
| V5 | Media | No se registra ningún acceso ni rechazo | A09 | v5.0.0-16.3.2 | Todo el backend | 0 líneas en el log tras las pruebas | No |

| Id | Condiciones | Impacto y actores | Propiedades | Principio incumplido | Corrección **[P]** | Prueba |
|---|---|---|---|---|---|---|
| V1 | Sesión válida | El cliente ve expuesto su saldo; el banco, sanciones | Confidencialidad | Privilegios mínimos, denegar por defecto | Comprobar la propiedad en una política central; responder 404 | Cuenta ajena: 404; propia: 200 |
| V2 | Víctima con sesión visita la página | Pérdida de dinero de la víctima | Integridad, no repudio | Seguridad por defecto | Token CSRF y `SameSite` | POST sin token: 403 y saldos iguales |
| V3 | Igual que V2 | Lectura de datos desde otro sitio; anula el token CSRF | Confidencialidad | Minimizar el área de ataque | Lista de orígenes permitidos | Origen ajeno sin cabeceras CORS |
| V4 | Víctima con sesión | La víctima pierde la sesión | Disponibilidad | Seguridad por defecto | Se resuelve al activar CSRF | `GET /logout` no cierra la sesión |
| V5 | — | El operador y el auditor no detectan el abuso | Trazabilidad | Defensa en profundidad | Registrar usuario, recurso y resultado | El 403 deja una línea de log |

`SameSite` no frena V2 entre puertos de `localhost`, porque cuentan como el mismo sitio. La corrección que se verá actuar es el token.

### Escenarios de A01 que todavía no existen **[P]**

El enunciado pide control vertical y administración de usuarios. Hoy no se pueden demostrar porque no hay roles.

| Id | Escenario | CWE | Requiere |
|---|---|---|---|
| P1 | Un cliente llama a `GET /api/admin/users` | 862 | Rol `ADMIN` y el endpoint |
| P2 | Transferir desde una cuenta ajena (`from` en la petición) | 639 | Varias cuentas por usuario |
| P3 | Ver movimientos de una cuenta ajena | 639 | Tabla y endpoint de movimientos |

SSRF, *path traversal* y redirección abierta no aplican a esta aplicación. No conviene forzarlos.

### Fuera de A01 (no mezclar en la demo)

| Id | Severidad | Hallazgo | Categoría | Evidencia |
|---|---|---|---|---|
| B1 | Alta | Se crea dinero con montos de más de 2 decimales | Lógica de negocio (A06); v5.0.0-2.2.2 | **[V]** Al enviar 0.005, el origen no cambia y el destino gana 0.01. `AccountController.java:44-59` |
| B2 | Media | Sin límite de intentos de login | Autenticación (A07); v5.0.0-6.3.1 | **[V]** 10 claves erróneas seguidas, todas 401 sin bloqueo |
| B3 | Baja | Contraseña común sin hash (`{noop}`) | Autenticación (A07) | **[V]** `SecurityConfig.java:55`. Aceptable en el laboratorio |

**[P]** Corregir B1 en las dos versiones: rechazar más de 2 decimales. Es un error real, no parte de la demostración.

**[H]** El rechazo por cuenta destino inexistente debería revertir el débito (`@Transactional`); falta probarlo.

## 5. Funcionalidades: qué se reutiliza

| Funcionalidad | Estado | Acción |
|---|---|---|
| Login, cuenta, transferencia | Hecha | Reutilizar |
| Consulta por id | Hecha | Reutilizar |
| Página atacante | Hecha | Reutilizar, parametrizando la URL de la API |
| `scan.sh`, `sonar-project.properties` | Hechos | Modificar: una clave de proyecto por versión |
| Diseño (acceso, banco, laboratorio, atacante) | Maquetas | Modificar: modos en lugar de interruptores |
| Registro, varias cuentas, movimientos, roles | No | Crear |
| `fixed/`, pruebas, auditoría | No | Crear |
| Inspector, comparador, SSDLC, resultados de Sonar | No | Crear (y diseñar primero) |

## 6. Arquitectura propuesta **[P]**

```mermaid
flowchart LR
  U[Navegador] --> P[platform :5000<br/>banco, laboratorio,<br/>comparador, SSDLC]
  U --> X[attacker :4000]
  P -->|ejecuta y mide| V[api-vulnerable :8080<br/>H2 propia]
  P -->|ejecuta y mide| F[api-fixed :8081<br/>H2 propia]
  X -->|desde el navegador| V
  X -->|desde el navegador| F
  Q[resultados exportados<br/>de SonarQube] --> P
```

**Dos versiones:** carpetas `vulnerable/` y `fixed/` con un contrato común, dos contenedores y dos bases. No usar ramas ni *worktrees*: las dos deben correr a la vez y compararse.

**Una sola interfaz:** el frontend se mueve a `platform/` y recibe la API de destino como parámetro. Así no hay dos copias que mantener.

**Autorización:** en `fixed/`, una política central (por ejemplo, `AccountAccessPolicy`) que usen todos los endpoints, y denegación por defecto por ruta.

## 7. Navegación y laboratorio **[P]**

Secciones: **Banco**, **Laboratorio**, **Código**, **SonarQube**, **SSDLC**. Selector de modo: **Vulnerable · Corregido · Comparar**.

El laboratorio tiene dos tipos de ejecución, y hay que distinguirlos en pantalla:

| Tipo | Escenarios | Cómo se ejecuta | De dónde salen los datos |
|---|---|---|---|
| Petición directa | V1, P1, P2, P3 | El servidor de `platform` llama a las dos API | Petición, respuesta y tiempo medidos |
| Ataque de navegador | V2, V3, V4 | La página atacante, desde otro origen | Registro de auditoría de cada API |

CORS y CSRF son comportamientos del navegador: simularlos desde un servidor no probaría nada.

Cada ejecución muestra método, endpoint, identidad, parámetros, cabeceras con credenciales ocultas, código, JSON, tiempo, saldos antes y después, auditoría, resultado esperado y obtenido, y control aplicado. Solo se pueden lanzar los escenarios de una lista fija contra las dos API locales, sin URL libre. El reinicio de datos es un endpoint del laboratorio, limitado a `platform`.

**Comparador:** diff generado al construir la imagen a partir de los archivos que se compilan, con el hash visible en las dos API. Monaco es posible incorporándolo desde npm; un diff propio basta si falta tiempo.

## 8. SonarQube

| Dato **[V]** | Valor |
|---|---|
| Versión | Community Build 26.12.0.136340 |
| Perfil usado | *Sonar way core* |
| Detecta | `java:S4502`, `java:S5122` |
| No detecta | IDOR ni la falta de auditoría |
| No disponibles en la instancia | `S2083`, `S5144`, `S5146` (análisis de flujo) |

**[P]** Dos proyectos, `bank-a01-vulnerable` y `bank-a01-fixed`, con el mismo perfil y Quality Gate estricto. `scan.sh` exporta hallazgos y estado del gate a JSON, y la web lee ese archivo: el token nunca llega al navegador. Un gate aprobado no prueba ausencia de vulnerabilidades, y V1 es el ejemplo.

## 9. Pruebas **[P]**

Unitarias de la política, integración con MockMvc en las dos versiones, funcionales en navegador y regresión de B1.

| Operación | Anónimo | Dueño | Otro cliente | Admin |
|---|---|---|---|---|
| Ver cuenta | 401 | 200 | 404 | 200 |
| Ver movimientos | 401 | 200 | 404 | 200 |
| Transferir desde la cuenta | 401 | 200 | 404 | 403 |
| Listar usuarios | 401 | 403 | 403 | 200 |

En la versión vulnerable, las mismas pruebas documentan el defecto (esperan 200 donde la corregida niega). Toda operación rechazada debe dejar saldos y movimientos intactos.

## 10. Trazabilidad

| Escenario | CWE | Código | Corrección | Prueba | Requisitos | Diseño | Desarrollo | Verificación | Despliegue | Operación |
|---|---|---|---|---|---|---|---|---|---|---|
| V1 | 639 | `AccountController:33` | Política de propiedad | 404 ajena | Matriz de permisos | Denegar por defecto | Comprobar en servidor | Test de integración | Gate con tests | Alerta por 404 repetidos |
| V2 | 352 | `SecurityConfig:28` | Token CSRF | 403 sin token | Requisito anti-CSRF | Modelado de amenazas | No desactivar CSRF | `S4502` y test | Bloqueo por gate | Registro de rechazos |
| V3 | 942 | `SecurityConfig:41` | Lista de orígenes | Sin cabeceras | Orígenes autorizados | Mínima exposición | Configuración por entorno | `S5122` y test | Revisar valores del entorno | Registro de orígenes |

## 11. Plan por fases **[P]**

| Fase | Prioridad | Contenido | Se acepta cuando |
|---|---|---|---|
| 1 | Imprescindible | `fixed/`, corrección de B1, auditoría, pruebas | Los tres ataques fallan y lo legítimo funciona |
| 2 | Imprescindible | Dos escaneos independientes | Hallazgos antes y ninguno de A01 después |
| 3 | Imprescindible | Diseño de modos, inspector y comparador | Aprobado por el usuario |
| 4 | Alta | `platform/` con laboratorio y tres modos | Cada resultado sale de una petición real |
| 5 | Media | Roles, movimientos y escenarios P1 a P3 | La matriz de la sección 9 pasa |
| 6 | Media | Comparador, SSDLC y SonarQube en la web | El diff coincide con lo que se ejecuta |
| 7 | Imprescindible | Informe, presentación y capturas | Cumple la rúbrica |

Si falta tiempo, las fases 1, 2 y 7 bastan para lo que pide el enunciado de la asignatura. La plataforma completa va más allá de ese enunciado.

## 12. Archivos

| Acción | Archivos |
|---|---|
| Conservar | `vulnerable/api`, `vulnerable/frontend/attacker` |
| Modificar | `scan.sh`, `sonar-project.properties`, `docker-compose.yml`, `plan-final-project.md`, maquetas |
| Crear | `fixed/`, `platform/`, tests en las dos API, `docker-compose.yml` común en `final-project/` |
