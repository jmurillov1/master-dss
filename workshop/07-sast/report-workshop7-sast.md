# Taller 7: Análisis estático de código con SonarQube

Asignatura: Diseño y Desarrollo de Software Seguro
Herramientas: SonarQube Community Build 26.12.0.136340 (Taller 6), `sonarsource/sonar-scanner-cli` en Docker, JDK 25 (`javac 25.0.5.1`), SonarQube for IDE en VS Code
Proyectos en SonarQube: el código está en dos carpetas y cada una tiene su proyecto en el servidor, con el mismo perfil (`UPS Java Seguro`) y el mismo Quality Gate (`UPS Estricto`) para poder compararlos:

| Carpeta | Contenido | Proyecto en el servidor | Resultado actual |
|---|---|---|---|
| [`java-sonarqube-original/`](java-sonarqube-original) | `src/App.java` del enunciado, **sin corrección** (igual al del Taller 5) | `java-sonarqube-original` | 10 hallazgos, Quality Gate **Failed** |
| [`java-sonarqube-fixed/`](java-sonarqube-fixed) | `src/ec/edu/ups/taller/AppFixed.java`, **corregido** | `java-sonarqube` | 0 hallazgos, Quality Gate **Passed** |

El proyecto `java-sonarqube` (clave que pide el enunciado) conserva además el **histórico de los 7 análisis** del laboratorio (pestaña *Activity*): primero el código original, luego la corrección intermedia con SHA-256 y al final `AppFixed.java`. El proyecto `java-sonarqube-original` se añadió después para poder ver el código sin corrección en su propio panel, sin tener que reconstruirlo desde el histórico.

Ambiente: **Docker sobre WSL2**, no Docker Desktop. El servidor y el scanner corren en contenedores. Como el scanner usa `--network host`, la URL es `http://localhost:9001` y no `http://host.docker.internal:9001` como indica el PDF.

## 1. Preparación del ambiente

| Paso | Qué se hizo | Resultado |
|---|---|---|
| 1 | `javac -version`, `docker compose ps` | `javac 25.0.5.1`; `sonarqube` y `sonar_db` en `Up` |
| 2 | Ingreso a `http://localhost:9001` con la contraseña de `admin` ya cambiada en el Taller 6 | Servidor `UP`, versión 26.12.0.136340 |
| 3 | Proyecto manual con *Project key* y *Display name* `java-sonarqube`; token de usuario `taller-ide` | Proyecto creado (`TRK`) y token generado |
| 4 | `sonar-project.properties` ([original](java-sonarqube-original/sonar-project.properties), [fixed](java-sonarqube-fixed/sonar-project.properties)) con `projectKey`, `projectName`, `sources=src`, `java.binaries=out` y `sourceEncoding=UTF-8` | Creado en la raíz, junto a `src` |
| 5 | Compilación con `javac -d out` y scanner en Docker | `ANALYSIS SUCCESSFUL` |
| 6 | SonarQube for IDE en modo conectado: URL `http://localhost:9001`, token de usuario, *Configure Binding* a `java-sonarqube` | _Completar con la captura del IDE_ |

El token es un secreto: no se guarda en el repositorio ni en `sonar-project.properties`, solo en la variable de entorno `SONAR_TOKEN` al ejecutar el scanner. `out/` está en el `.gitignore` del proyecto.

```bash
# desde java-sonarqube-original/ (antes) y luego desde java-sonarqube-fixed/ (después)
javac -d out $(find src -name '*.java')
docker run --rm --network host \
  -e SONAR_HOST_URL=http://localhost:9001 -e SONAR_TOKEN="$SONAR_TOKEN" \
  -v "$PWD:/usr/src" sonarsource/sonar-scanner-cli
```

![Captura 1: proyecto creado en el servidor](evidence/01-project-created.png)
![Captura 2: IDE conectado al servidor (modo conectado)](evidence/02-connected-mode.png)
![Captura 3: scanner con ANALYSIS SUCCESSFUL](evidence/03-scanner-success.png)

