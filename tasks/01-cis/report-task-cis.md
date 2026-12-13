# Informe: recomendación CIS para bloqueo de cuentas con PAM (Ubuntu 20.04)

Asignatura: Diseño y Desarrollo de Software Seguro, Maestría en Software UPS
Tarea: CIS Ubuntu Linux 20.04 LTS Benchmark, múltiples intentos fallidos de inicio de sesión
Repositorio: [github.com/jmurillov1/master-dss/tasks/01-cis](https://github.com/jmurillov1/master-dss/tree/main/tasks/01-cis)

## 1. Entendimiento y descripción de los pasos realizados

### 1.1 Requerimiento

La tarea pide (1) los pasos para aplicar la recomendación CIS ante múltiples intentos fallidos de inicio de sesión en Ubuntu 20.04, con la versión del benchmark y la recomendación específica, y (2) otra recomendación para PAM (Pluggable Authentication Modules).

El riesgo es la fuerza bruta y el *password spraying*: sin límite de intentos, un atacante puede probar contraseñas indefinidamente. El benchmark lo corrige con el módulo `pam_faillock`, que cuenta los fallos consecutivos y bloquea la cuenta durante un tiempo.

### 1.2 Cómo se llegó al PDF del benchmark

El benchmark lo publica CIS (Center for Internet Security). El acceso completo, con historial de versiones, requiere una cuenta en CIS Workbench.

<p align="center">
  <img src="screenshots/01-cis-workbench-search.png" alt="Captura 1: CIS Workbench, búsqueda de 20.04" width="700">
  <br>
  <em>Captura 1: <a href="https://workbench.cisecurity.org/benchmarks">CIS Workbench</a>, búsqueda de "20.04". Se ve la v3.0.0 ("Final Update").</em>
</p>

<p align="center">
  <img src="screenshots/02-cis-report-online.png" alt="Captura 2: benchmark v3.0.0 abierto en línea" width="700">
  <br>
  <em>Captura 2: la v3.0.0 abierta en el visor web.</em>
</p>

<p align="center">
  <img src="screenshots/03-cis-report-menu-section.png" alt="Captura 3: menú lateral del reporte en línea, apartado 5.3" width="700">
  <br>
  <em>Captura 3: el menú lateral lleva al apartado 5.3 (PAM).</em>
</p>

<p align="center">
  <img src="screenshots/04-cis-workbench-download.png" alt="Captura 4: descarga del PDF v3.0.0" width="700">
  <br>
  <em>Captura 4: descarga del PDF de la v3.0.0.</em>
</p>

### 1.3 Navegación dentro del PDF

El PDF `CIS_Ubuntu_Linux_20.04_LTS_Benchmark_v3.0.0.pdf` tiene más de 1000 páginas; la recomendación se ubica por el índice.

<p align="center">
  <img src="screenshots/05-pdf-table-of-contents.png" alt="Captura 5: tabla de contenido del PDF, sección 5.3" width="700">
  <br>
  <em>Captura 5: tabla de contenido del PDF, sección 5.3 (PAM), con los controles 5.3.2.2 y 5.3.3.1.x resaltados.</em>
</p>

<p align="center">
  <img src="screenshots/06-recommendation-5.3.2.2.png" alt="Captura 6: control 5.3.2.2 en el PDF" width="700">
  <br>
  <em>Captura 6: control 5.3.2.2 <em>Ensure pam_faillock module is enabled</em> (página 572 del documento, 573 del PDF), con descripción, racional y remediación.</em>
</p>

Los valores de los controles 5.3.3.1.1 a 5.3.3.1.3 (`deny`, `unlock_time`, `root_unlock_time`) y el *Change History* se citan en texto en la sección 1.4, sin captura aparte.

### 1.4 Versión del benchmark y recomendación específica

Se revisaron la v2.0.1 y la v3.0.0 del benchmark CIS Ubuntu Linux 20.04 LTS. Para sacar la información y el respaldo de la tarea se eligió la **v3.0.0** (31-03-2025). Es la actualización final del benchmark para Ubuntu 20.04, reemplaza el control 4.4.2 por cuatro controles que se auditan por separado y usa `pam_faillock` en lugar de `pam_tally2`, un módulo que Linux-PAM retiró en la versión 1.5.0.

| Aspecto | v2.0.1 | v3.0.0 |
| --- | --- | --- |
| Recomendación | 4.4.2 *Ensure lockout for failed password attempts is configured* | 5.3.2.2 *Ensure pam_faillock module is enabled* (L1)<br>5.3.3.1.1 *Ensure password failed attempts lockout is configured* (L1)<br>5.3.3.1.2 *Ensure password unlock time is configured* (L1)<br>5.3.3.1.3 *Ensure password failed attempts lockout includes root account* (L2) |
| Módulo | `pam_tally2` | `pam_faillock` |
| `deny` | 5 o menos | 5 o menos (por defecto: 3) |
| `unlock_time` | Sin valor exigido (el ejemplo usa 900) | 0 (nunca) o 900 s o más (por defecto: 600) |
| root | No lo contempla | `even_deny_root` y/o `root_unlock_time`; si se define, 60 s o más |
| Activación | Edición manual de `common-auth` y `common-account` | Perfiles de `pam-auth-update` |

Todas son de evaluación automatizada. El apéndice *Change History* de la v3.0.0 confirma que el control 4.4.2 de la v2.0.1 se dividió en estos cuatro. La diferencia principal es el módulo: la v2.0.1 usa `pam_tally2` y la v3.0.0, `pam_faillock`. El laboratorio aplica la v3.0.0; el procedimiento con `pam_tally2` no se probó.


### 1.5 Pasos de aplicación

1. **Preparación.** Respaldar `/etc/pam.d` y `/etc/security` y mantener una sesión root abierta en otra terminal: un error de sintaxis en PAM puede impedir iniciar sesión.
2. **Auditoría inicial.** Se comprueban los cuatro controles con comprobaciones basadas en las auditorías del benchmark (`lab/audit-cis-v3.sh`). En una imagen limpia de Ubuntu 20.04.6 ninguno pasa.
3. **Parámetros** en `/etc/security/faillock.conf`: `deny = 5`, `unlock_time = 900`, `fail_interval = 900`, `even_deny_root`, `root_unlock_time = 60`.
4. **Activación** con `pam-auth-update --enable faillock` y `pam-auth-update --enable faillock_notify`, el método que exige la v3.0.0 (el sistema ordena las líneas de PAM).
5. **Verificación y administración:** `faillock --user <usuario>` muestra los fallos y `faillock --user <usuario> --reset` desbloquea.

El detalle completo, con los archivos exactos y el método alternativo de edición manual, está en [`answers-cis-ubuntu20.04.md`](answers-cis-ubuntu20.04.md), secciones 3 y 4.

### 1.6 Prueba de la aplicación

Se probó en un contenedor Docker con Ubuntu 20.04.6 y `pamtester` (carpeta [`lab/`](lab)).

| Prueba | Resultado |
| --- | --- |
| Contraseña correcta antes de fallar | Acceso concedido |
| 5 fallos consecutivos | Se registran; al quinto, la cuenta queda bloqueada |
| Contraseña **correcta** tras el quinto fallo | Rechazada: *locked due to 5 failed logins (15 minutes left)* |
| Contraseña correcta tras `faillock --reset` | Acceso concedido |

| Control (v3.0.0) | Antes | Después |
| --- | --- | --- |
| 5.3.2.2 | FAIL | PASS |
| 5.3.3.1.1 | FAIL | PASS |
| 5.3.3.1.2 | FAIL | PASS |
| 5.3.3.1.3 | FAIL | PASS |

Una primera versión de la edición manual (método alternativo) tenía una línea mal escrita que bloqueaba incluso la contraseña correcta. La evidencia está en `lab/evidence/error-wrong-jump.txt`; se corrigió antes de dar por buena la configuración.

`even_deny_root` y `root_unlock_time` se configuraron, pero la prueba de bloqueo se hizo con una cuenta de usuario normal; el bloqueo de root no se probó.

### 1.7 Segunda recomendación para PAM: calidad e historial de contraseñas

`pam_faillock` solo limita los intentos en línea. No impide acertar una contraseña débil en los primeros intentos ni protege si se obtiene `/etc/shadow` y se atacan los hashes fuera de línea. Por eso se propone `pam_pwquality` (longitud mínima, complejidad, repeticiones) y `pam_pwhistory` (no reutilizar las últimas contraseñas), también de la sección 5.3 de la v3.0.0.

| Cambio de contraseña probado | Resultado |
| --- | --- |
| `abc123` | Rechazada: menos de 14 caracteres |
| Frase nueva y larga | Aceptada |
| Reutilizar la contraseña anterior | Rechazada: *Password has been already used* |

La configuración (`pwquality.conf`, perfil `pwhistory` de `pam-auth-update`) está en `answers-cis-ubuntu20.04.md`, sección 5.

## 2. Conclusión y recomendación

Ubuntu 20.04 no trae protección contra intentos repetidos de inicio de sesión: las cuatro auditorías de la v3.0.0 fallan en una instalación limpia. La recomendación 5.3.2.2, con los controles 5.3.3.1.1 a 5.3.3.1.3, lo corrige activando `pam_faillock` con `pam-auth-update`. En el laboratorio, tras cinco fallos ni la contraseña correcta se acepta hasta que pasa el tiempo de bloqueo o se ejecuta `faillock --reset`.

Recomendaciones:

1. Aplicar el bloqueo con `pam-auth-update` y no a mano: la edición manual es más propensa a errores (sección 1.6) y puede dejar el servidor sin acceso.
2. Usar bloqueo temporal (`unlock_time = 900`). Uno permanente permitiría a un atacante bloquear cuentas legítimas a propósito (denegación de servicio).
3. Complementar con `pam_pwquality` y `pam_pwhistory`, que cubren la calidad y la reutilización de contraseñas.
4. Antes de activar `even_deny_root` en producción, dejar otra vía de acceso (otra cuenta con `sudo` o consola física o de la nube), porque un bloqueo por error dejaría sin acceso al administrador.
5. Probar primero en un entorno aislado, con respaldo y una sesión root en paralelo, verificando el bloqueo y también que el acceso legítimo siga funcionando.

## Referencias

- CIS Ubuntu Linux 20.04 LTS Benchmark v3.0.0, 31-03-2025 (sección 5.3 y *Appendix: Change History*)
- CIS Ubuntu Linux 20.04 LTS Benchmark v2.0.1 (control 4.4.2, pp. 566-568)
- Linux-PAM 1.5.0, anuncio de la versión (noviembre de 2020): <https://listman.redhat.com/archives/pam-list/2020-November/002980.html>
- [`answers-cis-ubuntu20.04.md`](answers-cis-ubuntu20.04.md): detalle técnico de cada paso y archivo de configuración
- [`lab/`](lab): laboratorio Docker de las pruebas, con evidencias en `lab/evidence/`
