# Taller 5: Análisis local con SonarQube for IDE

Asignatura: Diseño y Desarrollo de Software Seguro
Herramientas: Visual Studio Code 1.150.0, SonarQube for IDE 6.5.0 y Extension Pack for Java 0.31.2
Lenguaje: Java, sin herramientas de build
Ambiente: Visual Studio Code sobre Windows, conectado a WSL (Ubuntu 24.04), donde corren las extensiones. El análisis es local, sin modo conectado a un servidor. Este taller no usa la VM de VirtualBox ni Docker.
Código: `taller-sonarqube/src/App.java` (original del enunciado) y `taller-sonarqube/src/ec/edu/ups/taller/AppFixed.java` (corregido)

## 1. Preparación del ambiente y recorrido de las alertas

### 1.1 Preparación

Visual Studio Code 1.150.0 ya estaba instalado (paso 1).

![Visual Studio Code instalado y su versión](evidence/01-vscode-installed.png)

Las extensiones SonarQube for IDE y Extension Pack for Java quedan habilitadas en WSL (paso 2).

![Extensiones SonarQube for IDE y Extension Pack for Java](evidence/02-extensions-installed.png)

El proyecto se creó con `Java: Create Java Project` y la opción *No build tools*. Como pide el enunciado, la carpeta es `taller-sonarqube` y el nombre del proyecto, `java-sonarqube` (paso 3).

![Creación del proyecto java-sonarqube](evidence/03-create-java-project.png)

Después se reemplazó el contenido de `App.java` por el código del enunciado (paso 4). El repositorio guarda ese código en `taller-sonarqube/`.

![App.java del enunciado](evidence/04-app-java.png)

### 1.2 Hallazgos reportados

SonarQube analizó `App.java` sin ejecutarlo y reportó 10 hallazgos en el panel *SonarQube Findings (All Findings)* (paso 5).

![Los 10 hallazgos de App.java](evidence/05-findings-panel-original.png)

| # | Línea | Regla | Mensaje de SonarQube | Tipo |
|---|-------|-------|----------------------|------|
| 1 | 1 | `java:S1220` | Mover el archivo a un paquete con nombre | Code Smell |
| 2 | 12 | `java:S1068` | Eliminar el campo privado `ADMIN_PASSWORD`, que no se usa | Code Smell |
| 3 | 15 | `java:S2245` | Asegurar que usar este generador pseudoaleatorio es seguro | Vulnerabilidad (antes Hotspot) |
| 4 | 22 | `java:S106` | Reemplazar `System.out` por un logger | Code Smell |
| 5 | 23 | `java:S106` | Reemplazar `System.out` por un logger | Code Smell |
| 6 | 25 | `java:S106` | Reemplazar `System.out` por un logger | Code Smell |
| 7 | 34 | `java:S2077` | Asegurar que usar una consulta SQL formateada dinámicamente es seguro | Vulnerabilidad (antes Hotspot) |
| 8 | 41 | `java:S112` | Reemplazar excepciones genéricas por excepciones específicas | Code Smell |
| 9 | 42 | `java:S4790` | Asegurar que este algoritmo de hash débil no se usa en un contexto sensible | Vulnerabilidad (antes Hotspot) |
| 10 | 43 | `java:S4719` | Reemplazar el nombre del charset por `StandardCharsets.UTF_8` | Code Smell |

En total son 3 Vulnerabilidades (S2245, S2077, S4790) y 7 Code Smells. No aparece ningún Bug. El panel del IDE no muestra el tipo; se obtuvo del servidor SonarQube 26.12 (Taller 7), donde esas tres reglas son de tipo Vulnerabilidad y llevan la etiqueta `former-hotspot`: eran Security Hotspots en versiones anteriores, y por eso el enunciado todavía llama Hotspot a `Random`. Los mensajes "Make sure…" del IDE siguen la redacción de los antiguos Hotspots.

Observaciones sobre lo que la herramienta no reportó:

- La contraseña fija no sale como credencial expuesta: SonarQube solo avisa de que `ADMIN_PASSWORD` no se usa (S1068).
- La inyección SQL (S2077) se reporta con el mensaje "Make sure…", que pide revisar si la consulta es segura, y no como inyección confirmada: el análisis de flujo de datos (`S3649`) no existe en la edición Community.
- No se reportan los recursos JDBC sin cerrar (`Connection`, `Statement`, `ResultSet`), aunque son un defecto real.

### 1.3 Información que entrega la herramienta por cada hallazgo

