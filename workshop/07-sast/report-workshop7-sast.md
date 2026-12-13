# Taller 7: Análisis estático de código con SonarQube

Asignatura: Diseño y Desarrollo de Software Seguro
Herramientas: SonarQube Community Build 26.12.0.136340 (Taller 6), `sonarsource/sonar-scanner-cli`, JDK 25 (`javac 25.0.5.1`), SonarQube for IDE en VS Code

Ambiente: Docker sobre WSL2 en lugar de Docker Desktop. El servidor y el scanner corren en contenedores. El PDF indica la URL `http://host.docker.internal:9001`, pero aquí el scanner usa `--network host` y se conecta a `http://localhost:9001`. El laboratorio se ejecutó sobre un SonarQube recién instalado, con un solo proyecto, `java-sonarqube`.

| Carpeta | Contenido |
|---|---|
| [`java-sonarqube/`](java-sonarqube) | `src/App.java` del enunciado, sin corregir |
| [`java-sonarqube-fixed/`](java-sonarqube-fixed) | `src/ec/edu/ups/taller/AppFixed.java`, corregido (la versión del [Taller 5](../05-ide) más un paquete con nombre, que resuelve S1220) |

Las dos carpetas se analizan contra el mismo proyecto, por lo que su historial (5 análisis) guarda el antes y el después. La carpeta original se llama `java-sonarqube`, como en el enunciado.

## 1. Preparación del ambiente

### 1.1 Comprobación (parte 1)

`javac -version` (JDK 25) y los dos contenedores, `sonarqube` y `sonar_db`, en estado `Up`.

![Ambiente: javac y contenedores](evidence/01-environment.png)

### 1.2 Primer ingreso, proyecto y token (pasos 2 y 3)

SonarQube obliga a cambiar la contraseña por defecto, porque la cuenta `admin` administra proyectos, tokens y reglas. Después se creó el proyecto local con *Display name* y *Project key* `java-sonarqube`, la definición de código nuevo *Follows the instance's default* y un token de usuario `taller-ide`.

![Cambio obligatorio de la contraseña](evidence/02-update-password.png)
![Creación del proyecto](evidence/03-create-project.png)
![Definición de código nuevo](evidence/04-new-code-definition.png)
![Generación del token, antes de pulsar Generate](evidence/05-generate-token.png)

El token es un secreto: no está en el repositorio ni en `sonar-project.properties`.

### 1.3 `sonar-project.properties` y modo conectado (pasos 4 y 5)

SonarQube for IDE se conectó a `http://localhost:9001` con el token y la carpeta se vinculó al proyecto `java-sonarqube`.

![sonar-project.properties y proyecto vinculado](evidence/06-connected-mode.png)

### 1.4 Scanner (paso 6)

```bash
read -rs SONAR_TOKEN && export SONAR_TOKEN
javac -d out $(find src -name "*.java")
docker run --rm --network host \
  -e SONAR_HOST_URL="http://localhost:9001" -e SONAR_TOKEN="$SONAR_TOKEN" \
  -v "$(pwd):/usr/src" sonarsource/sonar-scanner-cli
```

![Scanner con ANALYSIS SUCCESSFUL](evidence/07-scanner-success.png)

## 2. Resultado del análisis de `App.java`

Con la configuración por defecto (perfil *Sonar way core*, de 263 reglas, y Quality Gate *Sonar way*) el resultado fue *Passed*, con 3 hallazgos de seguridad, uno de ellos también de mantenibilidad. Pasa porque *Sonar way* solo evalúa código nuevo y en el primer análisis no hay referencia anterior.

![Quality Gate Passed](evidence/08-quality-gate.png)

El mismo panel muestra el aviso *Limited security analysis*, según el cual Community Build no busca vulnerabilidades de inyección (SQL, XSS y otras).

| Línea | Regla | Severidad | Hallazgo |
|---|---|---|---|
| 42 | `java:S4790` | High | Algoritmo de hash débil (MD5) |
| 15 | `java:S2245` | Medium | Generador pseudoaleatorio (`Random`) |
| 34 | `java:S2077` | Medium (seguridad), Low (mantenibilidad) | Consulta SQL formateada dinámicamente |

![Lista de issues del proyecto](evidence/09-issues.png)

En el IDE, el panel *Problems* muestra los mismos tres hallazgos (`S2245`, `S2077` y `S4790`). Los dos avisos sobre `ADMIN_PASSWORD` son de la extensión de Java, no de SonarQube.

