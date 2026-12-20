# Proyecto final: A01:2025 Broken Access Control

Este informe presenta el ejemplo del grupo para A01:2025: un banco con fallas de control de acceso, los ataques que permiten, lo que encuentra SonarQube, la versión corregida (`final-project/fixed/api`) y cómo prevenir estas fallas en el SSDLC.

SonarQube Community Build 26.12 corre en Docker sobre WSL2, no en la VM de VirtualBox. Las capturas son del monitor completo, tomadas con Chrome de Windows, y la navegación se automatizó con puppeteer-core. En las de SonarQube aparece por eso la franja "Chrome is being controlled by automated test software"; las páginas y los datos son los reales.

## 1. El ejemplo

Es un banco ficticio, con datos inventados, que tiene la misma API en dos versiones: una vulnerable a propósito y otra corregida. Ana es la víctima, Mallory el atacante y Bruno el dueño de la cuenta que se intenta ver.

| Servicio | Puerto | Para qué sirve |
|---|---|---|
| API vulnerable (Spring Boot, Java 25) | 8080 | La versión con las fallas |
| API corregida | 8081 | La misma API con los controles |
| Banco y laboratorio web (Node) | 3000 | Interfaz del banco y `lab.html` para probar los ataques |
| Página atacante | 4000 | Otro origen, para el ataque CSRF |
| Intranet | sin puerto publicado | Servicio interno que el SSRF intenta leer |

Los cinco servicios corren en contenedores Docker sobre WSL2, no en la VM de VirtualBox. Los puertos solo se publican en `127.0.0.1`. Para levantarlo, desde `final-project/`:

```bash
infisical run --env=dev -- docker compose up -d --wait   # sin Infisical: docker compose up -d --wait
```

El laboratorio queda en `http://localhost:3000/lab.html`.

## 2. Ataques reproducidos, antes y después

El script `e2e/attacks.js` lanza los mismos ataques contra las dos API desde un navegador real. Esta es su salida del 19/12/2026 (completa en `evidence/attacks.txt`):

| Ataque | Vulnerable (`:8080`) | Corregida (`:8081`) |
|---|---|---|
| Ver la cuenta de otro usuario (IDOR) | 200 saldo de bruno | 404 |
| Transferir sin token CSRF      | 200 | 403 |
| Transferencia forzada por el atacante (CSRF) | saldo cambia | saldo intacto |
| Cerrar la sesión con GET desde otro sitio | sesión cerrada | sesión abierta |
| Sacar dinero de la cuenta de otro | 200 | 404 |
| Sin iniciar sesión, abrir la administración | 200 | 401 |
| Cliente entra a la lista de usuarios | 200 | 403 |
| Cambiar la cookie a role=admin | 200 | 403 |
| SSRF: leer un secreto de la intranet | secreto leído | 400 |
| Path traversal: leer un archivo interno | archivo leído | 404 |
| Buscar destinatario            | cédula y saldo | datos mínimos |

Además, 5 usos legítimos responden igual en las dos versiones, así que las correcciones no rompen el funcionamiento normal.

En el laboratorio web se ven tres de estos ataques, primero contra la versión vulnerable y luego contra la corregida.

![Figura 1. IDOR: Ana pide la cuenta de Bruno. Versión vulnerable: el ataque funciona.](evidence/lab/01-idor-vulnerable.png)

*Figura 1. IDOR: Ana pide la cuenta de Bruno. Versión vulnerable: el ataque funciona.*

![Figura 2. IDOR: Ana pide la cuenta de Bruno. Versión corregida: el ataque se bloquea.](evidence/lab/02-idor-fixed.png)

*Figura 2. IDOR: Ana pide la cuenta de Bruno. Versión corregida: el ataque se bloquea.*

![Figura 3. CSRF: otra página intenta mover $100. Versión vulnerable: el ataque funciona.](evidence/lab/03-csrf-vulnerable.png)

*Figura 3. CSRF: otra página intenta mover $100. Versión vulnerable: el ataque funciona.*

![Figura 4. CSRF: otra página intenta mover $100. Versión corregida: el ataque se bloquea.](evidence/lab/04-csrf-fixed.png)

*Figura 4. CSRF: otra página intenta mover $100. Versión corregida: el ataque se bloquea.*