Al abrir un hallazgo se muestra el nombre de la regla y su código, la clasificación y tres pestañas: *Why is this an issue?* (por qué es un problema), *How can I fix it?* (ejemplo no conforme y conforme) y *More Info* (referencias).

S1220, paquete por defecto (Code Smell). Clasificación: *Adaptability issue / Not modular*, atributo *Maintainability*. Explica que los paquetes dan estructura y evitan colisiones de nombres. La solución es declarar `package org.example;`. *More Info* solo trae artículos (Baeldung, tutorialspoint). No muestra referencia de seguridad, porque es un problema de mantenibilidad.

![S1220: por qué es un problema](evidence/06a-s1220-why.png)
![S1220: cómo corregirlo](evidence/06b-s1220-fix.png)
![S1220: más información](evidence/06c-s1220-more-info.png)

S2245, generador pseudoaleatorio (Vulnerabilidad, antes Hotspot). Clasificación: *Responsibility issue / Not trustworthy*, atributo *Security*. Explica que un generador no criptográfico produce valores predecibles y que un atacante puede adivinar tokens de sesión, claves o enlaces de recuperación. La solución es cambiar `new Random()` por `new SecureRandom()`. *More Info* sí trae referencias de seguridad:

- OWASP Top 10 2021 A2 - Cryptographic Failures (en los apuntes de clase, OWASP Top 10:2025, es A04:2025 Cryptographic Failures).
- CWE-338 (PRNG criptográficamente débil), CWE-330, CWE-326 y CWE-1241.
- Regla CERT MSC02-J y el *Secure Random Number Generation Cheat Sheet* de OWASP.

![S2245: por qué es un problema](evidence/07a-s2245-why.png)
![S2245: cómo corregirlo](evidence/07b-s2245-fix.png)
![S2245: referencias de seguridad](evidence/07c-s2245-more-info.png)

## 2. Las vulnerabilidades desde el punto de vista de todos los actores

| Hallazgo | Desarrollador | Atacante | Usuario legítimo | Organización / operador |
|----------|---------------|----------|------------------|-------------------------|
| SQL dinámico (S2077, línea 34) | Escribe la consulta pensando solo en entradas normales | Envía `admin' --` como usuario: el `--` anula la comprobación de la contraseña y entra sin conocerla (A05:2025 Injection, CWE-89) | Puede perder sus datos o ver su cuenta usada por otro | Acceso no autorizado y posible lectura o borrado de la base de datos |
| MD5 (S4790, línea 42) | Cree que "hashear" ya protege la contraseña | Si obtiene la base de datos, descifra los hashes con tablas rainbow o GPU en segundos | Sus contraseñas, reutilizadas en otros sitios, quedan expuestas | Incidente de fuga de credenciales (A04:2025 Cryptographic Failures, CWE-327) |
| `Random` (S2245, línea 15) | Usa la clase más conocida de Java | Predice el siguiente token de sesión a partir del estado del generador y suplanta al usuario (CWE-338) | Alguien actúa en su nombre | Sesiones no confiables |
| Contraseña en el código (S1068, línea 12) | La deja escrita por comodidad | Quien lea el repositorio, el historial de git o el binario la obtiene (CWE-798) | Sin efecto directo, hasta que se use | No se puede rotar sin recompilar y redesplegar |
| Recursos sin cerrar, `System.out`, excepciones genéricas | Código más difícil de mantener y depurar | Agotamiento de conexiones (indisponibilidad) | Servicio lento o caído | Logs no controlados y errores difíciles de diagnosticar |

Lo que SonarQube señala con "Make sure…" son puntos sensibles que piden revisión, no explotaciones confirmadas. Que no se reporte la inyección SQL como confirmada no significa que no lo sea: requiere revisión humana.

## 3. Técnicas de mitigación según el marco de referencia

Las técnicas salen de las recomendaciones de SonarQube y de las guías de OWASP.

