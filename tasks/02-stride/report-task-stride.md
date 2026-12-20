# Tarea 2: Modelado de amenazas STRIDE

**Asignatura:** Diseño y Desarrollo de Software Seguro · **Docente:** Ing. Lilian Benavides, MSc. · **Estudiante:** Jordan Murillo

## 1. Requerimiento

La tarea pide modelar con STRIDE las amenazas del inicio de sesión y la recuperación de contraseña en una aplicación web de gestión de pedidos. Cada amenaza se asigna a un flujo (F1 a F4) y recibe un nivel de riesgo; luego se priorizan dos y se relacionan las contramedidas con ASVS 5.0.

Los activos a proteger son las credenciales de usuario, las sesiones activas, los datos de pedidos y la base de datos PostgreSQL.

## 2. Pasos realizados

1. Identifiqué en el enunciado los componentes, sus zonas de confianza y los flujos de datos.
2. Marqué los límites de confianza y los flujos que los cruzan.
3. Revisé las seis categorías STRIDE sobre los flujos F1 a F4.
4. Valoré cada amenaza según su probabilidad (qué tan fácil es el ataque) y su impacto (cuánto daña a los activos).
5. Prioricé las dos de mayor riesgo y vinculé cada contramedida con ASVS 5.0.

El análisis es de diseño y parte solo del enunciado: no probé ninguna implementación.

## 3. Componentes, flujos y límites de confianza

```mermaid
flowchart TB
    subgraph NC[Zona no confiable]
        B[Navegador del usuario]
    end
    subgraph C[Zona confiable]
        API[API REST de autenticación]
        DB[(PostgreSQL)]
    end
    M[Servicio de correo]
    B -- "F1: correo y contraseña" --> API
    API -- "F2: validar credenciales" --> DB
    API -- "F3: token de sesión" --> B
    B -- "F4: pide recuperar" --> API
    API -- "F4: enlace" --> M
    M -- "F4: correo con enlace" --> B
```

- La línea 1 separa el navegador de la API y la cruzan F1, F3 y F4. La API valida todo lo que llega del navegador.
- La línea 2 separa la API de la base de datos y la cruza F2. La base solo acepta conexiones de la API.
- El enunciado no asigna zona al servicio de correo. Lo trato como externo, así que el enlace de recuperación puede quedar expuesto donde la aplicación no tiene control.

## 4. Tabla de amenazas

| Categoría | Flujo y componente | Descripción | Objetivo de la amenaza | Nivel de riesgo | Técnicas de ataque | Contramedidas (ASVS 5.0) |
|---|---|---|---|---|---|---|
| **Suplantación de identidad** (Spoofing) | F1 · API REST de autenticación | Un atacante inicia sesión como otro usuario | Credenciales y datos de pedidos | **Alto · Prioridad 2:** es fácil de automatizar y entrega la cuenta completa | *Credential stuffing*, fuerza bruta, *phishing* | Límite de intentos sin bloquear a la víctima (6.1.1, 6.3.1) y segundo factor (6.3.3) |
| **Manipulación de datos** (Tampering) | F2 · Base de datos PostgreSQL | Un dato enviado en el formulario altera la consulta que valida las credenciales | Base de datos y credenciales | **Medio:** el impacto es alto, pero es poco probable si se usan consultas parametrizadas | Inyección SQL | Consultas parametrizadas u ORM (1.2.4) y cuenta de base de datos con privilegios mínimos (13.2.2) |
| **Repudio** (Repudiation) | F4 · API REST de autenticación | Un usuario niega haber pedido el cambio de contraseña | Trazabilidad de las acciones | **Medio:** no compromete cuentas por sí solo, pero impide investigar un incidente | Negar la acción aprovechando que no hay registro o que se puede alterar | Registrar intentos exitosos y fallidos (16.3.1) y proteger los registros (16.4) |
| **Revelación de información** (Information disclosure) | F4 · Servicio de correo | El enlace de recuperación se filtra o se adivina | Credenciales y sesiones activas | **Alto · Prioridad 1:** quien tenga el enlace cambia la contraseña y toma la cuenta | Acceso al buzón, interceptación, token predecible o reutilizado | Token aleatorio (6.5.3), de un solo uso (6.5.1) y con vigencia máxima de 10 minutos (6.5.5), enviado sobre TLS (12); el restablecimiento no omite el segundo factor (6.4.3) |
| **Denegación de servicios** (Denial of service) | F4 · API REST de autenticación | Miles de solicitudes de recuperación saturan la API y, con ella, el envío de correo | Disponibilidad del inicio de sesión y de la recuperación | **Medio:** es fácil de ejecutar, pero el daño es temporal | Peticiones automatizadas, *email bombing* | Límite de peticiones y controles contra automatización (2.4.1) |
| **Elevación de privilegios** (Elevation of privilege) | F3 · Navegador del usuario | El usuario altera el token para obtener otro rol o usar la sesión de otro | Sesiones activas y datos de pedidos | **Medio:** el impacto es alto, pero exige que el token no se valide o sea robado | Editar un token sin firma, algoritmo `None`, robo de la cookie | Validar la firma del token (9.1.1, 9.1.2) o usar sesión en el servidor (7.2.1); cookie `Secure` y `HttpOnly` (3.3.1, 3.3.4) |