![Figura 5. SSRF: la API intenta leer la intranet. Versión vulnerable: el ataque funciona.](evidence/lab/05-ssrf-vulnerable.png)

*Figura 5. SSRF: la API intenta leer la intranet. Versión vulnerable: el ataque funciona.*

![Figura 6. SSRF: la API intenta leer la intranet. Versión corregida: el ataque se bloquea.](evidence/lab/06-ssrf-fixed.png)

*Figura 6. SSRF: la API intenta leer la intranet. Versión corregida: el ataque se bloquea.*

### La página atacante

El ataque CSRF sale de otro origen, `http://localhost:4000`: una página que ofrece un premio falso. Al pulsar el botón envía un formulario oculto que pide transferir $100 a la cuenta 3, y el navegador adjunta la cookie de sesión de Ana. La página no puede leer la respuesta del banco, así que el resultado se comprueba en el saldo (`/api/me`).

![Figura 7. API vulnerable: saldo de Ana antes, 1500.](evidence/lab/07-balance-before-vulnerable.png)

*Figura 7. API vulnerable: saldo de Ana antes, 1500.*

![Figura 8. Página atacante apuntando a la API vulnerable.](evidence/lab/08-attacker-vulnerable.png)

*Figura 8. Página atacante apuntando a la API vulnerable.*

![Figura 9. API vulnerable: saldo de Ana después, 1400.](evidence/lab/09-balance-after-vulnerable.png)

*Figura 9. API vulnerable: saldo de Ana después, 1400.*

![Figura 10. API corregida: saldo de Ana antes, 1500.](evidence/lab/10-balance-before-fixed.png)

*Figura 10. API corregida: saldo de Ana antes, 1500.*

![Figura 11. Página atacante apuntando a la API corregida.](evidence/lab/11-attacker-fixed.png)

*Figura 11. Página atacante apuntando a la API corregida.*

![Figura 12. API corregida: saldo de Ana después, 1500.](evidence/lab/12-balance-after-fixed.png)

*Figura 12. API corregida: saldo de Ana después, 1500.*

La API vulnerable respondió 200 y la corregida 403, porque la petición llega sin token CSRF. La página atacante muestra el mismo tipo de mensaje en los dos casos: desde otro origen no sabe si funcionó.

## 3. Vulnerabilidades encontradas

SonarQube reportó **3 vulnerabilidades**, todas en la configuración de seguridad de Spring.

| # | Regla de Sonar | Severidad | Dónde | CWE | OWASP Top 10:2025 |
|---|---|---|---|---|---|
| 1 | `java:S4502` Protección CSRF deshabilitada | High | `SecurityConfig.java:24` | CWE-352 | A01:2025 Broken Access Control |
| 2 | `java:S5804` Enumeración de usuarios | Medium | `UsersConfig.java:34` | CWE-203, CWE-200 | A07:2025 Authentication Failures |
| 3 | `java:S2092` Cookie sin el atributo `Secure` | Low | `SecurityConfig.java:30` | CWE-614, CWE-311 | A02:2025 Security Misconfiguration |

Las categorías OWASP siguen la versión 2025 de los apuntes de clase. Sonar cita todavía la de 2021: A01 para S4502 y S5804, y A04 y A05 para S2092.

![Figura 13. Panel del proyecto vulnerable: 3 vulnerabilidades (nota D) y Quality Gate fallido.](evidence/sonar/02-sonar-overall-code.png)

*Figura 13. Panel del proyecto vulnerable: 3 vulnerabilidades (nota D) y Quality Gate fallido.*

![Figura 14. Lista de vulnerabilidades: 1 High, 1 Medium y 1 Low.](evidence/sonar/03-sonar-issues-list.png)

*Figura 14. Lista de vulnerabilidades: 1 High, 1 Medium y 1 Low.*

## 4. Detalle de cada vulnerabilidad

### 4.1 CSRF deshabilitado (`java:S4502`, High)

