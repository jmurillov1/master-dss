# Informe SonarQube: API vulnerable del proyecto final

Análisis estático de `final-project/vulnerable/api` (Spring Boot 4.2, Java 25) con SonarQube, para identificar las vulnerabilidades que la herramienta detecta, su categoría y la remediación que propone.

## 1. Entorno

| Elemento | Valor |
|---|---|
| Servidor | SonarQube Community Build 26.12.0 en Docker sobre WSL2 (`http://localhost:9001`), no en la VM de VirtualBox |
| Scanner | `sonarsource/sonar-scanner-cli` en Docker, lanzado por `final-project/scan.sh` |
| Proyecto | `bank-a01-vulnerable` |
| Alcance | `api/src/main` (código), `api/src/test` (pruebas), binarios en `api/target/classes`, cobertura JaCoCo |
| Quality gate | `Sonar way` (por defecto). `UPS Estricto` del Taller 7 no existe en este servidor |
| Fecha | 2026-12-17 |

Las capturas de este informe se tomaron del monitor completo, con Chrome de Windows sobre el SonarQube que corre en Docker/WSL2. La franja "Chrome is being controlled by automated test software" aparece porque la navegación se automatizó con puppeteer-core (CDP); las páginas y los datos son los reales del servidor.

## 2. Creación y conexión del proyecto

1. Se creó el proyecto en el servidor por la API web, con el token de usuario en la variable `SONAR_TOKEN` (no se imprime):

   ```bash
   curl -K <(printf 'user = "%s:"\n' "$SONAR_TOKEN") -X POST http://localhost:9001/api/projects/create \
     --data-urlencode project=bank-a01-vulnerable --data-urlencode name=bank-a01-vulnerable --data-urlencode mainBranch=main
   ```

2. La conexión del código con el proyecto la da `final-project/vulnerable/sonar-project.properties` (`sonar.projectKey=bank-a01-vulnerable`, fuentes, pruebas, binarios y reporte JaCoCo).
3. Se ejecutó `./scan.sh vulnerable`, que compila y prueba con Maven en un contenedor, lanza el scanner contra el servidor, espera el quality gate y guarda los hallazgos en `evidence/sonar-vulnerable.txt`.

Salida del análisis: `EXECUTION SUCCESS` y `QUALITY GATE STATUS: PASSED`.

![Figura 1. El proyecto bank-a01-vulnerable creado y analizado en SonarQube (4 problemas de seguridad, nota D).](evidence/sonar/01-sonar-projects.png)

*Figura 1. El proyecto bank-a01-vulnerable creado y analizado en SonarQube (4 problemas de seguridad, nota D).*

## 3. Resumen de resultados

| Métrica | Valor |
|---|---|
| Líneas de código (ncloc) | 352 |
| Problemas de seguridad | **4** |
| Problemas de fiabilidad | 0 |
| Problemas de mantenibilidad | 0 |
| Security hotspots | 0 |
| Cobertura de pruebas | 84,3 % |
| Quality gate | PASSED (ver sección 6) |

![Figura 2. Panel del proyecto, pestaña Overall Code: 4 vulnerabilidades, 84,3 % de cobertura y el aviso de análisis de seguridad limitado de la edición Community.](evidence/sonar/02-sonar-overall-code.png)

*Figura 2. Panel del proyecto, pestaña Overall Code: 4 vulnerabilidades, 84,3 % de cobertura y el aviso de análisis de seguridad limitado de la edición Community.*

Los 4 hallazgos son de tipo **Vulnerability**, con la etiqueta `former-hotspot`: en esta versión de SonarQube estas reglas, que antes generaban *security hotspots* para revisión manual, se reportan directamente como problemas de seguridad. Por eso el contador de hotspots está en 0.