### 1.1 Perfil personalizado

El proyecto arranca con el perfil por defecto de Java, **Sonar way core** (263 reglas). Con él el servidor reportó solo **3 hallazgos** y 0 Code Smells, frente a los 10 que mostró el IDE en modo independiente en el Taller 5.

Se creó el perfil **UPS Java Seguro** (`Quality Profiles → Copy`) como copia de *Sonar way extended* (326 reglas), con 7 reglas adicionales activadas:

| Regla | Por qué |
|---|---|
| `java:S106` | `System.out` en lugar de un logger (lo reportó el IDE) |
| `java:S112` | Excepciones genéricas |
| `java:S1068` | Campo privado sin uso (`ADMIN_PASSWORD`) |
| `java:S1220` | Paquete por defecto |
| `java:S4719` | `getBytes("UTF-8")` en lugar de `StandardCharsets` |
| `java:S2629` | Concatenación dentro de llamadas al logger (apareció al corregir S106) |
| `java:S2093` | `try-with-resources`, como sustituto de la regla de recursos sin cerrar |

Se asignó al proyecto (`add_project`) y se repitió el scanner. Con este perfil el servidor reportó los mismos **10 hallazgos** que el IDE. Es la diferencia que demuestra que se entendió la herramienta: **el resultado depende del perfil de reglas**, no solo del código.

![Captura 4: perfil UPS Java Seguro asignado al proyecto](evidence/04-custom-profile.png)

## 2. Hallazgos

### 2.1 En el IDE (panel Problems / SonarQube Findings)

_Completar con la captura del panel del IDE ya conectado al servidor. Debe coincidir con los 10 hallazgos de la tabla siguiente._

![Captura 5: hallazgos en el IDE](evidence/05-ide-findings.png)

### 2.2 En el servidor

Con el perfil personalizado: **10 hallazgos abiertos** (3 Vulnerabilidades y 7 Code Smells), 0 Bugs, `security_rating` 4 (D) y `sqale_rating` 2 (B). Quality Gate *Sonar way*: **Passed**, porque solo evalúa el código nuevo y en el primer análisis no hay referencia anterior.

| Línea | Regla | Tipo | Severidad | Mensaje |
|---|---|---|---|---|
| 1 | `java:S1220` | Code Smell | Minor | Mover el archivo a un paquete con nombre |
| 12 | `java:S1068` | Code Smell | Major | Eliminar el campo privado `ADMIN_PASSWORD` sin uso |
| 15 | `java:S2245` | Vulnerabilidad | Major | Generador pseudoaleatorio en un contexto de seguridad |
| 22, 23, 25 | `java:S106` | Code Smell | Major | `System.out` en lugar de un logger |
| 34 | `java:S2077` | Vulnerabilidad | Major | Consulta SQL formateada dinámicamente |
| 41 | `java:S112` | Code Smell | Major | Excepciones genéricas |
| 42 | `java:S4790` | Vulnerabilidad | Crítica | Algoritmo de hash débil (MD5) |
| 43 | `java:S4719` | Code Smell | Minor | Nombre de charset en lugar de `StandardCharsets.UTF_8` |

![Captura 6: proyecto en el servidor con Quality Gate y lista de issues](evidence/06-server-issues.png)

### 2.3 Comparación con la tabla del enunciado

