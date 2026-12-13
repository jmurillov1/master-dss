# CIS Ubuntu Linux 20.04 LTS: múltiples intentos fallidos de inicio de sesión

Repositorio: [github.com/jmurillov1/master-dss/tasks/01-cis](https://github.com/jmurillov1/master-dss/tree/main/tasks/01-cis)

## Infografía

![Infografía resumen](infographic.png)

## 1. Requerimiento

Se pide:

1. Los pasos para aplicar la recomendación CIS ante múltiples intentos fallidos de inicio de sesión en Ubuntu 20.04, indicando la versión del benchmark y la recomendación específica.
2. Otra recomendación a implementar en PAM (Pluggable Authentication Modules).

El riesgo que se trata es la fuerza bruta y el *password spraying*: sin un límite, un atacante puede probar contraseñas contra una cuenta de forma indefinida. La contramedida es el módulo `pam_faillock`, que cuenta los fallos y bloquea temporalmente la cuenta.

## 2. Versión del benchmark y recomendación específica

Se analizaron **CIS Ubuntu Linux 20.04 LTS Benchmark v2.0.1 y v3.0.0**. Para sacar la información y el respaldo de la tarea se eligió la **v3.0.0** (31-03-2025). Es la actualización final del benchmark para Ubuntu 20.04, reemplaza el control 4.4.2 por cuatro controles que se auditan por separado y usa `pam_faillock` en lugar de `pam_tally2`, un módulo que Linux-PAM retiró en la versión 1.5.0.

| Aspecto | v2.0.1 | v3.0.0 |
|---|---|---|
| Recomendación | 4.4.2 *Ensure lockout for failed password attempts is configured* | 5.3.2.2 *Ensure pam_faillock module is enabled* (L1)<br>5.3.3.1.1 *Ensure password failed attempts lockout is configured* (L1)<br>5.3.3.1.2 *Ensure password unlock time is configured* (L1)<br>5.3.3.1.3 *Ensure password failed attempts lockout includes root account* (L2) |
| Módulo | `pam_tally2` | `pam_faillock` |
| `deny` | 5 o menos | 5 o menos (por defecto: 3) |
| `unlock_time` | Sin valor exigido (el ejemplo usa 900) | 0 (nunca) o 900 s o más (por defecto: 600) |
| root | No lo contempla | `even_deny_root` y/o `root_unlock_time`; si se define, 60 s o más |
| Activación | Edición manual de `common-auth` y `common-account` | Perfiles de `pam-auth-update` |

Todas son de evaluación automatizada (*Automated*). L1 y L2 indican el nivel de perfil, tanto en servidor como en estación de trabajo.

**Cambio entre versiones.** El historial de cambios de la v3.0.0 indica que la 4.4.2 de la v2.0.1 se eliminó y se sustituyó por controles nuevos y separados bajo 5.3. De igual modo se eliminaron la 4.4.1 (requisitos de creación de contraseñas) y la 4.4.3 (reutilización).

> **Alcance de la verificación.** Los datos de la v2.0.1 se tomaron del control 4.4.2 de su PDF (pp. 566-568) y los de la v3.0.0, de su propio PDF. El procedimiento de la v2.0.1, con `pam_tally2`, no se probó.

## 3. Pasos de aplicación

### Paso 0. Preparación

```bash
sudo -i                                    # mantener esta sesión root abierta hasta terminar
cp -a /etc/pam.d /root/pam.d.bak
cp -a /etc/security /root/security.bak
ls /usr/lib/x86_64-linux-gnu/security/pam_faillock.so
```

Un error en PAM puede impedir todo inicio de sesión. Por eso se respalda, se prueba desde una segunda terminal y no se cierra la sesión root.

### Paso 1. Auditoría del estado inicial (v3.0.0)

```bash
grep -P -- '\bpam_faillock\.so\b' /etc/pam.d/common-{auth,account}                   # 5.3.2.2
grep -Pi -- '^\h*deny\h*=\h*[1-5]\b' /etc/security/faillock.conf                       # 5.3.3.1.1
grep -Pi -- '^\h*unlock_time\h*=\h*(0|9[0-9][0-9]|[1-9][0-9]{3,})\b' /etc/security/faillock.conf   # 5.3.3.1.2
grep -Pi -- '^\h*(even_deny_root|root_unlock_time\h*=\h*\d+)\b' /etc/security/faillock.conf          # 5.3.3.1.3
```

En una imagen limpia de Ubuntu 20.04.6 ningún comando devuelve nada: **el sistema no cumple la recomendación por defecto**.

### Paso 2. Definir los parámetros en `/etc/security/faillock.conf`

```ini
deny = 5
unlock_time = 900
fail_interval = 900
even_deny_root
root_unlock_time = 60
```

| Parámetro | Función |
|---|---|
| `deny` | Fallos permitidos antes de bloquear |
| `unlock_time` | Segundos que dura el bloqueo |
| `fail_interval` | Ventana en la que se acumulan los fallos |
| `even_deny_root` | Aplica el bloqueo también a root |
| `root_unlock_time` | Duración del bloqueo para root |

`fail_interval` no es un control del benchmark; se fija como complemento. La v3.0.0 pide además que `deny`, `unlock_time`, `even_deny_root` y `root_unlock_time` no se sobrescriban como argumentos de `pam_faillock.so` en `/usr/share/pam-configs/`:

```bash
grep -Pl -- '\bpam_faillock\.so\h+([^#\n\r]+\h+)?(deny|unlock_time|even_deny_root|root_unlock_time)' /usr/share/pam-configs/*
```

### Paso 3. Activar el módulo

Se elige **uno** de los dos métodos. No deben mezclarse.

#### Método A (v3.0.0): `pam-auth-update`

Crear `/usr/share/pam-configs/faillock`:

```
Name: Enable pam_faillock to deny access
Default: yes
Priority: 0
Auth-Type: Primary
Auth:
	[default=die]	pam_faillock.so authfail
```

Crear `/usr/share/pam-configs/faillock_notify`:

```
Name: Notify of failed login attempts and reset count upon success
Default: yes
Priority: 1024
Auth-Type: Primary
Auth:
	requisite	pam_faillock.so preauth
Account-Type: Primary
Account:
	required	pam_faillock.so
```

Activar:

```bash
pam-auth-update --enable faillock
pam-auth-update --enable faillock_notify
```

#### Método B (alternativo): edición manual

No es la remediación de la v3.0.0. Se incluye como comparación y se probó con `deny = 4` y `unlock_time = 600`.

`/etc/pam.d/common-auth`, respetando este orden:

```
auth    required                    pam_faillock.so preauth
auth    [success=1 default=ignore]  pam_unix.so nullok
auth    [default=die]               pam_faillock.so authfail
auth    sufficient                  pam_faillock.so authsucc
auth    requisite                   pam_deny.so
auth    required                    pam_permit.so
```

`/etc/pam.d/common-account`, antes de la línea de `pam_unix.so`:

```
account required                    pam_faillock.so
```

La línea `preauth` rechaza una cuenta ya bloqueada, `authfail` registra el fallo y `authsucc` limpia el contador cuando la clave es correcta. Con `success=1`, una clave correcta salta solo la línea `authfail`.

El `nullok` se conserva aquí porque viene por defecto, pero la v3.0.0 pide quitarlo (5.3.3.4.1).

### Paso 4. Verificar y administrar

```bash
faillock --user <usuario>           # ver fallos registrados
faillock --user <usuario> --reset   # desbloquear
```

Para accesos por SSH, comprobar además que `UsePAM yes` está activo en `sshd_config`.

## 4. Pruebas en Docker

Se probó en un contenedor `ubuntu:20.04` (20.04.6, `libpam-modules` 1.3.1-5ubuntu4.7) con `pamtester` y un usuario de prueba. Los archivos están en `lab/`.

```bash
cd lab
docker build -t cis-pam-lab .
docker run --rm cis-pam-lab bash -c '/lab/apply-pamauthupdate.sh && /lab/test-lockout.sh 5'
docker run --rm cis-pam-lab bash -c '/lab/apply-manual.sh && /lab/test-lockout.sh 4'
docker run --rm cis-pam-lab /lab/test-pwquality.sh
```

| Prueba | Método A (deny=5) | Método B (deny=4) |
|---|---|---|
| Clave correcta antes de fallar | Acceso | Acceso |
| Fallos consecutivos registrados | 5 | 4 |
| Clave **correcta** tras alcanzar el límite | Rechazada: *locked due to 5 failed logins (15 minutes left)* | Rechazada: *locked due to 4 failed logins (10 minutes left)* |
| Clave correcta tras `faillock --reset` | Acceso | Acceso |

**Error detectado durante las pruebas.** En una primera versión del método B se dejó `success=2` en `pam_unix.so`. El bloqueo parecía funcionar, pero la clave correcta saltaba `authfail` y `authsucc`, caía en `pam_deny.so` y **nadie podía autenticarse** (`lab/evidence/error-wrong-jump.txt`). Esto muestra que hay que probar siempre un acceso válido, además del bloqueo.

Límites de la prueba: se usó un servicio PAM de laboratorio, no SSH ni consola; no se probó el bloqueo de root ni la espera hasta el desbloqueo automático.

### Resultado de las auditorías CIS v3.0.0 (método A)

| Control | Antes | Después |
|---|---|---|
| 5.3.2.2 | FAIL | PASS |
| 5.3.3.1.1 | FAIL | PASS |
| 5.3.3.1.2 | FAIL | PASS |
| 5.3.3.1.3 | FAIL | PASS |

Se reproduce con `docker run --rm cis-pam-lab bash -c '/lab/audit-cis-v3.sh; /lab/apply-pamauthupdate.sh; /lab/audit-cis-v3.sh'` (salida en `lab/evidence/audit-cis-v3.txt`).

## 5. Otra recomendación para PAM: calidad e historial de contraseñas

Se propone implementar `pam_pwquality` y `pam_pwhistory` (v3.0.0: 5.3.2.3, 5.3.2.4, 5.3.3.2.x y 5.3.3.3.x).

| Control v3.0.0 | Exigencia |
|---|---|
| 5.3.3.2.1 | `difok` 2 o más |
| 5.3.3.2.2 | `minlen` 14 o más |
| 5.3.3.2.3 (manual) | Complejidad según la política local (`minclass` o créditos) |
| 5.3.3.2.4 | `maxrepeat` entre 1 y 3 |
| 5.3.3.2.5 | `maxsequence` entre 1 y 3 |
| 5.3.3.2.6 y 5.3.3.2.7 | `dictcheck` y `enforcing` distintos de 0 |
| 5.3.3.2.8 | `enforce_for_root` |
| 5.3.3.3.1 a 5.3.3.3.3 | `remember` 24 o más, `enforce_for_root` y `use_authtok` |
| 5.3.3.4.3 | Hash `sha512` en `pam_unix` |

En los pasos se usa `minclass = 4`, una elección propia más estricta que el ejemplo del benchmark (3 clases). El propio CIS advierte que una complejidad excesiva lleva a patrones predecibles.

### Pasos

1. Instalar: `apt install libpam-pwquality cracklib-runtime`
2. Configurar `/etc/security/pwquality.conf`:

```ini
minlen = 14
minclass = 4
difok = 2
maxrepeat = 3
maxsequence = 3
dictcheck = 1
enforcing = 1
enforce_for_root
```

3. Crear `/usr/share/pam-configs/pwhistory`:

```
Name: pwhistory password history checking
Default: yes
Priority: 1023
Password-Type: Primary
Password:
	requisite	pam_pwhistory.so remember=24 enforce_for_root use_authtok
```

4. Activar con `pam-auth-update --enable pwhistory` y confirmar que `pam_unix.so` usa `sha512` y `use_authtok`.

### Resultado de la prueba

| Cambio de contraseña | Resultado |
|---|---|
| `abc123` | Rechazada: menos de 14 caracteres |
| Frase robusta nueva | Aceptada |
| Segunda frase robusta | Aceptada |
| Reutilizar la anterior | Rechazada: *Password has been already used* |

Sin el paquete `cracklib-runtime` (instalación con `--no-install-recommends`), todas las contraseñas se rechazaban porque faltaba el diccionario.

### Justificación

El bloqueo limita los intentos **en línea**, pero no impide que se acierte una contraseña débil en los primeros intentos, ni protege si el atacante obtiene `/etc/shadow` y ataca los hashes **fuera de línea**. La longitud y la complejidad reducen la probabilidad de acierto, el historial evita volver a una clave ya expuesta y un hash robusto encarece el ataque fuera de línea.

Como mejora adicional, fuera del alcance probado, conviene añadir **MFA** en SSH (por ejemplo `pam_google_authenticator` o `pam_u2f`), porque una contraseña robada deja de ser suficiente.

## 6. Conclusiones y recomendaciones

1. **Aplicar el bloqueo con `pam_faillock`.** El sistema no lo trae activado y la prueba mostró que, una vez configurado, ni la contraseña correcta funciona tras alcanzar el límite.
2. **Preferir la v3.0.0 y `pam-auth-update`.** El sistema genera el orden y los saltos de PAM, lo que evita el tipo de error visto en la edición manual.
3. **Usar bloqueo temporal en vez de permanente, salvo que haya soporte para desbloquear.** Un atacante puede provocar el bloqueo de cuentas legítimas a propósito (denegación de servicio). `unlock_time = 900` frena la fuerza bruta sin depender siempre de un administrador.
4. **Evaluar el bloqueo de root.** Protege la cuenta más crítica, pero puede dejar sin acceso al administrador; conviene tener `sudo` con otra cuenta y acceso por consola.
5. **Complementar con calidad e historial de contraseñas y MFA.** Cubren ataques que el bloqueo no detiene.
6. **Probar antes de producción** en un entorno aislado, con respaldo y sesión root abierta, verificando tanto el rechazo como el acceso legítimo.

## 7. Referencias

- CIS Ubuntu Linux 20.04 LTS Benchmark v3.0.0, 31-03-2025 (secciones 5.3 y *Appendix: Change History*): <https://workbench.cisecurity.org/>
- CIS Ubuntu Linux 20.04 LTS Benchmark v2.0.1, control 4.4.2 (pp. 566-568).
- Linux-PAM 1.5.0, anuncio de la versión (noviembre de 2020): <https://listman.redhat.com/archives/pam-list/2020-November/002980.html>
- Páginas de manual: `man pam_faillock`, `man faillock.conf`, `man pam_pwquality`, `man pam_pwhistory`, `man pam-auth-update`
