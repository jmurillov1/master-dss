# Taller 3: SQL Injection

A05:2025 Injection
Ejercicio: `3.8.1_sql_injections`
Repositorio: [github.com/jmurillov1/master-dss/workshop/03-sql](https://github.com/jmurillov1/master-dss/tree/main/workshop/03-sql)

## Infografía

![Infografía resumen](infographic.png)

## 1. Introducción

El ejercicio entrega un programa de línea de comandos en Java (`Main.java`) que pide un usuario y una
contraseña y los valida contra una base SQLite (`users.db`), generada a partir de `create_db.sql`. El
objetivo es lograr un "Login Successful" sin conocer una contraseña válida, e incluso sin un usuario real.

## 2. Preparación del ambiente

Todo se ejecuta en la terminal de la máquina virtual de VirtualBox del taller
(`security-exercises-s2021-finalcheck`), en `~/Desktop/EXERCISES/3.8.1_sql_injections`. La VM se ejecuta
en un equipo macOS, por lo que las capturas muestran el entorno de ese equipo alrededor de la VM.

```
$ cd 3.8.1_sql_injections
$ ls
Main.java  Makefile  create_db.sql  inPython/  org/  META-INF/
```

`users.db` ya estaba generado. Se compila con:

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

Usuario y contraseña se concatenan en la consulta SQL sin escape ni validación. Una comilla simple en
cualquiera de los dos campos cierra la cadena y el resto se interpreta como SQL.

### 3.1 Desde la perspectiva de cada actor

| Actor | Cómo percibe/encuentra la vulnerabilidad |
|---|---|
| Atacante | No necesita credenciales: le basta con escribir caracteres especiales de SQL en los campos de usuario o contraseña. |
| Desarrollador | Concatenó cadenas por comodidad, asumiendo que usuario y contraseña son solo texto. |
| Usuarios legítimos | No notan nada: su login funciona igual, y la falla solo aparece con caracteres especiales. |

## 4. Explotación

Login legítimo, como referencia:

```
$ java Main
username: some_guy
password: his_password
Login Successful! Welcome some_guy
```

Inyección con un usuario real y sin su contraseña. La contraseña `' OR '1' = '1` convierte el `WHERE` en
`(username == 'some_guy' AND password == '') OR ('1' = '1')`, siempre verdadero:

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
| Atacante | Entra como cualquier usuario cuyo nombre conozca o invente, sin contraseña. Con `UNION SELECT` podría leer cualquier columna de `USERS`, incluidas las contraseñas. |
| Víctima (usuario suplantado) | Cualquiera inicia sesión con su nombre sin su consentimiento. |
| Operador del sistema | La autenticación no distingue a un usuario legítimo de quien inventó un nombre. |

Severidad: alta. El ataque cuesta una cadena de texto y evade por completo el control de acceso.

## 6. Propiedades del software vulneradas

| Propiedad | Justificación |
|---|---|
| Integridad | El login se evade con una identidad no verificada: no hace falta la contraseña real ni, en algunos casos, un usuario real (§4). |
| Confidencialidad | Con `UNION SELECT` se expone toda la tabla `USERS`, contraseñas incluidas. |

## 7. Principios de diseño incumplidos

Principios de diseño seguro de la clase (con referencia a Saltzer y Schroeder y a OWASP Secure Design Principles).

| Principio | Cómo se incumple |
|---|---|
| Validación de datos de entrada | No se valida la entrada antes de construir la consulta: usuario y contraseña (datos) se insertan en el texto de la instrucción SQL (código). |
| Defensa en profundidad | No hay otra barrera (validación de formato, lista blanca) si falla la construcción de la consulta. |

## 8. Técnicas de mitigación según marco de referencia

Marco: OWASP SQL Injection Prevention Cheat Sheet.

| # | Técnica | Marco | Por qué mitiga |
|---|---|---|---|
| 1 | Prepared Statements (consultas parametrizadas) | OWASP SQL Injection Prevention Cheat Sheet, regla principal | Username y password viajan como parámetros ligados (`?`): el driver JDBC los trata siempre como dato, sin importar sus caracteres. |
| 2 | Validación de entrada por lista blanca en el username (`^[A-Za-z0-9_]+$`) | OWASP SQL Injection Prevention Cheat Sheet, defensa en profundidad adicional a la parametrización | Los usernames de `create_db.sql` son alfanuméricos; una carga con comillas o espacios se descarta antes de llegar a la base, aun si en otro punto se concatenara una consulta. |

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

Tres pruebas seguidas en la misma sesión. La inyección del §4 en el campo password, escrita ahora sin espacios
(`' OR '1'='1`, equivalente a la de §4), falla:

```
$ java Main
username: some_guy
password: ' OR '1'='1
Login Failure.
```

El login legítimo sigue funcionando:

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

La inyección en el campo username la bloquea la lista blanca antes de llegar a la base:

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

La causa raíz fue concatenar texto del usuario en la consulta SQL, mezclando datos y código. La corrección
es `PreparedStatement` con parámetros ligados; la lista blanca del username es una segunda capa por si el
error se repite en otro punto.

Se recomienda prohibir la concatenación de texto de usuario en cadenas SQL (por ejemplo, con una regla de
linter) y construir las consultas con datos externos solo mediante un ORM o `PreparedStatement`.