![Panel Problems de VS Code en modo conectado](evidence/10-ide-problems.png)

## 3. Comparación con la tabla del enunciado

| Línea de código | Defecto esperado | Tipo esperado | Lo observado |
|---|---|---|---|
| `ADMIN_PASSWORD` con valor fijo | Credencial en claro | Vulnerabilidad | No se reportó, aunque `S2068` y `S6437` están activas |
| `ADMIN_PASSWORD` sin uso | Campo que nunca se usa | Code Smell | SonarQube no lo reportó con el perfil por defecto, pero la extensión de Java sí lo marcó. Con el perfil del anexo aparece como `S1068` |
| Consulta SQL concatenada en `login()` | Inyección SQL | Vulnerabilidad | `S2077`. Coincide |
| `Connection`, `Statement` y `ResultSet` sin cerrar | Recurso sin liberar | Bug | No se reportó: `java:S2095` no existe en esta instancia de Community Build |
| MD5 en `hash()` | Hash débil | Vulnerabilidad | `S4790`. Coincide |
| `Random` en `createToken()` | Generador no criptográfico | Security Hotspot | `S2245`, como hallazgo de seguridad en lugar de Hotspot (la regla lleva la etiqueta `former-hotspot`) |

Tampoco existe `java:S3649`, que detecta inyección SQL mediante análisis de flujo de datos, así que un panel con pocos hallazgos puede corresponder a un código inseguro.

## 4. Las vulnerabilidades desde el punto de vista de todos los actores

| Hallazgo | Desarrollador | Atacante | Usuario legítimo | Organización / operador |
|---|---|---|---|---|
| Inyección SQL (CWE-89, A05:2025 Injection) | Concatena la entrada sin pensar en datos hostiles | `admin' --` anula la comprobación de la contraseña | Otro puede usar su cuenta | Acceso no autorizado a la base de datos |
| MD5 (CWE-327, A04:2025 Cryptographic Failures) | Cree que cualquier hash protege | Recupera contraseñas con GPU o tablas rainbow | Sus contraseñas reutilizadas quedan expuestas | Fuga de credenciales |
| Contraseña en el código (CWE-798, A07:2025 Authentication Failures) | La deja por comodidad | La lee del repositorio, del historial o del binario | Sus datos quedan al alcance de quien la lea | No se puede rotar sin redesplegar |
| `Random` para tokens (CWE-338, A04:2025 Cryptographic Failures) | Usa la clase más conocida | Predice el siguiente token y suplanta al usuario | Alguien actúa en su nombre | Sesiones no confiables |
| Recursos sin cerrar (CWE-772) | Fuga conexiones sin notarlo | Agota las conexiones | Servicio lento o caído | Caídas difíciles de diagnosticar |

## 5. Técnicas de mitigación según el marco de referencia

Cada hallazgo tiene dos técnicas. La última columna indica si `AppFixed.java` la aplica.

| Hallazgo | Técnica | Por qué funciona | Marco de referencia | En `AppFixed.java` |
|---|---|---|---|---|
| Inyección SQL | `PreparedStatement` con parámetros | La sentencia y los datos viajan por separado, así que la entrada no puede cambiar la estructura de la consulta | OWASP SQL Injection Prevention Cheat Sheet | Sí |
| Inyección SQL | Mínimo privilegio en la cuenta de la base de datos | Si una inyección llegara a ocurrir, solo alcanza lo que la cuenta puede hacer | OWASP SQL Injection Prevention Cheat Sheet | No, se configura en la base de datos |
| MD5 | Hash lento con sal (PBKDF2, Argon2id o bcrypt) | Las 600 000 iteraciones encarecen cada intento y la sal inutiliza las tablas precalculadas | OWASP Password Storage Cheat Sheet | Sí, PBKDF2 |
| MD5 | Comparación en tiempo constante | El tiempo de respuesta no revela cuántos bytes del hash coinciden | OWASP Password Storage Cheat Sheet | Sí |
| Contraseña fija | Sacarla del código | Deja de estar en el repositorio y en el binario; si ya se publicó, además hay que cambiarla | OWASP Secrets Management Cheat Sheet | Sí |
| Contraseña fija | Variable de entorno o gestor de secretos | El secreto se entrega al ejecutar y se puede rotar sin recompilar | OWASP Secrets Management Cheat Sheet | No, el código corregido ya no necesita esa contraseña |
| `Random` para tokens | `SecureRandom` | Usa una fuente criptográfica, y ver tokens anteriores no permite calcular el siguiente | OWASP Cryptographic Storage Cheat Sheet | Sí |
| `Random` para tokens | Tokens de 256 bits | El espacio de valores es demasiado grande para adivinarlos por fuerza bruta | OWASP Session Management Cheat Sheet | Sí |
| Recursos sin cerrar (CWE-772) | `try-with-resources` | Java cierra el recurso al salir del bloque, incluso si hay una excepción | Tutorial de Java de Oracle, *The try-with-resources Statement* | Sí |
| Recursos sin cerrar (CWE-772) | Pool de conexiones | Limita cuántas conexiones se abren y las reutiliza | OWASP Denial of Service Cheat Sheet | No |