| # | Regla | Severidad (impacto en Security) | Archivo:línea | CWE | OWASP según Sonar (2021) | OWASP Top 10:2025 | Esfuerzo |
|---|---|---|---|---|---|---|---|
| 1 | `java:S4502` CSRF deshabilitado | Critical (High) | `SecurityConfig.java:29` | CWE-352 | A01 Broken Access Control | **A01:2025 Broken Access Control** | 5 min |
| 2 | `java:S5122` CORS permisivo | Major (Medium) | `SecurityConfig.java:51` | CWE-942, CWE-346 | A05 Security Misconfiguration, A07 | **A02:2025 Security Misconfiguration** | 4 h |
| 3 | `java:S5804` Enumeración de usuarios | Major (Medium) | `UsersConfig.java:34` | CWE-200, CWE-203 | A01 Broken Access Control | **A07:2025 Authentication Failures** | 10 min |
| 4 | `java:S2092` Cookie sin `Secure` | Minor (Low) | `SecurityConfig.java:36` | CWE-614, CWE-311, CWE-315 | A04 Insecure Design, A05 | **A02:2025 Security Misconfiguration** (CWE-311: A04:2025) | 5 min |

Sonar cita las categorías de OWASP 2021 y 2017. La columna 2025 sigue la terminología de los apuntes de clase (`docs/slides/`).

![Figura 3. Lista de problemas del proyecto: 4 de seguridad (1 High, 2 Medium, 1 Low) y 4 h 20 min de esfuerzo estimado.](evidence/sonar/03-sonar-issues-list.png)

*Figura 3. Lista de problemas del proyecto: 4 de seguridad (1 High, 2 Medium, 1 Low) y 4 h 20 min de esfuerzo estimado.*

## 4. Detalle por vulnerabilidad

### 4.1 `java:S4502`: CSRF protections should not be disabled

- **Código señalado** (`SecurityConfig.java:29`):

  ```java
  .csrf(csrf -> csrf.disable())
  ```

- **Categoría:** Security, impacto High; atributo Clean Code *Consistency – Not conventional*. CWE-352 Cross-Site Request Forgery. OWASP A01:2025 Broken Access Control.
- **Qué explica Sonar:** al desactivar la protección CSRF, un sitio malicioso puede hacer que el navegador de un usuario autenticado envíe peticiones que cambian estado (transferir fondos, cambiar contraseñas) con la sesión de la víctima.
- **En este proyecto:** es el ataque CSRF del laboratorio: un sitio externo dispara `POST /api/transfers` con la cookie de sesión de la víctima.
- **Remediación sugerida por Sonar:** no desactivar la protección CSRF que Spring Security trae por defecto, ni excluir rutas con `ignoringRequestMatchers`. En la versión corregida se mantiene la protección con el token CSRF que expone `/api/csrf`.

![Figura 4. java:S4502 señalado en SecurityConfig.java, línea 29 (Security High, Consistency).](evidence/sonar/04-s4502-csrf-location.png)

*Figura 4. java:S4502 señalado en SecurityConfig.java, línea 29 (Security High, Consistency).*

![Figura 5. Pestaña "How can I fix it?" de java:S4502: ejemplo no conforme y solución conforme.](evidence/sonar/05-s4502-csrf-how-to-fix.png)

*Figura 5. Pestaña "How can I fix it?" de java:S4502: ejemplo no conforme y solución conforme.*

### 4.2 `java:S5122`: CORS policy should be restricted to trusted origins

- **Código señalado** (`SecurityConfig.java:51`), junto con `setAllowCredentials(true)`:

  ```java
  config.setAllowedOriginPatterns(List.of("*"));
  config.setAllowCredentials(true);
  ```

- **Categoría:** Security, impacto Medium; atributo Clean Code *Intentionality – Not complete*. CWE-942 Permissive Cross-domain Policy with Untrusted Domains y CWE-346 Origin Validation Error. OWASP A02:2025 Security Misconfiguration.
- **Qué explica Sonar:** un comodín (o reflejar el `Origin` sin validarlo) anula la política del mismo origen. Si además se permiten credenciales, el navegador envía las cookies y el sitio atacante puede **leer** las respuestas autenticadas de la víctima, lo que lleva a exposición de datos o a la toma de la cuenta.
- **En este proyecto:** es la combinación más grave posible (cualquier origen con credenciales). Permite que el sitio del atacante lea los datos de la cuenta de la víctima, así que su consecuencia es una falla de control de acceso (A01).
- **Remediación sugerida por Sonar:** limitar los orígenes a una lista de dominios de confianza (`config.addAllowedOrigin("https://frontend-confiable")` o `@CrossOrigin("https://...")`) y validar contra una lista blanca cualquier origen que provenga del usuario. Es el hallazgo con mayor esfuerzo estimado (4 h), porque exige definir qué orígenes son legítimos.