| Línea de código | Defecto esperado | Tipo esperado | Lo observado |
|---|---|---|---|
| `ADMIN_PASSWORD` con valor fijo | Credencial en claro | Vulnerabilidad | **No reportado** como credencial, aunque `S2068` y `S6437` están activas. Solo sale como campo sin uso (S1068, Code Smell) |
| `ADMIN_PASSWORD` sin uso | Campo que nunca se usa | Code Smell | S1068, Code Smell. Coincide |
| Consulta SQL concatenada en `login()` | Inyección SQL | Vulnerabilidad | S2077, Vulnerabilidad. Coincide |
| `Connection`, `Statement` y `ResultSet` sin cerrar | Recurso sin liberar | Bug | **No reportado.** La regla `java:S2095` no existe en Community Build (`Rule not found`); `S2093` activada tampoco saltó |
| MD5 en `hash()` | Hash débil | Vulnerabilidad | S4790, Vulnerabilidad crítica. Coincide |
| `Random` en `createToken()` | Generador no criptográfico | Security Hotspot | S2245, pero como **Vulnerabilidad**: en esta versión la regla lleva la etiqueta `former-hotspot` |

Tres diferencias respecto al enunciado: la credencial fija no se detecta, el Bug de recursos no existe en Community y `Random` es Vulnerabilidad y no Hotspot. Detectar el flujo de datos (por ejemplo `S3649` para inyección SQL) tampoco está en Community. Estos límites de la edición gratuita son un argumento para la revisión humana.

## 3. Las vulnerabilidades desde el punto de vista de todos los actores

| Hallazgo | Desarrollador | Atacante | Usuario legítimo | Organización / operador |
|---|---|---|---|---|
| **Inyección SQL** (CWE-89, A05:2025 Injection) | Concatena la entrada sin pensar en datos hostiles | `admin' --` anula la comprobación de la contraseña | Su cuenta puede ser usada por otro | Acceso no autorizado a la base de datos |
| **MD5** (CWE-327, A04:2025 Cryptographic Failures) | Cree que cualquier hash protege | Descifra los hashes con GPU o tablas rainbow | Sus contraseñas reutilizadas quedan expuestas | Fuga de credenciales |
| **Contraseña en el código** (CWE-798) | La deja por comodidad | La lee del repositorio, del historial o del binario | Sin efecto directo | No se puede rotar sin redesplegar |
| **`Random` para tokens** (CWE-338) | Usa la clase más conocida | Predice el siguiente token y suplanta al usuario | Alguien actúa en su nombre | Sesiones no confiables |
| **Recursos sin cerrar** | Fuga de conexiones sin darse cuenta | Agota las conexiones (indisponibilidad) | Servicio lento o caído | Caídas difíciles de diagnosticar |

## 4. Técnicas de mitigación según el marco de referencia

| Hallazgo | Técnica 1 | Técnica 2 | Marco de referencia |
|---|---|---|---|
| Inyección SQL | `PreparedStatement` con parámetros | Mínimo privilegio en la cuenta de la base de datos | SQL Injection Prevention Cheat Sheet, A05:2025 |
| MD5 | Hash lento con sal (PBKDF2 / Argon2id / bcrypt) | Comparación en tiempo constante | Password Storage Cheat Sheet, A04:2025 |
| Contraseña fija | Sacarla del código | Variable de entorno o gestor de secretos | Secrets Management Cheat Sheet, CWE-798 |
| `Random` | `SecureRandom` | Tokens de 256 bits | Secure Random Number Generation Cheat Sheet |
| Recursos sin cerrar | `try-with-resources` | Pool de conexiones | Mantenibilidad / disponibilidad |

## 5. Corrección y nuevo análisis (antes y después)

Cada análisis quedó en el historial del proyecto (7 análisis en total).

| Paso | Código | Perfil / Gate | Hallazgos abiertos | Quality Gate |
|---|---|---|---|---|
| Antes | `App.java` original | Sonar way core / Sonar way | 3 | Passed |
| Antes | `App.java` original | UPS Java Seguro / Sonar way | **10** | Passed |
| Antes | `App.java` original | UPS Java Seguro / UPS Estricto | 10 | **Failed** |
| Corrección del enunciado | MD5 → SHA-256 | UPS Java Seguro / UPS Estricto | **9** | Failed |
| Corrección completa | `AppFixed.java` | UPS Java Seguro / UPS Estricto | **0** | **Passed** |

### 5.1 Corrección pedida: MD5 → SHA-256