## 6. Corrección y nuevo análisis (paso 8)

Se aplicó el cambio mínimo que pide el enunciado en `hash()`, `MessageDigest.getInstance("SHA-256")`, y se observó en el editor y en el servidor.

En el editor, al guardar desapareció `S4790` y quedaron dos avisos de SonarQube, sin ejecutar el scanner.

![VS Code tras el cambio a SHA-256](evidence/11-ide-sha256.png)

En el servidor, el cambio apareció solo después de recompilar y ejecutar el scanner.

![Recompilación y nuevo análisis](evidence/12-sha256-scanner.png)
![Después: quedan 2 issues](evidence/13-sha256-issues.png)

| Momento | Hallazgos | `S4790` |
|---|---|---|
| Antes (MD5) | 3 | Abierto ([captura](evidence/09-issues.png)) |
| Después (SHA-256) | 2 | Cerrado ([captura](evidence/13-sha256-issues.png)) |

Después se restauró `MD5` para que `java-sonarqube/` siga sin corregir. SHA-256 elimina el aviso, pero sigue siendo un hash rápido y sin sal, inadecuado para contraseñas. `AppFixed.java` resuelve el problema (sección 7.2).

## 7. Práctica adicional

### 7.1 Quality Gate estricto sobre todo el código

Se creó el gate *UPS Estricto*. Conserva las cuatro condiciones sobre código nuevo con las que nace (issues, hotspots revisados, cobertura y duplicación) y añade cuatro sobre todo el código:

| Condición (*Overall Code*) | Falla si |
|---|---|
| Security Issues | > 0 |
| Reliability Issues | > 0 |
| Maintainability Issues | > 0 |
| Security Rating | peor que A |

![Condiciones de UPS Estricto](evidence/14-strict-gate-conditions.png)
![Gate asignado a java-sonarqube](evidence/15-strict-gate-assigned.png)

El mismo `App.java` que pasaba con *Sonar way* ahora da *Failed*, con 3 Security Issues, 1 Maintainability Issue y Security Rating D.

![Failed sobre el código original](evidence/16-strict-gate-failed.png)

### 7.2 Resolver cada issue

Se analizó `AppFixed.java`: `PreparedStatement`, PBKDF2 con sal, `SecureRandom`, `try-with-resources`, `Logger`, excepciones específicas y paquete con nombre.

![Scanner sobre el código corregido](evidence/19-fixed-scanner-success.png)

El resultado fue de 0 issues en seguridad, fiabilidad y mantenibilidad, las tres con calificación A. El Quality Gate estricto sigue en *Failed* por una sola condición: la cobertura del código nuevo es 0 % y el mínimo es 80 %, porque el proyecto no tiene pruebas unitarias. No es un hallazgo de seguridad, pero la condición se dejó en el gate.

![Código nuevo: solo falla la cobertura](evidence/20-fixed-new-code.png)
![Todo el código: 0 issues](evidence/21-fixed-overall-code.png)

## 8. Preguntas de control

### 1. Diferencia entre el análisis del IDE y el del scanner. ¿Por qué se usan ambos?

El IDE analiza el archivo abierto mientras se escribe y avisa al desarrollador de inmediato. El scanner envía el proyecto completo, con las clases compiladas, al servidor, que guarda el historial, aplica el Quality Gate y lo muestra a todo el equipo. En modo conectado el IDE usa las reglas del servidor. En el Taller 5, sin conexión, el IDE mostró 10 hallazgos; en este taller, en modo conectado, mostró los mismos 3 que el servidor con el perfil por defecto. Se usan los dos porque el IDE evita que el defecto llegue al commit y el servidor es la verificación compartida.

### 2. ¿Para qué sirve el token? ¿Qué riesgo implica publicarlo?

