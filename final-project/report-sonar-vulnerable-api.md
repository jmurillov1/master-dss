# Informe SonarQube: vulnerabilidades de la API del proyecto final

Este informe muestra las vulnerabilidades que SonarQube encontró en la API vulnerable (`final-project/vulnerable/api`, Spring Boot 4.2 y Java 25). Para cada una explica por qué es vulnerable, qué recomienda Sonar para remediarla y cómo se corrigió en la versión segura (`final-project/fixed/api`). Al final se comparan los dos análisis.

SonarQube Community Build 26.12 corre en Docker sobre WSL2, no en la VM de VirtualBox. Las capturas son del monitor completo, tomadas con Chrome de Windows. La franja "Chrome is being controlled by automated test software" aparece porque la navegación se automatizó con puppeteer-core; las páginas y los datos son los reales del servidor.

## 1. Vulnerabilidades encontradas

SonarQube reportó **4 vulnerabilidades**, todas en la configuración de seguridad de Spring.

| # | Regla de Sonar | Severidad | Dónde | CWE | OWASP Top 10:2025 |
|---|---|---|---|---|---|
| 1 | `java:S4502` Protección CSRF deshabilitada | High | `SecurityConfig.java:29` | CWE-352 | A01:2025 Broken Access Control |
| 2 | `java:S5122` CORS abierto a cualquier origen | Medium | `SecurityConfig.java:51` | CWE-942, CWE-346 | A02:2025 Security Misconfiguration |
| 3 | `java:S5804` Enumeración de usuarios | Medium | `UsersConfig.java:34` | CWE-203, CWE-200 | A07:2025 Authentication Failures |
| 4 | `java:S2092` Cookie sin el atributo `Secure` | Low | `SecurityConfig.java:36` | CWE-614, CWE-311 | A02:2025 Security Misconfiguration |

Las categorías OWASP siguen la versión 2025 de los apuntes de clase. Sonar cita todavía la de 2021: A01 para S4502 y S5804, A05 y A07 para S5122, y A04 y A05 para S2092.

![Figura 1. Panel del proyecto vulnerable: 4 vulnerabilidades (nota D).](evidence/sonar/02-sonar-overall-code.png)

*Figura 1. Panel del proyecto vulnerable: 4 vulnerabilidades (nota D).*

![Figura 2. Lista de vulnerabilidades: 1 High, 2 Medium y 1 Low.](evidence/sonar/03-sonar-issues-list.png)

*Figura 2. Lista de vulnerabilidades: 1 High, 2 Medium y 1 Low.*

## 2. Detalle de cada vulnerabilidad

### 2.1 CSRF deshabilitado (`java:S4502`, High)

