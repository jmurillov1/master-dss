# Taller 3: SQL Injection

A05:2025 – Injection
Ejercicio: `3.8.1_sql_injections`

## Infografía

![Infografía resumen](infographic.png)

## 1. Introducción

El ejercicio entrega un programa de línea de comandos en Java (`Main.java`) que pide un usuario y una
contraseña y los valida contra una base SQLite (`users.db`), generada a partir de `create_db.sql`. El
objetivo es lograr un "Login Successful" sin conocer una contraseña válida, e incluso sin un usuario real.

## 2. Preparación del ambiente

Repositorio git local en `workshop/03-sql/3.8.1_sql_injections/` (commit inicial con el material oficial:
`Main.java`, `create_db.sql`, `Makefile`, el driver JDBC de SQLite ya extraído en `org/sqlite/` y
`inPython/` con la versión equivalente en Python). Trabajo en la terminal de la máquina virtual de
VirtualBox del taller (`security-exercises-s2021-finalcheck`), dentro de
`~/Desktop/EXERCISES/3.8.1_sql_injections`.

```
$ cd 3.8.1_sql_injections
$ ls
Main.java  Makefile  create_db.sql  inPython/  org/  META-INF/
```

`users.db` ya estaba generado. Compilación:

```
$ javac Main.java
```

<p align="center">
  <img src="evidence/01-compilation.png" alt="Captura 1: terminal con javac Main.java terminado" width="700">
  <br>
  <em>Captura 1: terminal con javac Main.java terminado</em>
</p>

## 3. La vulnerabilidad

```java
String sqlQuery = "SELECT COUNT(*) AS count FROM USERS WHERE username == '" + username
        + "' AND password == '" + password + "'";
statement = c.createStatement();
results = statement.executeQuery(sqlQuery);
```

El usuario y la contraseña se concatenan directamente dentro del texto de la consulta SQL, sin escape ni
validación. Una comilla simple en cualquiera de los dos campos cierra la cadena SQL y deja que el resto
de lo escrito se interprete como código.

### 3.1 Desde la perspectiva de cada actor

| Actor | Cómo percibe/encuentra la vulnerabilidad |
|---|---|
| Atacante | No necesita ninguna credencial previa: cualquier cliente que pueda escribir texto en los campos de usuario o contraseña puede probar caracteres especiales de SQL. |
| Desarrollador | Construyó la consulta concatenando cadenas por comodidad, confiando en que el usuario y la contraseña son solo texto plano de autenticación, no código. |
| Usuarios legítimos | No ven nada distinto: su login normal sigue funcionando igual, la falla solo se nota si alguien prueba caracteres especiales. |

## 4. Explotación

Login legítimo, para comparar:

```
$ java Main
username: some_guy
password: his_password
Login Successful! Welcome some_guy
```

Inyección con un usuario real pero sin su contraseña. La contraseña `' OR '1' = '1` convierte la cláusula
`WHERE` en `(username == 'some_guy' AND password == '') OR ('1' = '1')`, que siempre es verdadera:

```
$ java Main
username: some_guy
password: ' OR '1' = '1
Login Successful! Welcome some_guy
```

<p align="center">
  <img src="evidence/02-password-injection.png" alt="Captura 2: login exitoso usando la inyeccion en el campo password, sin la contraseña real" width="700">
  <br>
  <em>Captura 2: login exitoso usando la inyeccion en el campo password, sin la contraseña real</em>
</p>

La misma inyección funciona con un usuario que no existe en la base de datos:

```
$ java Main
username: no_existe_este_user
password: x' OR '1'='1
Login Successful! Welcome no_existe_este_user
```

<p align="center">
  <img src="evidence/03-injection-without-valid-user.png" alt="Captura 3: login exitoso con un usuario que no existe en la base de datos" width="700">
  <br>
  <em>Captura 3: login exitoso con un usuario que no existe en la base de datos</em>
</p>

## 5. Impacto

| Actor | Impacto |
|---|---|
| Atacante | Entra al sistema como cualquier usuario cuyo nombre conozca o invente, sin ninguna contraseña real. La misma técnica de inyección, extendida con `UNION SELECT`, permitiría leer cualquier columna de la tabla `USERS`, incluidas las contraseñas de todos los usuarios. |
| Víctima (usuario suplantado) | Cualquiera puede iniciar sesión con su nombre sin su consentimiento ni su contraseña. |
| Operador del sistema | Pierde por completo el control de quién entra: el mecanismo de autenticación no distingue entre un usuario legítimo y uno que solo adivinó o inventó un nombre. |

Severidad: alta. El costo del ataque es mínimo (una cadena de texto conocida) y el resultado es la
evasión total del control de acceso.

## 6. Propiedades del software vulneradas

| Propiedad | Justificación |
|---|---|
| Autenticación | El mecanismo de login se evade por completo: ni la contraseña real ni, en algunos casos, un usuario real son necesarios (§4). |
| Confidencialidad | La misma vulnerabilidad, con una inyección más elaborada (`UNION SELECT`), expone el contenido completo de la tabla `USERS`, incluidas las contraseñas de todos los usuarios. |

## 7. Principios de diseño incumplidos