| Hallazgo | Técnicas | Por qué funcionan | Marco de referencia |
|---|---|---|---|
| S2077, SQL | `PreparedStatement`; mínimo privilegio en la cuenta de la base de datos | La sentencia y los datos viajan por separado; si aun así hubiera una inyección, solo alcanzaría lo que la cuenta puede hacer | SQL Injection Prevention Cheat Sheet, A05:2025 Injection |
| S4790, MD5 | Hash lento con sal (PBKDF2, Argon2id o bcrypt); comparación en tiempo constante | Cada intento cuesta más, la sal inutiliza las tablas precalculadas y el tiempo de respuesta no filtra el hash | Password Storage Cheat Sheet, A04:2025 Cryptographic Failures |
| S2245, `Random` | `SecureRandom`; tokens de 256 bits | Ver tokens anteriores no permite calcular el siguiente y el espacio de valores no se puede recorrer | Secure Random Number Generation Cheat Sheet, CWE-338 |
| S1068, contraseña fija | Sacar el secreto del código; variable de entorno o gestor de secretos | Deja de estar en el repositorio y en el binario, y se puede rotar sin recompilar | Secrets Management Cheat Sheet, CWE-798 |
| S106, `System.out` | Logger; no registrar secretos | El nivel de log controla la salida y el token no queda escrito | Logging Cheat Sheet, CWE-532 |
| S112, `throws Exception` | Excepciones específicas; excepción propia con la causa | Cada fallo se distingue y se conserva su origen | Mantenibilidad |
| S1220, S4719 | Paquete con nombre; `StandardCharsets` | Evita choques de nombres y errores al escribir el nombre del charset | Mantenibilidad |

Decisión sobre MD5: la primera opción de OWASP es Argon2id, pero no está en la biblioteca estándar de Java y este taller no usa herramientas de build. Se usa PBKDF2-HMAC-SHA256 con 600 000 iteraciones, que OWASP acepta como alternativa y sí está disponible sin dependencias.

## 4. Implementación y evidencia de la corrección

El archivo `AppFixed.java` aplica las técnicas anteriores y deja el `App.java` original intacto, para que el análisis y las capturas de la sección 1 sigan siendo válidos.

| Hallazgo original | Corrección en `AppFixed.java` |
|-------------------|-------------------------------|
| S1220 | `package ec.edu.ups.taller;` |
| S1068 | Se elimina `ADMIN_PASSWORD` |
| S2245 | `SecureRandom` |
| S106 ×3 | `java.util.logging.Logger` |
| S2077 | `PreparedStatement` con `?` y `try-with-resources` |
| S112 | `SQLException` y una excepción propia `HashException` |
| S4790 | PBKDF2-HMAC-SHA256, sal aleatoria de 16 bytes, 600 000 iteraciones |
| S4719 | Ya no se usa `getBytes`: PBKDF2 trabaja con `char[]` |

Cambios adicionales: la columna `password` guarda `sal:hash`, `login()` busca al usuario por nombre y compara el hash en tiempo constante (`MessageDigest.isEqual`), se agrega `register()` para crear usuarios con `hash()`, y el token no se escribe en el log.

Pruebas realizadas:

- `javac -Xlint:all` compila `AppFixed.java` sin errores ni avisos.
- Una prueba aparte comprobó que `verify` acepta la contraseña correcta y rechaza una incorrecta.
- No se probó `login()` ni `register()` contra una base de datos real, porque `lib/` no incluye el driver SQLite y el taller no lo requiere.

Al aplicar la corrección de S106 apareció un hallazgo nuevo, `java:S2629`: la concatenación en `LOG.info("Bienvenido " + user)` se evalúa aunque el nivel de log no la muestre. Se corrigió con formato diferido: `LOG.log(Level.INFO, "Bienvenido {0}", user)`.

SonarQube for IDE no reporta ningún hallazgo en `AppFixed.java`:

![AppFixed.java sin hallazgos](evidence/08-findings-panel-fixed.png)

## 5. Preguntas de control

### 1. ¿Cuándo aparecen los primeros subrayados? ¿En qué se diferencia de un análisis en integración continua?

Los subrayados aparecen a los pocos segundos de abrir o guardar el archivo, mientras se escribe. El análisis es local y solo mira el archivo abierto.

En un servidor de integración continua el análisis corre sobre el proyecto completo después de un commit o pull request. Aplica el quality gate, puede bloquear el merge y guarda el historial. El IDE da retroalimentación inmediata al desarrollador y el servidor es la verificación obligatoria y compartida por el equipo. La inyección SQL por flujo de datos tampoco la confirma Community Build: en el IDE solo salió el aviso S2077.

### 2. Bug, Vulnerabilidad, Security Hotspot y Code Smell

| Tipo | Qué es | Ejemplo en `App.java` |
|------|--------|-----------------------|
| Bug | Error que probablemente produzca un comportamiento incorrecto | Ninguno reportado. Un caso típico serían los recursos JDBC sin cerrar (la regla S2095 no existe en Community Build) |
| Vulnerabilidad | Debilidad que un atacante puede aprovechar | `Random` para el token (S2245), SQL dinámico (S2077) y MD5 (S4790) |
| Security Hotspot | Código sensible que exige que una persona decida si hay riesgo | Ninguno en esta versión: las reglas S2245, S2077, S4790 y S2068 eran Hotspots y ahora son Vulnerabilidades (`former-hotspot`) |
| Code Smell | Problema de mantenibilidad que no es un error directo | Campo `ADMIN_PASSWORD` sin usar (S1068), `System.out` (S106) |