Cambio mínimo del enunciado en `hash()`: `MessageDigest.getInstance("SHA-256")`. Se guardó, se recompiló a `out` y se volvió a ejecutar el scanner. Este paso intermedio fue un cambio de una línea sobre `App.java` y no tiene carpeta propia: `java-sonarqube-original/` conserva el código sin ningún cambio. El hallazgo `java:S4790` pasó a **`CLOSED / FIXED`**: las vulnerabilidades bajaron de 3 a 2 y los hallazgos abiertos de 10 a 9. Los otros 9 no cambiaron.

SHA-256 evita el algoritmo roto, pero sigue siendo un hash rápido y sin sal: no es adecuado para contraseñas. Es una corrección para pasar la regla, no para resolver el problema.

![Captura 7: antes de la corrección (10 hallazgos)](evidence/07-before-fix.png)
![Captura 8: después de SHA-256 (S4790 cerrado, 9 hallazgos)](evidence/08-after-fix.png)

### 5.2 Corrección completa

Se aplicó [`AppFixed.java`](java-sonarqube-fixed/src/ec/edu/ups/taller/AppFixed.java) (copia del de `../05-ide`) (PBKDF2 con sal, `SecureRandom`, `PreparedStatement`, `try-with-resources`, `Logger`, excepciones específicas, paquete con nombre), en `java-sonarqube-fixed/src` (en lugar de `App.java`), se recompiló con `javac -Xlint:all` y se volvió a ejecutar el scanner. Resultado: **0 hallazgos abiertos**, 0 Bugs, 0 Vulnerabilidades, 0 Code Smells, y calificaciones de fiabilidad, seguridad y mantenibilidad en A.

![Captura 9: servidor sin hallazgos sobre el código corregido](evidence/09-server-fixed.png)

## 6. Práctica adicional: Quality Gate estricto

Se creó el Quality Gate **UPS Estricto** (`Quality Gates → Create`), que hereda las condiciones de *Sonar way* y añade seis condiciones sobre **todo el código** (*Overall Code*):

| Condición (todo el código) | Falla si |
|---|---|
| `vulnerabilities` | > 0 |
| `bugs` | > 0 |
| `code_smells` | > 0 |
| `security_rating` | peor que A |
| `reliability_rating` | peor que A |
| `sqale_rating` (mantenibilidad) | peor que A |

Resultado sobre `App.java` original: **Failed**, con `vulnerabilities` = 3, `code_smells` = 7, `security_rating` = 4 (D) y `sqale_rating` = 2 (B). Con *Sonar way* el mismo código había dado Passed.

Resultado sobre `AppFixed.java`: la primera vez falló solo por `new_coverage` = 0 % (condición heredada de *Sonar way*: cobertura mínima del 80 % en código nuevo). El proyecto no tiene pruebas unitarias y el taller trata de hallazgos de seguridad, por lo que **se quitó esa condición del gate**. Con las demás, el resultado es **Passed**. La decisión es discutible en un proyecto real: allí se mantendría y se escribirían las pruebas.

![Captura 10: UPS Estricto en Failed sobre el código original](evidence/10-strict-gate-failed.png)
![Captura 11: UPS Estricto en Passed sobre el código corregido](evidence/11-strict-gate-passed.png)

## 7. Preguntas de control

### 1. Diferencia entre el análisis del IDE y el del scanner. ¿Por qué se usan ambos?

El IDE analiza el archivo abierto mientras se escribe y da retroalimentación inmediata al desarrollador. El scanner envía el proyecto completo (con las clases compiladas) al servidor, que guarda el historial, aplica el Quality Gate y muestra el resultado a todo el equipo. En modo conectado el IDE descarga el perfil de reglas del servidor, así que ambos aplican las mismas reglas. Se observó en este taller: con el perfil por defecto el servidor mostró 3 hallazgos y el IDE independiente 10; con el perfil personalizado el servidor igualó los 10. Se usan los dos porque el IDE evita que el defecto llegue al commit, y el servidor es la verificación obligatoria y compartida.