![Figura 6. java:S5122 señalado en SecurityConfig.java, línea 51, con el comodín y setAllowCredentials(true) en la línea 54.](evidence/sonar/06-s5122-cors-location.png)

*Figura 6. java:S5122 señalado en SecurityConfig.java, línea 51, con el comodín y setAllowCredentials(true) en la línea 54.*

![Figura 7. Remediación de java:S5122 para Spring: restringir los orígenes permitidos a dominios de confianza.](evidence/sonar/07-s5122-cors-how-to-fix.png)

*Figura 7. Remediación de java:S5122 para Spring: restringir los orígenes permitidos a dominios de confianza.*

### 4.3 `java:S5804`: Authentication mechanisms should not permit user enumeration

- **Código señalado** (`UsersConfig.java:34`, dentro del `UserDetailsService`):

  ```java
  if (hash == null) {
      throw new UsernameNotFoundException("Unknown user");
  }
  ```

- **Categoría:** Security, impacto Medium; atributo Clean Code *Intentionality – Not complete*. CWE-203 Observable Discrepancy y CWE-200 Exposure of Sensitive Information. Sonar lo ubica en A01:2021; por su naturaleza corresponde a A07:2025 Authentication Failures.
- **Qué explica Sonar:** si las respuestas o excepciones difieren según exista o no el usuario, un atacante puede obtener la lista de usuarios válidos y usarla después en *credential stuffing*, adivinación de contraseñas o phishing.
- **Remediación sugerida por Sonar:** devolver siempre un error genérico (`BadCredentialsException("Bad credentials")`), no lanzar `UsernameNotFoundException` fuera de `loadUserByUsername` y no llamar a `setHideUserNotFoundExceptions(false)`.

![Figura 8. java:S5804 señalado en UsersConfig.java, línea 34, dentro del UserDetailsService.](evidence/sonar/08-s5804-user-enumeration-location.png)

*Figura 8. java:S5804 señalado en UsersConfig.java, línea 34, dentro del UserDetailsService.*

![Figura 9. Remediación de java:S5804 para Spring: los tres patrones no conformes que describe la regla.](evidence/sonar/09-s5804-user-enumeration-how-to-fix.png)

*Figura 9. Remediación de java:S5804 para Spring: los tres patrones no conformes que describe la regla.*
- **Valoración:** aquí la excepción se lanza **dentro** de `loadUserByUsername` (la lambda implementa ese método), que es el uso que Spring espera. Por defecto, `DaoAuthenticationProvider` la convierte en `BadCredentialsException`, y `LoginAttempts.onAuthenticationFailure` responde el mismo 401 en ambos casos. Por eso es probablemente un **falso positivo**. Para cerrarlo hay que comprobar en ejecución que un usuario inexistente y una contraseña incorrecta reciben la misma respuesta, y luego marcarlo en SonarQube como *Accept* o *False positive* con esa justificación. Esta comprobación no se hizo en este análisis porque el laboratorio no estaba levantado.

### 4.4 `java:S2092`: Cookies should have the "secure" flag

- **Código señalado** (`SecurityConfig.java:36`):

  ```java
  Cookie role = new Cookie("role", admin ? "admin" : "customer");
  role.setHttpOnly(true);
  ```

- **Categoría:** Security, impacto Low; atributo Clean Code *Intentionality – Not complete*; etiqueta `privacy`. CWE-614 Sensitive Cookie Without 'Secure' Attribute, CWE-311 y CWE-315. OWASP A02:2025 Security Misconfiguration (CWE-311 corresponde a A04:2025 Cryptographic Failures).
- **Qué explica Sonar:** sin `Secure`, el navegador también envía la cookie por HTTP sin cifrar, y alguien que intercepte el tráfico (por ejemplo, en una Wi-Fi pública) puede leerla.
- **Remediación sugerida por Sonar:** llamar a `role.setSecure(true)`.

![Figura 10. java:S2092 señalado en SecurityConfig.java, línea 36: la cookie role se crea sin el atributo Secure.](evidence/sonar/10-s2092-cookie-secure-location.png)