Referencia: principios de Saltzer y Schroeder y OWASP Secure Design Principles.

| Principio | Cómo se incumple |
|---|---|
| Separación entre código y datos | El usuario y la contraseña, que son datos, se insertan directamente en el texto de la instrucción SQL, que es código. |
| No confiar en la entrada del usuario | No hay ninguna validación de lo que el usuario escribe antes de usarlo para construir la consulta. |
| Defensa en profundidad | No existe ninguna otra barrera (validación de formato, lista blanca de caracteres) que frene la inyección si la construcción de la consulta falla. |

## 8. Técnicas de mitigación según marco de referencia

Marco: OWASP SQL Injection Prevention Cheat Sheet.

| # | Técnica | Marco | Por qué mitiga |
|---|---|---|---|
| 1 | Prepared Statements (consultas parametrizadas) | OWASP SQL Injection Prevention Cheat Sheet, regla principal | El valor de username y password viaja como parámetro ligado (`?`), nunca como texto dentro de la consulta: el driver JDBC siempre lo trata como dato, nunca como SQL, sin importar qué caracteres contenga. |
| 2 | Validación de entrada por lista blanca en el username (`^[A-Za-z0-9_]+$`) | OWASP SQL Injection Prevention Cheat Sheet, defensa en profundidad adicional a la parametrización | Todos los usernames reales de `create_db.sql` son alfanuméricos; cualquier carga con comillas o espacios se descarta antes de llegar a la base de datos, incluso si en algún otro punto del código se construyera una consulta sin parametrizar. |

## 9. Implementación de la mitigación

`Main.java`, construcción de la consulta:

```java
String sqlQuery = "SELECT COUNT(*) AS count FROM USERS WHERE username == ? AND password == ?";
statement = c.prepareStatement(sqlQuery);
statement.setString(1, username);
statement.setString(2, password);
results = statement.executeQuery();
```

Validación de formato del username, antes de llamar a `checkPW`:

```java
private static final java.util.regex.Pattern VALID_USERNAME = java.util.regex.Pattern
        .compile("^[A-Za-z0-9_]+$");
...
if (!VALID_USERNAME.matcher(username).matches()) {
    System.out.println("Invalid username format.");
} else {
    loginSuccess = checkPW(username, password);
}
```

<p align="center">
  <img src="evidence/04-mitigation-code.png" alt="Captura 4: codigo de Main.java editado, con PreparedStatement y la validacion de username" width="700">
  <br>
  <em>Captura 4: codigo de Main.java editado, con PreparedStatement y la validacion de username</em>
</p>

## 10. Pruebas de seguridad

Misma sesión de terminal, tres pruebas seguidas. La inyección del §4 en el campo password, ahora falla:

```
$ java Main
username: some_guy
password: ' OR '1' = '1
Login Failure.
```

El login legítimo, debe seguir funcionando igual que antes de la mitigación:

```
username: some_guy
password: his_password
Login Successful! Welcome some_guy
```

<p align="center">
  <img src="evidence/05-legitimate-login-ok.png" alt="Captura 5: la inyeccion en password fallando y el login legitimo funcionando, en la misma sesion" width="700">
  <br>
  <em>Captura 5: la inyeccion en password fallando y el login legitimo funcionando, en la misma sesion</em>
</p>

La inyección en el campo username, ahora bloqueada por la lista blanca antes de llegar a la base de
datos:

```
username: x' OR '1'='1
password: login
Invalid username format.
Login Failure.
```

<p align="center">
  <img src="evidence/06-injection-blocked.png" alt="Captura 6: las tres pruebas anteriores en la misma sesion, con las dos inyecciones fallando" width="700">
  <br>
  <em>Captura 6: las tres pruebas anteriores en la misma sesion, con las dos inyecciones fallando</em>
</p>

## 11. Conclusiones y recomendaciones

La causa raíz fue construir la consulta SQL concatenando texto del usuario directamente, lo que mezcla
datos y código en una misma cadena. La corrección definitiva es usar `PreparedStatement` con
parámetros ligados, que elimina el problema sin importar qué caracteres llegue a escribir el usuario. La
validación por lista blanca del username es una segunda capa, útil como respaldo si en algún otro punto
del código se repite el error de concatenar texto sin parametrizar.

Se recomienda prohibir en el proyecto la concatenación de texto de usuario dentro de cadenas SQL (por
ejemplo, con una regla de linter) y usar siempre un ORM o `PreparedStatement` como único camino para
construir consultas con datos externos.

## Evidencia capturada

Las capturas están en `workshop/03-sql/evidence/`:

1. `01-compilation.png`: terminal con `javac Main.java` terminado (§2).
2. `02-password-injection.png`: login exitoso con la inyección en el campo password (§4).
3. `03-injection-without-valid-user.png`: login exitoso con un usuario inexistente (§4).
4. `04-mitigation-code.png`: código de `Main.java` con `PreparedStatement` y la validación de username
   (§9).
5. `05-legitimate-login-ok.png`: la inyección en password fallando y el login legítimo funcionando, en
   la misma sesión (§10).
6. `06-injection-blocked.png`: las tres pruebas de la misma sesión, con las dos inyecciones fallando
   (§10).