- Código vulnerable: [`vulnerable/.../SecurityConfig.java`, línea 29](vulnerable/api/src/main/java/ec/edu/ups/bank/SecurityConfig.java#L29)
- Código corregido: [`fixed/.../SecurityConfig.java`, línea 29](fixed/api/src/main/java/ec/edu/ups/bank/SecurityConfig.java#L29) (se eliminó `csrf.disable()`; el comentario marca dónde estaba)

**Qué encontró Sonar.** En `SecurityConfig.java`, línea 29, la protección CSRF de Spring Security está desactivada:

```java
.csrf(csrf -> csrf.disable())
```

![Figura 3. Sonar señala la línea 29 de SecurityConfig.java.](evidence/sonar/04-s4502-csrf-location.png)

*Figura 3. Sonar señala la línea 29 de SecurityConfig.java.*

**Por qué es vulnerable.** Sin el token CSRF, la API acepta cualquier petición que lleve la cookie de sesión, venga de donde venga. Un sitio malicioso que la víctima visite mientras tiene la sesión abierta puede enviar `POST /api/transfers` y el navegador adjunta la cookie automáticamente: la transferencia se ejecuta con la identidad de la víctima. Es el ataque CSRF que reproduce el laboratorio.

**Qué recomienda Sonar.** No desactivar la protección que Spring Security trae por defecto, ni excluir rutas de ella.

![Figura 4. Recomendación de Sonar: Spring trae la protección CSRF activa; no se debe desactivar.](evidence/sonar/05-s4502-csrf-how-to-fix.png)

*Figura 4. Recomendación de Sonar: Spring trae la protección CSRF activa; no se debe desactivar.*

**Cómo lo corregimos.** Seguimos la recomendación: en la versión corregida se eliminó `csrf.disable()`. El cliente obtiene el token en `/api/csrf` y lo envía en cada petición que cambia datos. Una petición sin token recibe `403` y no mueve dinero (prueba [`transferWithoutTokenIsRejectedAndKeepsBalance`](fixed/api/src/test/java/ec/edu/ups/bank/AccessControlTest.java#L116)).

```java
// FIX V2 and V4: CSRF protection stays on (Spring Security default)
```

### 2.2 CORS abierto a cualquier origen (`java:S5122`, Medium)

- Código vulnerable: [`vulnerable/.../SecurityConfig.java`, línea 51](vulnerable/api/src/main/java/ec/edu/ups/bank/SecurityConfig.java#L51) (credenciales en la [línea 54](vulnerable/api/src/main/java/ec/edu/ups/bank/SecurityConfig.java#L54))
- Código corregido: [`fixed/.../SecurityConfig.java`, línea 30](fixed/api/src/main/java/ec/edu/ups/bank/SecurityConfig.java#L30) (se eliminó la configuración CORS; el comentario marca dónde estaba)

**Qué encontró Sonar.** En `SecurityConfig.java`, línea 51, la política CORS acepta cualquier origen. Además, en la línea 54 permite credenciales:

```java
config.setAllowedOriginPatterns(List.of("*"));
config.setAllowCredentials(true);
```

![Figura 5. Sonar señala la línea 51 de SecurityConfig.java.](evidence/sonar/06-s5122-cors-location.png)

*Figura 5. Sonar señala la línea 51 de SecurityConfig.java.*

**Por qué es vulnerable.** La política del mismo origen impide que un sitio lea las respuestas de otro. Esta configuración la anula: cualquier sitio puede hacer peticiones a la API con las cookies de la víctima y **leer** la respuesta. Con ello el atacante obtiene el saldo, el número de cuenta y los datos personales. Es la combinación más grave posible (cualquier origen y con credenciales).

**Qué recomienda Sonar.** Limitar los orígenes permitidos a una lista de dominios de confianza y validar contra esa lista cualquier origen que venga del usuario.

![Figura 6. Recomendación de Sonar para Spring: restringir los orígenes a dominios de confianza.](evidence/sonar/07-s5122-cors-how-to-fix.png)

*Figura 6. Recomendación de Sonar para Spring: restringir los orígenes a dominios de confianza.*

**Cómo lo corregimos.** Aplicamos la forma más estricta de la recomendación. El frontend del banco llama a la API a través de su propio servidor (`/lab-api`), así que el navegador lo ve como el mismo origen: no hay ningún origen externo que autorizar y se eliminó toda la configuración CORS. Sin reglas CORS, el navegador bloquea las lecturas desde otros sitios. La prueba [`otherOriginGetsNoCorsPermission`](fixed/api/src/test/java/ec/edu/ups/bank/AccessControlTest.java#L128) comprueba que una petición con `Origin` del atacante no recibe la cabecera `Access-Control-Allow-Origin`.

```java
// FIX V3: no CORS rules, so browsers block reads from other origins
```

### 2.3 Enumeración de usuarios (`java:S5804`, Medium)

- Código vulnerable: [`vulnerable/.../UsersConfig.java`, línea 34](vulnerable/api/src/main/java/ec/edu/ups/bank/UsersConfig.java#L34)
- Código corregido: [`fixed/.../DemoUserDetailsService.java`, línea 37](fixed/api/src/main/java/ec/edu/ups/bank/DemoUserDetailsService.java#L37) (`loadUserByUsername`; la excepción, en la [línea 40](fixed/api/src/main/java/ec/edu/ups/bank/DemoUserDetailsService.java#L40))

**Qué encontró Sonar.** En `UsersConfig.java`, línea 34, el servicio de usuarios lanza una excepción propia cuando el usuario no existe:

```java
return username -> {
    String hash = hashes.get(username);
    if (hash == null) {
        throw new UsernameNotFoundException("Unknown user");
    }
    ...
};
```

![Figura 7. Sonar señala la línea 34 de UsersConfig.java.](evidence/sonar/08-s5804-user-enumeration-location.png)

*Figura 7. Sonar señala la línea 34 de UsersConfig.java.*

**Por qué es vulnerable.** Si el login responde distinto cuando el usuario no existe que cuando la contraseña es incorrecta, un atacante puede probar nombres y obtener la lista de usuarios válidos. Esa lista le sirve después para ataques de contraseña (*credential stuffing*, fuerza bruta dirigida) y phishing.

**Qué recomienda Sonar.** Que el usuario inexistente se reporte solo dentro de `loadUserByUsername` y que el login devuelva siempre el mismo error genérico. No lanzar `UsernameNotFoundException` fuera de ese método ni desactivar `HideUserNotFoundExceptions`.

![Figura 8. Recomendación de Sonar para Spring: los patrones que revelan si un usuario existe.](evidence/sonar/09-s5804-user-enumeration-how-to-fix.png)

*Figura 8. Recomendación de Sonar para Spring: los patrones que revelan si un usuario existe.*

**Cómo lo corregimos.** Primero comprobamos el comportamiento. La prueba [`unknownUserAndWrongPasswordGetTheSameAnswer`](fixed/api/src/test/java/ec/edu/ups/bank/AccessControlTest.java#L148) intenta entrar con un usuario que existe (`ana`) y con uno que no (`nobody`), ambos con contraseña incorrecta, y los dos reciben el mismo `401` con el cuerpo vacío. La respuesta ya era igual en ambos casos. Sonar marcaba el código porque la excepción se lanzaba dentro de una lambda y no reconocía que esa lambda implementa `loadUserByUsername`.

Para seguir el patrón que recomienda Sonar, en la versión corregida los usuarios pasaron a la clase `DemoUserDetailsService`, que implementa `loadUserByUsername` de forma explícita:

```java
@Service
public class DemoUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) {
        String hash = hashes.get(username);
        if (hash == null) {
            throw new UsernameNotFoundException("Bad credentials");
        }
        ...
    }
}
```

Se mantuvo `UsernameNotFoundException` a propósito, sin cambiarla por `BadCredentialsException`. Spring convierte esa excepción en el mismo error que una contraseña incorrecta y, además, compara una contraseña ficticia para que ambos casos tarden lo mismo. Cambiarla habría permitido distinguir usuarios por el tiempo de respuesta.

### 2.4 Cookie sin el atributo `Secure` (`java:S2092`, Low)

- Código vulnerable: [`vulnerable/.../SecurityConfig.java`, línea 36](vulnerable/api/src/main/java/ec/edu/ups/bank/SecurityConfig.java#L36) (la cookie se usa para autorizar en [`AdminController.java`, línea 33](vulnerable/api/src/main/java/ec/edu/ups/bank/AdminController.java#L33))
- Código corregido: [`fixed/.../SecurityConfig.java`, línea 27](fixed/api/src/main/java/ec/edu/ups/bank/SecurityConfig.java#L27) (`hasRole("ADMIN")`; `audit` ya no lee la cookie: [`AdminController.java`, línea 31](fixed/api/src/main/java/ec/edu/ups/bank/AdminController.java#L31))

**Qué encontró Sonar.** En `SecurityConfig.java`, línea 36, al iniciar sesión se crea una cookie `role` sin el atributo `Secure`:

```java
Cookie role = new Cookie("role", admin ? "admin" : "customer");
role.setHttpOnly(true);
```

![Figura 9. Sonar señala la línea 36 de SecurityConfig.java.](evidence/sonar/10-s2092-cookie-secure-location.png)

*Figura 9. Sonar señala la línea 36 de SecurityConfig.java.*

**Por qué es vulnerable.** Sin `Secure`, el navegador también envía la cookie por HTTP sin cifrar, y cualquiera que intercepte el tráfico (por ejemplo, en una Wi-Fi pública) puede leerla. En esta aplicación el problema es mayor que lo que describe la regla: `AdminController.audit` usa esa cookie para decidir si el usuario es administrador. Como el cliente puede editarla, basta cambiarla a `role=admin` para obtener privilegios de administrador (CWE-863).

**Qué recomienda Sonar.** Llamar a `setSecure(true)` sobre la cookie, para que solo viaje por HTTPS.

![Figura 10. Recomendación de Sonar: llamar a setSecure(true).](evidence/sonar/11-s2092-cookie-secure-how-to-fix.png)

*Figura 10. Recomendación de Sonar: llamar a setSecure(true).*

**Cómo lo corregimos.** Fuimos más allá de la recomendación, porque `setSecure(true)` protege la cookie en tránsito pero no impide que el cliente la modifique. Se eliminó la cookie `role`: el rol queda en la sesión del servidor y la autorización usa `hasRole("ADMIN")`. Las pruebas [`roleCookieIsIgnored`](fixed/api/src/test/java/ec/edu/ups/bank/AccessControlTest.java#L197) y [`adminKeepsItsFunctions`](fixed/api/src/test/java/ec/edu/ups/bank/AccessControlTest.java#L203) comprueban que la cookie falsa ya no da acceso y que el administrador real conserva sus funciones.

```java
.requestMatchers(HttpMethod.GET, "/api/admin/users", "/api/admin/audit").hasRole("ADMIN")
```

## 3. Resultado después de la corrección

La versión corregida se analizó en un segundo proyecto, `bank-a01-fixed`, con el mismo alcance que el vulnerable.

| | Versión vulnerable | Versión corregida |
|---|---|---|
| Vulnerabilidades | 4 (nota D) | **0 (nota A)** |
| Cobertura de pruebas | 84,3 % | 89,2 % |
| Pruebas | — | 22, todas pasan |

| Vulnerabilidad | Recomendación de Sonar | Corrección aplicada |
|---|---|---|
| S4502 CSRF | No desactivar la protección CSRF | Se reactivó; el cliente envía el token |
| S5122 CORS | Restringir los orígenes a dominios de confianza | Se eliminó CORS: ningún origen externo puede leer |
| S5804 Enumeración | Reportar el usuario inexistente solo en `loadUserByUsername` | Clase `DemoUserDetailsService` con ese método explícito |
| S2092 Cookie | `setSecure(true)` | Se eliminó la cookie; el rol se toma de la sesión |

![Figura 11. Los dos proyectos en SonarQube: la versión vulnerable con 4 vulnerabilidades (D) y la corregida con 0 (A).](evidence/sonar/13-sonar-projects-both.png)

*Figura 11. Los dos proyectos en SonarQube: la versión vulnerable con 4 vulnerabilidades (D) y la corregida con 0 (A).*

![Figura 12. Panel de la versión corregida: 0 vulnerabilidades.](evidence/sonar/14-fixed-overall-code.png)

*Figura 12. Panel de la versión corregida: 0 vulnerabilidades.*

![Figura 13. Lista de problemas de la versión corregida: "No Issues".](evidence/sonar/15-fixed-issues-list.png)

*Figura 13. Lista de problemas de la versión corregida: "No Issues".*

![Figura 14. Actividad de la versión corregida: la vulnerabilidad S5804 desaparece en el análisis posterior a la refactorización.](evidence/sonar/16-fixed-activity.png)

*Figura 14. Actividad de la versión corregida: la vulnerabilidad S5804 desaparece en el análisis posterior a la refactorización.*

## 4. Vulnerabilidades que SonarQube no detectó

La API vulnerable tiene más fallas de control de acceso que Sonar no reporta. También están corregidas en la versión segura, pero se detectan con pruebas y revisión de código, no con el análisis estático:

| Vulnerabilidad | Dónde | CWE | Por qué Sonar no la detecta |
|---|---|---|---|
| IDOR: ver o usar la cuenta de otro | `AccountController` | CWE-639 | Es lógica de negocio: Sonar no sabe a quién pertenece cada cuenta |
| Administración abierta a cualquiera | `SecurityConfig`, `/api/admin/users` | CWE-425, CWE-862 | `permitAll()` es válido; Sonar no sabe que la ruta es sensible |
| Rol tomado de una cookie | `AdminController.audit` | CWE-863 | Solo marca el atributo `Secure` de la cookie (2.4) |
| SSRF | `ReceiptController` | CWE-918 | Necesita *taint analysis*, que no incluye la edición Community |
| Path traversal | `StatementController` | CWE-22 | Necesita *taint analysis*, que no incluye la edición Community |
| Exposición de datos de terceros | `RecipientController` | CWE-201, CWE-359 | Es una decisión de diseño sobre qué datos se devuelven |

## 5. Conclusiones

- SonarQube encontró 4 vulnerabilidades en la configuración de seguridad. Las dos más graves, CSRF deshabilitado y CORS abierto con credenciales, corresponden a ataques que el laboratorio reproduce y entran en A01:2025 Broken Access Control.
- Las recomendaciones de Sonar señalan la dirección correcta, pero hay que aplicarlas con criterio. En CORS se aplicó la forma más estricta. En la cookie, la recomendación (`setSecure(true)`) no bastaba, porque el problema real era usar la cookie para autorizar. En la enumeración de usuarios se comprobó con una prueba que el comportamiento ya era seguro y se ajustó el código al patrón que Sonar reconoce.
- Después de las correcciones, la versión segura queda en 0 vulnerabilidades y todas las pruebas pasan.
- Sonar no detecta las fallas de lógica de negocio (IDOR, roles) ni, en la edición Community, las de *taint analysis* (SSRF, path traversal). El análisis estático complementa las pruebas y la revisión de código, pero no las reemplaza.