*Figura 10. java:S2092 señalado en SecurityConfig.java, línea 36: la cookie role se crea sin el atributo Secure.*

![Figura 11. Remediación de java:S2092: llamar a setSecure(true) sobre la cookie.](evidence/sonar/11-s2092-cookie-secure-how-to-fix.png)

*Figura 11. Remediación de java:S2092: llamar a setSecure(true) sobre la cookie.*
- **Limitación importante:** Sonar marca solo el *transporte* de la cookie, no el problema real. La falla del laboratorio es que el rol viaja en una cookie que el cliente puede editar y que `AdminController.audit` usa para autorizar (CWE-863). Aunque se añada `setSecure(true)`, el escalamiento de privilegios sigue funcionando. La corrección correcta es eliminar la cookie y autorizar con los roles de la sesión del servidor (`hasRole("ADMIN")`).

## 5. Lo que SonarQube no detectó

El código tiene fallas de control de acceso que no aparecen en el análisis:

| Falla | Ubicación | CWE | Por qué no lo detecta |
|---|---|---|---|
| IDOR en consulta y transferencia | `AccountController` (`/accounts/{id}`, parámetro `from`) | CWE-639 | Es lógica de negocio: la herramienta no sabe a quién pertenece cada cuenta |
| Página de administración abierta | `SecurityConfig.java:26`, `/api/admin/users` | CWE-425, CWE-862 | `permitAll()` es una configuración válida; Sonar no sabe que la ruta es sensible |
| Rol tomado de una cookie | `AdminController.audit` | CWE-863 | Solo se marca el atributo `Secure` de la cookie (4.4) |
| SSRF | `ReceiptController` | CWE-918 | Requiere *taint analysis* (`javasecurity:S5144`), que no existe en la edición Community |
| Path traversal | `StatementController` | CWE-22 | Requiere *taint analysis* (`javasecurity:S2083`), que no existe en la edición Community |
| Exposición de datos de terceros | `RecipientController` | CWE-201, CWE-359 | Es una decisión de diseño sobre qué datos se devuelven |

Se comprobó en el servidor que las reglas `javasecurity:S5144`, `S2083`, `S5131` y `S6096` devuelven 404: este analizador no las tiene. Una edición Developer o superior podría detectar el SSRF y el path traversal. El IDOR y la autorización por roles se detectan con pruebas (`AccessControlTest`, script de ataques) y revisión de código, no con SAST.

## 6. Sobre el quality gate

El gate pasó a pesar de las 4 vulnerabilidades. `Sonar way` solo evalúa el **código nuevo** (`new_violations > 0`, `new_coverage < 80`, duplicación y revisión de hotspots en código nuevo), y en el primer análisis de un proyecto todo el código forma parte de la línea base. Para que el gate bloquee este código hace falta uno de estos ajustes:

- un gate con condiciones sobre el código total, como `UPS Estricto` del Taller 7, que no existe en este servidor y habría que volver a crear, o
- definir el período de código nuevo de otra forma.

![Figura 12. Quality gate Sonar way: todas sus condiciones se aplican solo al código nuevo.](evidence/sonar/12-sonar-quality-gate.png)

*Figura 12. Quality gate Sonar way: todas sus condiciones se aplican solo al código nuevo.*

## 7. Conclusiones

- SonarQube detectó 4 problemas de seguridad, todos en la configuración de Spring Security. Los dos más relevantes para el tema del proyecto (A01:2025) son el CSRF deshabilitado (S4502) y el CORS con comodín y credenciales (S5122). Ambos se corresponden con ataques que el laboratorio reproduce.
- Las remediaciones que propone Sonar son correctas para S4502, S5122 y S2092. S5804 parece un falso positivo que hay que verificar en ejecución, y S2092 apunta a un síntoma, no a la causa (autorización basada en una cookie del cliente).
- La mayoría de las fallas de control de acceso (IDOR, forced browsing, rol manipulable, SSRF, path traversal) no las detecta la edición Community. El análisis estático complementa las pruebas de acceso y la revisión de código, pero no las reemplaza.

Resultados en bruto: `evidence/sonar-vulnerable.txt`. Capturas: `evidence/sonar/`. Panel: `http://localhost:9001/dashboard?id=bank-a01-vulnerable`.