### 2. ¿Para qué sirve el token? ¿Qué riesgo implica publicarlo?

Es la credencial con la que el IDE y el scanner se identifican ante el servidor sin usar la contraseña del usuario. Si se publica en un repositorio, cualquiera que lo lea actúa con los permisos de ese usuario: puede leer el análisis del proyecto, crear o borrar proyectos o cambiar reglas, según el rol. Se corrige revocándolo y generando otro, y se evita pasándolo por una variable de entorno (`SONAR_TOKEN`) en lugar de escribirlo en archivos. En este taller el token solo existió en esa variable.

### 3. ¿Qué función cumple `sonar.projectKey`? ¿Qué pasa si no coincide?

Es el identificador único del proyecto: relaciona el análisis, el servidor y la vinculación del IDE. Si no coincide con la clave creada en el servidor, el análisis falla o se envía a otro proyecto, y el proyecto aparece vacío.

### 4. ¿Por qué mejora el análisis de Java con las clases compiladas en `out`?

Porque el analizador usa el bytecode para resolver tipos, herencia y llamadas entre clases y bibliotecas. Con eso puede seguir el flujo de datos y evitar falsos positivos y negativos que el código fuente solo no permite ver. Sin `out`, el scanner avisa de que faltan los binarios de Java.

### 5. ¿Qué indica el Quality Gate y por qué puede fallar aunque el programa funcione?

Indica si el código cumple las condiciones definidas. Falla cuando alguna no se cumple, aunque el código compile y funcione, porque mide calidad y seguridad y no funcionamiento. Se observó: `App.java` compilaba y funcionaba, y el gate *Sonar way* dio Passed porque solo mira código nuevo, pero el gate estricto sobre todo el código dio Failed con 3 vulnerabilidades y 7 Code Smells.

### 6. Después de cambiar MD5 por SHA-256, ¿qué cambió en el editor y en el servidor?

En el editor, el hallazgo de `S4790` desaparece al guardar el archivo, porque el IDE analiza en segundos y no necesita el servidor. En el servidor no cambió nada hasta volver a compilar y ejecutar el scanner. Entonces `S4790` pasó a `CLOSED / FIXED`, las vulnerabilidades bajaron de 3 a 2 y los hallazgos abiertos de 10 a 9. La diferencia es de momento y de alcance: el editor responde en segundos al archivo abierto; el servidor solo se actualiza con un nuevo análisis del proyecto completo, pero guarda el historial y el estado de cada hallazgo.

## 8. Conclusión

El laboratorio funciona de extremo a extremo: servidor en Docker, proyecto con token y `sonar-project.properties`, scanner, perfil personalizado y Quality Gate propio. Lo más importante que mostró no es el número de hallazgos sino que **el resultado depende de la configuración**: con el perfil por defecto el servidor dio 3 hallazgos, con el perfil personalizado 10; y con el gate por defecto el código inseguro pasaba, mientras que con el gate estricto sobre todo el código fallaba.

También mostró los límites de la edición Community: no detectó la contraseña fija como credencial, no tiene la regla de recursos sin cerrar ni el análisis de flujo de datos para inyección SQL, y clasifica `Random` como Vulnerabilidad cuando el enunciado lo da por Hotspot. Por eso un panel limpio no equivale a código seguro: hace falta revisión humana.

La corrección mínima del enunciado (MD5 → SHA-256) cerró el hallazgo, pero dejó una práctica débil. La corrección completa (`AppFixed.java`) cerró los 10 y llevó el gate estricto a Passed. Recomendaciones: usar consultas parametrizadas, guardar contraseñas con un hash lento y con sal, `SecureRandom` para valores impredecibles, secretos fuera del código, un perfil de reglas adaptado al riesgo del proyecto, y un Quality Gate sobre todo el código, no solo el nuevo, para no heredar deuda de seguridad.