- Código vulnerable: [`vulnerable/.../SecurityConfig.java`, línea 24](vulnerable/api/src/main/java/ec/edu/ups/bank/SecurityConfig.java#L24)
- Código corregido: [`fixed/.../SecurityConfig.java`, línea 29](fixed/api/src/main/java/ec/edu/ups/bank/SecurityConfig.java#L29) (se eliminó `csrf.disable()`; el comentario marca dónde estaba)

**Qué encontró Sonar.** En `SecurityConfig.java`, línea 24, la protección CSRF de Spring Security está desactivada:

```java
.csrf(csrf -> csrf.disable())
```

![Figura 15. Sonar señala la línea 24 de SecurityConfig.java.](evidence/sonar/04-s4502-csrf-location.png)

*Figura 15. Sonar señala la línea 24 de SecurityConfig.java.*

**Por qué es vulnerable.** Sin el token CSRF, la API acepta cualquier petición que lleve la cookie de sesión, venga de donde venga. Un sitio malicioso que la víctima visite mientras tiene la sesión abierta puede enviar `POST /api/transfers` y el navegador adjunta la cookie automáticamente: la transferencia se ejecuta con la identidad de la víctima. Es el ataque CSRF que reproduce el laboratorio.

**Qué recomienda Sonar.** No desactivar la protección que Spring Security trae por defecto, ni excluir rutas de ella.

![Figura 16. Recomendación de Sonar: Spring trae la protección CSRF activa; no se debe desactivar.](evidence/sonar/05-s4502-csrf-how-to-fix.png)

*Figura 16. Recomendación de Sonar: Spring trae la protección CSRF activa; no se debe desactivar.*

**Cómo lo corregimos.** Seguimos la recomendación: en la versión corregida se eliminó `csrf.disable()`. El cliente obtiene el token en `/api/csrf` y lo envía en cada petición que cambia datos. Una petición sin token recibe `403` y no mueve dinero (prueba [`transferWithoutTokenIsRejectedAndKeepsBalance`](fixed/api/src/test/java/ec/edu/ups/bank/AccessControlTest.java#L116)).

```java
// FIX V2 and V4: CSRF protection stays on (Spring Security default)
```

### 4.2 Enumeración de usuarios (`java:S5804`, Medium)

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

![Figura 17. Sonar señala la línea 34 de UsersConfig.java.](evidence/sonar/08-s5804-user-enumeration-location.png)

*Figura 17. Sonar señala la línea 34 de UsersConfig.java.*

**Por qué es vulnerable.** Si el login responde distinto cuando el usuario no existe que cuando la contraseña es incorrecta, un atacante puede probar nombres y obtener la lista de usuarios válidos. Esa lista le sirve después para ataques de contraseña (*credential stuffing*, fuerza bruta dirigida) y phishing.

**Qué recomienda Sonar.** Que el usuario inexistente se reporte solo dentro de `loadUserByUsername` y que el login devuelva siempre el mismo error genérico. No lanzar `UsernameNotFoundException` fuera de ese método ni desactivar `HideUserNotFoundExceptions`.

![Figura 18. Recomendación de Sonar para Spring: los patrones que revelan si un usuario existe.](evidence/sonar/09-s5804-user-enumeration-how-to-fix.png)

*Figura 18. Recomendación de Sonar para Spring: los patrones que revelan si un usuario existe.*

**Cómo lo corregimos.** Primero comprobamos el comportamiento. La prueba [`unknownUserAndWrongPasswordGetTheSameAnswer`](fixed/api/src/test/java/ec/edu/ups/bank/AccessControlTest.java#L140) intenta entrar con un usuario que existe (`ana`) y con uno que no (`nobody`), ambos con contraseña incorrecta, y los dos reciben el mismo `401` con el cuerpo vacío. La respuesta ya era igual en ambos casos. Sonar marcaba el código porque la excepción se lanzaba dentro de una lambda y no reconocía que esa lambda implementa `loadUserByUsername`.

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

### 4.3 Cookie sin el atributo `Secure` (`java:S2092`, Low)

- Código vulnerable: [`vulnerable/.../SecurityConfig.java`, línea 30](vulnerable/api/src/main/java/ec/edu/ups/bank/SecurityConfig.java#L30) (la cookie se usa para autorizar en [`AdminController.java`, línea 33](vulnerable/api/src/main/java/ec/edu/ups/bank/AdminController.java#L33))
- Código corregido: [`fixed/.../SecurityConfig.java`, línea 27](fixed/api/src/main/java/ec/edu/ups/bank/SecurityConfig.java#L27) (`hasRole("ADMIN")`; `audit` ya no lee la cookie: [`AdminController.java`, línea 31](fixed/api/src/main/java/ec/edu/ups/bank/AdminController.java#L31))

**Qué encontró Sonar.** En `SecurityConfig.java`, línea 30, al iniciar sesión se crea una cookie `role` sin el atributo `Secure`:

```java
Cookie role = new Cookie("role", admin ? "admin" : "customer");
role.setHttpOnly(true);
```

![Figura 19. Sonar señala la línea 30 de SecurityConfig.java.](evidence/sonar/10-s2092-cookie-secure-location.png)

*Figura 19. Sonar señala la línea 30 de SecurityConfig.java.*

**Por qué es vulnerable.** Sin `Secure`, el navegador también envía la cookie por HTTP sin cifrar, y cualquiera que intercepte el tráfico (por ejemplo, en una Wi-Fi pública) puede leerla. En esta aplicación el problema es mayor que lo que describe la regla: `AdminController.audit` usa esa cookie para decidir si el usuario es administrador. Como el cliente puede editarla, basta cambiarla a `role=admin` para obtener privilegios de administrador (CWE-863).

**Qué recomienda Sonar.** Llamar a `setSecure(true)` sobre la cookie, para que solo viaje por HTTPS.

![Figura 20. Recomendación de Sonar: llamar a setSecure(true).](evidence/sonar/11-s2092-cookie-secure-how-to-fix.png)

*Figura 20. Recomendación de Sonar: llamar a setSecure(true).*

**Cómo lo corregimos.** Fuimos más allá de la recomendación, porque `setSecure(true)` protege la cookie en tránsito pero no impide que el cliente la modifique. Se eliminó la cookie `role`: el rol queda en la sesión del servidor y la autorización usa `hasRole("ADMIN")`. Las pruebas [`roleCookieIsIgnored`](fixed/api/src/test/java/ec/edu/ups/bank/AccessControlTest.java#L189) y [`adminKeepsItsFunctions`](fixed/api/src/test/java/ec/edu/ups/bank/AccessControlTest.java#L195) comprueban que la cookie falsa ya no da acceso y que el administrador real conserva sus funciones.

```java
.requestMatchers(HttpMethod.GET, "/api/admin/users", "/api/admin/audit").hasRole("ADMIN")
```

## 5. Resultado después de la corrección

La versión corregida se analizó en un segundo proyecto, `bank-a01-fixed`, con el mismo alcance que el vulnerable.

| | Versión vulnerable | Versión corregida |
|---|---|---|
| Vulnerabilidades | 3 | **0 (nota A)** |
| Quality Gate | Falla (1 problema en código nuevo) | Pasa |
| Cobertura de pruebas | 83,4 % | 89,2 % |
| Pruebas | 16, todas pasan | 21, todas pasan |

| Vulnerabilidad | Recomendación de Sonar | Corrección aplicada |
|---|---|---|
| S4502 CSRF | No desactivar la protección CSRF | Se reactivó; el cliente envía el token |
| S5804 Enumeración | Reportar el usuario inexistente solo en `loadUserByUsername` | Clase `DemoUserDetailsService` con ese método explícito |
| S2092 Cookie | `setSecure(true)` | Se eliminó la cookie; el rol se toma de la sesión |

![Figura 21. Los dos proyectos en SonarQube: la versión vulnerable con 3 vulnerabilidades (D) y la corregida con 0 (A).](evidence/sonar/13-sonar-projects-both.png)

*Figura 21. Los dos proyectos en SonarQube: la versión vulnerable con 3 vulnerabilidades (D) y la corregida con 0 (A).*

![Figura 22. Panel de la versión corregida: 0 vulnerabilidades.](evidence/sonar/14-fixed-overall-code.png)

*Figura 22. Panel de la versión corregida: 0 vulnerabilidades.*

![Figura 23. Lista de problemas de la versión corregida: "No Issues".](evidence/sonar/15-fixed-issues-list.png)

*Figura 23. Lista de problemas de la versión corregida: "No Issues".*

![Figura 24. Actividad de la versión corregida: la vulnerabilidad S5804 desaparece en el análisis posterior a la refactorización.](evidence/sonar/16-fixed-activity.png)

*Figura 24. Actividad de la versión corregida: la vulnerabilidad S5804 desaparece en el análisis posterior a la refactorización.*

### SonarQube for IDE

La extensión analiza en VS Code los archivos abiertos. En la versión vulnerable marca las mismas tres reglas que el servidor (S4502, S2092 y S5804) y dos avisos más de mantenibilidad (S1130 y S112).

![Figura 25. SonarQube for IDE en la versión vulnerable: S4502 y S2092 en SecurityConfig.java, S5804 en UsersConfig.java.](evidence/sonar/05-ide-vulnerable.png)

*Figura 25. SonarQube for IDE en la versión vulnerable: S4502 y S2092 en SecurityConfig.java, S5804 en UsersConfig.java.*

En `SecurityConfig.java` y `UsersConfig.java` de la versión corregida no queda ningún aviso de SonarQube. Los 7 avisos que cuenta el panel son de otras fuentes y el filtro los oculta.

![Figura 26. SonarQube for IDE en la versión corregida: el filtro por sonar no devuelve resultados.](evidence/sonar/12-ide-fixed.png)

*Figura 26. SonarQube for IDE en la versión corregida: el filtro por sonar no devuelve resultados.*

## 6. Vulnerabilidades que SonarQube no detectó

La API vulnerable tiene más fallas de control de acceso que Sonar no reporta. También están corregidas en la versión segura, pero se detectan con pruebas y revisión de código, no con el análisis estático:

| Vulnerabilidad | Dónde | CWE | Por qué Sonar no la detecta |
|---|---|---|---|
| IDOR: ver o usar la cuenta de otro | `AccountController` | CWE-639 | Es lógica de negocio: Sonar no sabe a quién pertenece cada cuenta |
| Administración abierta a cualquiera | `SecurityConfig`, `/api/admin/users` | CWE-425, CWE-862 | `permitAll()` es válido; Sonar no sabe que la ruta es sensible |
| Rol tomado de una cookie | `AdminController.audit` | CWE-863 | Solo marca el atributo `Secure` de la cookie (4.3) |
| SSRF | `ReceiptController` | CWE-918 | Necesita *taint analysis*, que no incluye la edición Community |
| Path traversal | `StatementController` | CWE-22 | Necesita *taint analysis*, que no incluye la edición Community |
| Exposición de datos de terceros | `RecipientController` | CWE-201, CWE-359 | Es una decisión de diseño sobre qué datos se devuelven |

## 7. Abordaje y SSDLC

### 7.1 Cómo se abordó y cómo se detectó

El ejemplo es una banca ficticia con dos versiones de la misma API. Las fallas de la versión vulnerable se introdujeron a propósito. Se reproduce cada ataque, se analiza con SonarQube, se corrige y se repite la misma prueba contra la versión corregida.

| Forma de detección | Qué encontró |
|---|---|
| SonarQube (análisis estático) | CSRF desactivado, cookie sin `Secure`, enumeración de usuarios |
| Ataque reproducido (`e2e/attacks.js`) | IDOR, transferencia ajena, administración, cookie de rol, SSRF, path traversal, exposición de datos |
| Pruebas automáticas (`AccessControlTest`) | Fijan el comportamiento: el fallo en una versión y el rechazo en la otra |
| Revisión de código | La causa de cada caso, marcada con `FLAW` y `FIX` |

### 7.2 Problema común y actores

El patrón que se repite es que el servidor comprueba **quién es** el usuario, pero no **qué puede hacer**. Una sesión válida no basta.

Es un problema común: A01:2025 Broken Access Control ocupa el primer puesto del OWASP Top 10, el 3,74 % de las aplicaciones probadas tenía una o más de sus 40 CWE, y desde 2025 incluye SSRF.

| Actor | Qué le afecta o qué hace |
|---|---|
| Cliente legítimo | Pierde dinero y expone sus datos |
| Atacante | Cambia un identificador, una cookie o una URL; no necesita romper el cifrado ni la contraseña de la víctima |
| Desarrollador | Escribe la comprobación de permisos y sus pruebas |
| Operación | Vigila los rechazos `DENIED` y responde |
| Auditor o dueño del negocio | Define quién puede hacer qué y verifica que se cumpla |

### 7.3 Por qué ocurre, propiedades y alternativas

La fase de origen es el criterio del grupo sobre dónde debió evitarse cada falla.

| Caso | Causa | Fase de origen | Control aplicado | Alternativa o complemento |
|---|---|---|---|---|
| IDOR y transferencia ajena | No se comprueba el dueño | Diseño | `AccountAccessPolicy` | Filtrar por dueño en la consulta; `@PreAuthorize` |
| Administración abierta | Basta con iniciar sesión, o ni eso | Análisis | `hasRole("ADMIN")` y `denyAll()` | Seguridad por método |
| Cookie de rol | Se confía en un dato del cliente | Diseño | Rol en la sesión del servidor | Token firmado |
| CSRF | Protección desactivada | Desarrollo | Token CSRF y `SameSite=strict` | Comprobar la cabecera `Origin` |
| SSRF | Se visita cualquier URL | Diseño | Lista de destinos permitidos | Segmentar la red |
| Path traversal | El nombre de archivo no se valida | Desarrollo | Formato estricto y dueño | Identificador en lugar de nombre |
| Exposición de datos | Se devuelven campos de más | Análisis | Respuesta con solo lo necesario | Objetos de respuesta por caso de uso |

**Trazabilidad por caso.** Principios, propiedades y tipos de control con los nombres de los apuntes; requisitos de OWASP ASVS 5.0.

| Caso | CWE | ASVS | Propiedad afectada | Principio de diseño seguro | Tipo de control |
|---|---|---|---|---|---|
| IDOR y transferencia ajena | 639 | 8.2.2 | Confidencialidad, integridad | Privilegios mínimos; control seguro de errores | Preventivo, detección, proactivo |
| Administración abierta | 425, 862 | 8.2.1 | Confidencialidad | Privilegios mínimos; minimizar el área de ataque; separación de funciones | Preventivo, detección, proactivo |
| Cookie de rol | 863 | 8.3.1 | Confidencialidad | Validación de datos de entrada; separación de funciones | Preventivo, detección, proactivo |
| CSRF | 352 | 3.5.1 | Integridad, no repudio, disponibilidad | Seguridad por defecto | Preventivo, detección, proactivo |
| SSRF | 918 | 1.3.6 | Confidencialidad | Validación de datos de entrada | Preventivo, detección, proactivo |
| Path traversal | 22 | 5.3.2 | Confidencialidad | Validación de datos de entrada | Preventivo, detección, proactivo |
| Exposición de datos | 201, 359 | 15.3.1 | Confidencialidad | Privilegios mínimos | Preventivo, proactivo |
| Cookie sin `Secure` | 614 | 3.3.1 | Confidencialidad | Seguridad por defecto | Preventivo, proactivo |
| Enumeración de usuarios | 203 | 6.3.8 | Confidencialidad | Control seguro de errores | Preventivo, proactivo |

- **Preventivo:** la corrección en la versión segura.
- **Detección:** el registro `DENIED` de la versión corregida (requisitos 16.3 de ASVS). La exposición de datos no genera registro, y un anónimo recibe 401 sin dejar rastro.
- **Proactivo:** pruebas automáticas, ataques de `e2e/attacks.js` y SonarQube.
- **Defensa en profundidad:** se combinan la regla por ruta, la política de propiedad y el registro.
- **Propiedades:** con CSRF la transferencia queda a nombre de la víctima (no repudio) y otro sitio puede cerrarle la sesión (disponibilidad). La trazabilidad mejora con los registros `DENIED` y `TRANSFER`, pero el no repudio no queda garantizado: los registros no están protegidos contra modificación.

**Sesión: por qué no basta.** La API usa sesión en el servidor, identificada por una cookie. La sesión responde *quién eres* (autenticación), no *qué puedes hacer* (autorización). En el IDOR la sesión es válida y aun así se entrega la cuenta de otro, porque nadie compara el dueño del recurso con el usuario de la sesión. El CSRF abusa de que el navegador envía esa cookie por sí solo. La versión corregida usa la cookie `SAFE_SESSION` con `SameSite=strict`, exige token CSRF, toma el rol de la sesión y no de una cookie editable, y bloquea durante un minuto tras 5 intentos fallidos.

**Política de acceso.** Es la que aplica la versión corregida. Se documentó a partir del código; en un SSDLC completo se define en el análisis, antes de programar.

| Operación | Anónimo | Cliente | Administrador |
|---|---|---|---|
| Ver una cuenta | No | Solo la propia | No |
| Transferir | No | Solo desde la propia | No |
| Descargar estado de cuenta | No | Solo el propio | No |
| Buscar destinatario | No | Nombre y cuenta enmascarada | No |
| Importar comprobante | No | Solo del destino permitido | No |
| Listar usuarios y auditoría | No | No | Sí |
| Cualquier otra ruta | No | No | No |

La sesión y el token (`/api/csrf`) son públicos para poder iniciar sesión.

### 7.4 Controles por fase del SDLC

| Fase | Controles | En este proyecto |
|---|---|---|
| Análisis | Requisitos de seguridad (ASVS 5.0, V8), roles y matriz de permisos | Matriz documentada después, a partir del código |
| Diseño | Modelado de amenazas con STRIDE, privilegios mínimos, política central | Política central aplicada; STRIDE básico, posterior al código |
| Desarrollo | SonarQube for IDE, revisión de código, no desactivar protecciones | Correcciones aplicadas y revisadas con SonarQube for IDE |
| Pruebas | Pruebas por rol y por dueño, SAST, Quality Gate | Aplicado; DAST propuesto |
| Operaciones | Registro y alertas de rechazos, respuesta a incidentes | Registro aplicado; alertas propuestas |

**Cuándo colocar el control.** Lo antes posible: un permiso sin definir en el análisis no lo detecta ninguna herramienta después.

### 7.5 Modelado de amenazas (STRIDE)

Modelado básico hecho después, a partir del código. En un SSDLC completo se hace en el diseño.

| Amenaza | Ejemplo en el banco | Control existente | Pendiente |
|---|---|---|---|
| Suplantación (*Spoofing*) | Adivinar la contraseña de otro usuario | Bloqueo de un minuto tras 5 intentos | Segundo factor |
| Manipulación (*Tampering*) | Editar la cookie de rol o forzar una transferencia | Rol en la sesión y token CSRF | |
| Repudio (*Repudiation*) | Negar una transferencia | Registro `TRANSFER` | Proteger los registros |
| Divulgación (*Information disclosure*) | IDOR, path traversal, SSRF, datos de más | Política, validación y respuesta mínima | |
| Denegación de servicio (*Denial of service*) | Cerrar la sesión de la víctima o bloquear su cuenta con intentos fallidos | Token CSRF en el cierre de sesión | Límite de peticiones; el bloqueo puede usarse contra la víctima |
| Elevación de privilegios (*Elevation of privilege*) | Entrar a la administración como cliente | `hasRole("ADMIN")` y `denyAll()` | |

### 7.6 Inteligencia artificial y revisión humana

Propuesta de trabajo para prevenir estas fallas:

- La IA ayuda a generar código, casos de prueba y explicaciones de los hallazgos. Ese código puede funcionar y aun así no comprobar el dueño.
- Las herramientas automatizan lo repetible: análisis estático, pruebas y Quality Gate.
- Una persona decide quién puede hacer qué, revisa los cambios que tocan permisos y acepta o rechaza cada hallazgo.
- Ningún cambio de autorización se integra sin una prueba que intente el acceso prohibido.

## 8. Conclusiones

- SonarQube encontró 3 vulnerabilidades en la configuración de seguridad. La más grave, CSRF deshabilitado, corresponde a un ataque que el laboratorio reproduce y entra en A01:2025 Broken Access Control.
- Las recomendaciones de Sonar señalan la dirección correcta, pero hay que aplicarlas con criterio. En la cookie, la recomendación (`setSecure(true)`) no bastaba, porque el problema real era usar la cookie para autorizar. En la enumeración de usuarios se comprobó con una prueba que el comportamiento ya era seguro y se ajustó el código al patrón que Sonar reconoce.
- Después de las correcciones, la versión segura queda en 0 vulnerabilidades y todas las pruebas pasan.
- Sonar no detecta las fallas de lógica de negocio (IDOR, roles) ni, en la edición Community, las de *taint analysis* (SSRF, path traversal). El análisis estático complementa las pruebas y la revisión de código, pero no las reemplaza.
