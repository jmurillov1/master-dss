# Cómo explicar el proyecto A01 Broken Access Control

Guion detallado para la sustentación. Acompaña a `presentation-a01.pptx` (17 diapositivas, unos 25 minutos). Los comandos de la demostración están en `presentation-guide.md`.

## La idea en una frase

> Iniciar sesión dice **quién eres**; no dice **qué puedes hacer**. Si el servidor no revisa lo segundo, cualquiera entra donde no debe.

Si solo se recuerda una cosa de la exposición, que sea esa.

## Conceptos antes de empezar

| Término | Cómo explicarlo |
|---|---|
| Autenticación | Comprobar la identidad: usuario y contraseña |
| Autorización | Comprobar el permiso: si esa persona puede hacer esa acción sobre ese dato |
| Control de acceso | Las reglas de autorización y el código que las hace cumplir |
| API | El programa del banco que recibe las peticiones |
| Sesión y cookie | El servidor recuerda quién inició sesión; el navegador envía una cookie en cada petición |
| IDOR | Cambiar un identificador y ver o usar algo ajeno |
| CSRF | Otra página hace una acción usando tu sesión abierta |
| SSRF | El atacante hace que el servidor visite una dirección que él no alcanza |
| Path traversal | Usar `../` para leer archivos fuera de la carpeta permitida |
| CWE | Catálogo de tipos de debilidad |
| ASVS | Lista de requisitos de seguridad de OWASP que se pueden verificar |
| SAST y DAST | Analizar el código sin ejecutarlo; analizar la aplicación en ejecución |
| Quality Gate | Condiciones que el código debe cumplir para aprobar el análisis |

## Guion por diapositiva

### 1. Portada (30 s)

«Somos el Grupo 01 y nos correspondió A01:2025 Broken Access Control. Vamos a atacar un banco ficticio, corregirlo y mostrar en qué fase del desarrollo se pudo evitar cada falla. Todos los datos son inventados.»

### 2. El problema (1,5 min)

- A01 es el **primer puesto** del OWASP Top 10: el 3,73 % de las aplicaciones probadas tenía una o más de sus 40 CWE. Desde 2025 incluye SSRF.
- Actores: el **cliente** pierde dinero y datos; el **atacante** solo cambia un número, una cookie o una URL; **desarrollo y operación** escriben el permiso y vigilan; **negocio y auditoría** deciden quién puede qué.
- Recalcar: el atacante no necesita romper el cifrado ni robar la contraseña de la víctima.

### 3. El ejemplo (1 min)

- La misma API en dos versiones: vulnerable (`:8080`) y corregida (`:8081`). El banco y el laboratorio están en `:3000` y la página atacante en `:4000`.
- Java y Spring Boot, en Docker sobre WSL2, **no** en la VM de VirtualBox.
- Las fallas se pusieron **a propósito**. No decir que se «descubrieron» en un sistema real.

### 4. Cómo se abordó (1 min)

Cuatro pasos: reproducir el ataque, analizar la causa, corregir en el servidor y repetir la misma prueba. «No damos una falla por corregida hasta que el mismo ataque falla.»

### 5. Cómo se detectó (1,5 min)

| Técnica | Qué encontró | Por qué no basta sola |
|---|---|---|
| SonarQube | CSRF, cookie sin `Secure`, enumeración de usuarios | No sabe a quién pertenece cada cuenta |
| Ataques reproducidos | IDOR, administración, cookie de rol, SSRF, path traversal, datos de más | Solo prueba lo que se nos ocurre atacar |
| Pruebas automáticas | Fijan el fallo en una versión y el rechazo en la otra | Hay que escribirlas |
| Revisión de código | La causa, marcada con `FLAW` y `FIX` | Depende de quien revisa |

Frase clave: «SonarQube no marcó el IDOR, que es el caso más representativo de A01.»

### 6. Por qué es vulnerable (2 min)

Explicar cada fila como «qué hace el código» y «qué principio rompe».