Las seis categorías aplican a este módulo, por lo que ninguna queda como «No aplica».

El enunciado no dice cómo es el token de F3. Si es autocontenido (JWT) se aplican los requisitos 9.1; si es de referencia, los 7.2.

## 5. Priorización

La primera prioridad es la revelación de información en F4, porque quien consiga el enlace de recuperación puede tomar la cuenta sin saber la contraseña, y ese enlace viaja por un correo que la aplicación no controla.

La segunda es la suplantación de identidad en F1: el inicio de sesión está abierto a cualquiera, el ataque se automatiza con contraseñas filtradas y un acceso logrado parece legítimo mientras expone los pedidos.

## 6. Relación con ASVS 5.0

Para la amenaza de mayor prioridad propongo un token de recuperación de un solo uso. Ese control pertenece al capítulo **V6 Authentication**, control **6.5.1**.

| Capítulo de ASVS 5.0 | Controles usados |
|---|---|
| V1 Codificación y saneamiento | 1.2.4 |
| V2 Validación y lógica de negocio | 2.4.1 |
| V3 Seguridad del frontend web | 3.3.1, 3.3.4 |
| V6 Autenticación | 6.1.1, 6.3.1, 6.3.3, 6.3.8, 6.4.3, 6.5.1, 6.5.3, 6.5.5 |
| V7 Gestión de sesiones | 7.2.1 |
| V9 Tokens autocontenidos | 9.1.1, 9.1.2 |
| V12 Comunicación segura | Capítulo completo para TLS |
| V13 Configuración | 13.2.2 |
| V16 Registro y manejo de errores | 16.3.1, 16.4 |

## 7. Conclusiones

- Las dos amenazas altas, en F1 y F4, terminan con otra persona dentro de la cuenta. Por eso la recuperación de contraseña necesita la misma protección que el inicio de sesión: una contraseña fuerte no ayuda si el enlace para cambiarla es débil.
- F1, F3 y F4 intercambian datos con una zona no confiable y reúnen cinco de las seis amenazas. La sexta, la manipulación de datos en F2, ocurre detrás de la API, así que su riesgo depende de cómo la API construya las consultas.
- Un solo control no cubre el módulo: las consultas parametrizadas frenan la inyección en F2, pero no impiden que alguien use un enlace de recuperación filtrado en F4 ni pruebe contraseñas en F1. Por eso hacen falta controles en los tres puntos.

## 8. Recomendaciones

1. Empezar por el token de recuperación (aleatorio, de un solo uso y de vigencia corta). Atiende la primera prioridad y es un cambio acotado.
2. Limitar los intentos en F1 y F4 y añadir un segundo factor. El límite frena tanto la suplantación como la denegación de servicios, pero no debería bloquear la cuenta sin más, porque un atacante podría usarlo para dejar fuera a la víctima.
3. Responder igual exista o no el correo, en el inicio de sesión y en la recuperación (6.3.8), para que nadie pueda averiguar qué usuarios están registrados.
4. Registrar desde el diseño los eventos de autenticación. Sin esos registros no se puede detectar un ataque ni responder a un repudio.
5. Repetir el modelado cuando cambie el flujo. Un inicio de sesión con un proveedor externo, por ejemplo, traería componentes y límites nuevos.