### 3. Al hacer clic en un problema, ¿qué información aparece y qué referencia de seguridad se muestra?

Aparece el nombre y código de la regla, su clasificación y tres pestañas: por qué es un problema, cómo corregirlo (código no conforme y conforme) y más información. La referencia de seguridad está en *More Info* de los hallazgos de seguridad: en S2245 muestra OWASP Top 10 2021 A2 Cryptographic Failures, CWE-338, CWE-330, CWE-326, CWE-1241 y CERT MSC02-J. En el Code Smell S1220 no hay referencia de seguridad. Las capturas de la sección 1.3 lo muestran.

### 4. ¿Por qué se marca la contraseña escrita en el código aunque el programa funcione?

SonarQube hace análisis estático: no ejecuta el programa, revisa cómo está escrito. En esta ejecución el IDE marcó `ADMIN_PASSWORD` (línea 12) como campo privado sin usar (S1068), no como credencial expuesta.

Aun así, la contraseña escrita en el código es un riesgo aunque el programa funcione: queda visible para cualquiera con acceso al repositorio, persiste en el historial de git, viaja en el binario compilado y no se puede cambiar sin recompilar y redesplegar (CWE-798). Debe leerse de una variable de entorno o de un gestor de secretos.

### 5. ¿Por qué la consulta SQL es vulnerable a inyección? ¿Qué cambio propone?

`login()` concatena `user` directamente en el SQL. Un atacante que envíe como usuario `admin' --` convierte la consulta en `... WHERE username = 'admin' --' AND password = ...`. El comentario `--` anula la comprobación de la contraseña y entra sin conocerla (A05:2025 Injection). SonarQube lo marca con S2077 (línea 34).

Cambio propuesto, aplicado en `AppFixed.java`:

```java
String sql = "SELECT password FROM users WHERE username = ?";
try (Connection c = DriverManager.getConnection(DB_URL);
        PreparedStatement ps = c.prepareStatement(sql)) {
    ps.setString(1, user);
    try (ResultSet rs = ps.executeQuery()) {
        return rs.next() && verify(pass, rs.getString(1));
    }
}
```

Los datos ya no se interpretan como SQL, y `try-with-resources` cierra los recursos.

### 6. ¿Por qué no usar MD5 para contraseñas? ¿Qué alternativa propone?

SonarQube lo marca con S4790 (línea 42, Vulnerabilidad). MD5 es rápido, y eso es lo contrario de lo que se necesita: una GPU prueba miles de millones de hashes por segundo. Tiene colisiones conocidas, no incluye sal (dos usuarios con la misma contraseña dan el mismo hash) y es vulnerable a tablas rainbow (A04:2025 Cryptographic Failures).

Alternativa: un algoritmo de hash de contraseñas lento y con sal, como Argon2id (primera opción de OWASP), bcrypt o scrypt. Con la biblioteca estándar de Java, PBKDF2-HMAC-SHA256 con sal e iteraciones altas, que es lo implementado en `AppFixed.java`.

## 6. Conclusión

SonarQube for IDE reportó 10 hallazgos en segundos y sin ejecutar el programa: 3 Vulnerabilidades (SQL dinámico, MD5 y `Random`) y 7 Code Smells. Esto confirma que el análisis estático local permite corregir al escribir el código, antes del commit, y que cada alerta trae su explicación, un ejemplo de corrección y, en las de seguridad, la referencia OWASP/CWE.

La herramienta también tiene límites: no marcó la contraseña fija como credencial, no reportó los recursos sin cerrar y señaló la inyección SQL solo como "asegúrate de que es seguro". Por eso no basta con "limpiar el panel": ese aviso exige que una persona decida si hay riesgo, y los defectos que la herramienta no ve se detectan con revisión de código y con el análisis del servidor de integración continua.

Se recomienda: usar consultas parametrizadas siempre que haya entrada de usuario, guardar contraseñas con un hash lento y con sal, usar `SecureRandom` para todo valor que deba ser impredecible, sacar los secretos del código, y mantener SonarQube en el IDE y también en integración continua con un quality gate. La corrección de `AppFixed.java` lo respalda, ya que quedó sin hallazgos: cada técnica responde a un hallazgo concreto, y al corregir S106 se introdujo S2629, lo que muestra que cada cambio debe volver a analizarse.