| Caso | Qué hace la versión vulnerable | Cómo se corrige | Principio |
|---|---|---|---|
| IDOR | `return findById(id);` sin mirar el dueño | `policy.requireOwner(account, principal)` | Privilegios mínimos |
| Transferencia ajena | Acepta el campo `from` sin verificarlo | La misma política sobre la cuenta de origen | Privilegios mínimos |
| Administración | La lista de usuarios está abierta sin sesión | `hasRole("ADMIN")` y negar todo lo no listado | Minimizar el área de ataque |
| Cookie de rol | Cree lo que diga la cookie `role` | El rol sale de la sesión del servidor | Validación de datos de entrada |
| CSRF | `csrf.disable()` | Se deja la protección activa | Seguridad por defecto |
| SSRF | Visita la URL que envíe el cliente | Lista de destinos permitidos, sin redirecciones | Validación de datos de entrada |
| Path traversal | Une el nombre recibido con la carpeta | Formato estricto de nombre y que sea del usuario | Validación de datos de entrada |
| Datos de más | Devuelve cédula y saldo de terceros | Coincidencia exacta, mínimo 3 caracteres y solo lo necesario | Privilegios mínimos |

Si preguntan por los límites del laboratorio: la versión vulnerable restringe el SSRF a los equipos del laboratorio y el path traversal a la carpeta de datos. Protegen nuestro equipo; no son controles de la aplicación.

### 7. Trazabilidad (1,5 min)

No leer la tabla entera. Tomar el IDOR: «CWE-639, requisito ASVS 8.2.2, afecta confidencialidad e integridad».

- **Preventivo:** la corrección.
- **Detección:** el registro `DENIED`.
- **Proactivo:** pruebas, ataques y SonarQube.
- Propiedades: confidencialidad (ver datos ajenos), integridad (mover dinero), disponibilidad (cerrar la sesión de otro), trazabilidad y no repudio (poder demostrar quién hizo qué).

**No afirmar que todo queda registrado:** la exposición de datos no genera registro, y un anónimo que intenta entrar a la administración recibe 401 sin dejar rastro.

### 8. ¿Y la sesión? (1,5 min)

- La sesión vive en el servidor y la cookie la identifica.
- En el IDOR la sesión es **válida**: el error es no comparar el dueño.
- El CSRF aprovecha que el navegador envía la cookie solo.
- La versión corregida usa `SameSite=strict`, exige token CSRF, toma el rol de la sesión y bloquea un minuto tras 5 intentos fallidos.

### 9. Cómo se corrigió (1 min)

Mostrar el antes y el después del código. «La regla está en el servidor. Ocultar un botón en la web no es control de acceso: basta llamar a la API directamente.»

Alternativas: filtrar por dueño en la consulta SQL, o `@PreAuthorize`. Un identificador difícil de adivinar **solo complementa**.

### 10. Dónde nace cada falla (1,5 min)

- **Análisis:** nadie definió quién es administrador ni qué datos se devuelven.
- **Diseño:** no se previó comprobar el dueño, de dónde sale el rol ni qué direcciones se visitan.
- **Desarrollo:** se desactivó una protección o no se validó un nombre de archivo.

Aclarar que la asignación de fases es **criterio del grupo**.

### 11. Política de acceso (1 min)

«El cliente solo actúa sobre lo suyo; el administrador consulta usuarios y auditoría, pero no mueve dinero; todo lo que no está en la lista se niega.» Eso último es separación de funciones y privilegios mínimos.

La escribimos a partir del código; lo correcto es definirla en el análisis.

### 12. Modelado de amenazas (1,5 min)

STRIDE son seis preguntas: ¿pueden hacerse pasar por otro, modificar datos, negar lo que hicieron, ver lo que no deben, dejar sin servicio o ganar privilegios?

Decir lo que falta: segundo factor, proteger los registros y limitar peticiones. El bloqueo por intentos puede usarse para dejar fuera a la víctima.