Identifica al IDE y al scanner ante el servidor sin usar la contraseña. Si se publica, quien lo lea actúa con los permisos de ese usuario: puede leer los análisis o, según el rol, borrar proyectos y cambiar reglas. Se remedia revocándolo y se evita pasándolo por `SONAR_TOKEN` en lugar de escribirlo en archivos.

### 3. ¿Qué función cumple `sonar.projectKey`? ¿Qué pasa si no coincide?

Es el identificador único que relaciona el análisis, el proyecto del servidor y la vinculación del IDE. Si no coincide, los resultados no llegan al proyecto creado: se rechazan o van a otro proyecto, según los permisos del token.

### 4. ¿Por qué mejora el análisis de Java con las clases compiladas en `out`?

El analizador usa el bytecode para resolver tipos, herencia y llamadas a otras clases y bibliotecas. Con esa información comete menos falsos positivos y falsos negativos que si analizara solo el código fuente.

### 5. ¿Qué indica el Quality Gate y por qué puede fallar aunque el programa funcione?

Indica si el código cumple las condiciones definidas, que miden calidad y seguridad. No comprueba que el programa funcione. `App.java` compilaba y pasaba con *Sonar way*, pero falló con *UPS Estricto*. `AppFixed.java` no tiene issues y aun así falla por falta de pruebas.

### 6. Después de cambiar MD5 por SHA-256, ¿qué cambió en el editor y en el servidor?

En el editor, al guardar el archivo desapareció `S4790` y los avisos de SonarQube bajaron de 3 a 2, sin ejecutar nada ([captura](evidence/11-ide-sha256.png)). El servidor solo refleja el último análisis que recibe: hubo que recompilar y ejecutar el scanner ([captura](evidence/12-sha256-scanner.png)) para que allí bajaran de 3 a 2 ([captura](evidence/13-sha256-issues.png)). Así, el IDE responde de inmediato y en local, mientras que el servidor guarda el registro compartido.

## 9. Conclusión

El resultado de un análisis estático depende tanto de la configuración como del código. El mismo `App.java` dio 3 hallazgos con el perfil por defecto y 10 con un perfil ampliado; pasó con el gate *Sonar way* y falló con un gate sobre todo el código. Además, Community Build no reportó la contraseña fija ni los recursos sin cerrar, por lo que sigue haciendo falta la revisión humana.

Cambiar MD5 por SHA-256 cerró un aviso sin resolver el problema de fondo. `AppFixed.java` sí lo resolvió y quedó con 0 issues. Se recomienda usar consultas parametrizadas, contraseñas con hash lento y sal, `SecureRandom`, mantener los secretos fuera del código, elegir un perfil de reglas acorde al riesgo, aplicar un Quality Gate a todo el código y escribir pruebas unitarias para cumplir la cobertura.

## Anexo: perfil de reglas personalizado

El enunciado no pide este análisis, pero la rúbrica sí exige un perfil personalizado. Se creó *UPS Java Seguro* como copia de *Sonar way extended* (326 reglas) y se activaron 6 más, para un total de 332. La copia, la activación y la asignación al proyecto se hicieron desde la interfaz web.

| Regla activada | Qué detecta |
|---|---|
| `java:S106` | `System.out` en lugar de un logger |
| `java:S112` | Excepciones genéricas |
| `java:S1068` | Campo privado sin uso |
| `java:S1220` | Paquete por defecto |
| `java:S4719` | Nombre de charset en lugar de `StandardCharsets` |
| `java:S2629` | Argumentos de log evaluados sin necesidad |

![Perfil UPS Java Seguro asignado al proyecto](evidence/17-custom-profile.png)

Con este perfil, `App.java` da 10 issues:

| Línea | Regla | Hallazgo |
|---|---|---|
| archivo | `java:S1220` | Mover a un paquete con nombre |
| 12 | `java:S1068` | `ADMIN_PASSWORD` sin uso |
| 15 | `java:S2245` | Generador pseudoaleatorio |
| 22, 23, 25 | `java:S106` | `System.out` |
| 34 | `java:S2077` | SQL formateado dinámicamente |
| 41 | `java:S112` | Excepción genérica |
| 42 | `java:S4790` | Hash débil |
| 43 | `java:S4719` | `getBytes("UTF-8")` |

![10 issues con el perfil personalizado](evidence/18-custom-profile-issues.png)

`AppFixed.java` con el mismo perfil no tiene issues.

![0 issues en el código corregido](evidence/22-fixed-custom-profile-zero.png)