### Demostración (5 min)

En `http://localhost:3000/lab.html`, con *Network* abierto.

| Paso | Qué decir | Qué se ve |
|---|---|---|
| IDOR activo | «Ana pide la cuenta de Bruno» | 200 con su saldo |
| IDOR protegido | «La misma petición» | 404, para no confirmar que existe |
| CSRF activo | «Otra página mueve dinero de Ana» | Baja el saldo |
| CSRF protegido | «Sin token no se mueve» | El saldo no cambia |
| SSRF activo | «El servidor lee la intranet por nosotros» | 200 con el secreto |
| SSRF protegido | «Destino no permitido» | 400 |

Para mostrar la página atacante: entrar al banco como Ana, abrir `http://localhost:4000`, pulsar «Reclamar premio» y recargar el banco. La página no puede leer la respuesta; la prueba es el saldo.

En *Network* se ve a qué API fue: `?api=vulnerable-8080` o `?api=fixed-8081`.

### 13 y 14. SonarQube y resultados (2 min)

| Medida | Vulnerable | Corregida |
|---|---|---|
| Hallazgos de seguridad | 3 | 0 |
| Quality Gate | Falla | Pasa |
| Pruebas automáticas | 16 | 21 |
| Cobertura | 83,4 % | 89,2 % |

- El gate de la vulnerable falla por un problema en código nuevo.
- «Cero hallazgos no significa cero vulnerabilidades»: el IDOR nunca apareció.
- Las 16 pruebas de la vulnerable pasan porque **documentan** sus fallos.

### 15. SSDLC (1,5 min)

Fases: análisis, diseño, desarrollo, pruebas y operaciones. Separar siempre lo aplicado de lo propuesto.

- Hecho: política central, correcciones, pruebas, SAST, Quality Gate y registro.
- Hecho después, a partir del código: matriz de permisos y STRIDE.
- Propuesto: DAST y alertas.
- **SonarQube for IDE:** en VS Code marca S4502, S2092 y S5804 en la versión vulnerable y ninguna en los archivos corregidos que se abrieron.

### 16. IA y revisión humana (1 min)

La IA genera código que funciona y puede no comprobar el dueño. Las herramientas verifican lo repetible. Las personas deciden los permisos y aceptan o rechazan los hallazgos. Es una **propuesta**, no algo medido en el proyecto.

### 17. Conclusiones (1 min)

1. Sesión no es permiso.
2. Una sola técnica no basta.
3. El control de acceso se define desde el análisis y vive en el servidor.

## Preguntas probables

| Pregunta | Respuesta corta |
|---|---|
| ¿Por qué 404 y no 403 en una cuenta ajena? | Para no confirmar que la cuenta existe (control seguro de errores) |
| Si usan consultas con parámetros, ¿por qué es vulnerable? | Los parámetros evitan la inyección SQL, no comprueban el dueño |
| ¿Basta un identificador aleatorio? | No: puede filtrarse; hace falta verificar el permiso |
| ¿Por qué SonarQube no detecta el SSRF ni el path traversal? | Necesitan análisis de flujo de datos, que la edición Community no incluye |
| ¿Y la recomendación de Sonar para la cookie? | `setSecure(true)` no impide editarla; se eliminó la cookie |
| ¿Las contraseñas están en texto plano? | No, se guardan con BCrypt |
| ¿Por qué el banco llama a `/lab-api`? | El servidor web reenvía a la API y el navegador ve un solo origen |
| ¿Qué harían en un sistema real? | HTTPS, segundo factor, alertas, registros protegidos, DAST y los permisos definidos desde el análisis |

## Antes de presentar

- Levantar el laboratorio: `infisical run --env=dev -- docker compose up -d --wait`.
- Ensayar la demostración completa una vez.
- Cerrar correos y chats antes de compartir pantalla.
- Repartir las diapositivas entre los integrantes.
- Si la demostración falla, usar las diapositivas 13 y 14.
