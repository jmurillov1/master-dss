# Tarea CIS: bloqueo de cuentas con PAM

Pasos para aplicar en Ubuntu 20.04 la recomendación CIS ante intentos fallidos de inicio de sesión, y otra recomendación para PAM.

## Archivos

| Documento | Enlace |
| --- | --- |
| Informe (para entregar, según rúbrica) | [MD](report-task-cis.md) · [Word](DSS_Tarea01_Grupo01.docx) · [PDF](DSS_Tarea01_Grupo01.pdf) |
| Respuestas (detalle técnico completo) | [MD](answers-cis-ubuntu20.04.md) |
| Laboratorio en Docker | [Carpeta](lab) |
| Capturas | [Carpeta](screenshots) |

## Enunciado

Diapositiva "Tarea 1: Implementación de CIS Benchmarks". Preguntas:

1. ¿Cuáles son los pasos para aplicar la recomendación CIS para múltiples intentos fallidos de inicio de sesión en Ubuntu Linux? Indique la versión de CIS Benchmark utilizada y la recomendación específica para Ubuntu Linux 20.04.
2. ¿Qué otra recomendación usted sugeriría implementar al PAM (Pluggable Authentication Modules)?

## Resumen del informe

Se revisaron las versiones v2.0.1 y v3.0.0 del benchmark CIS Ubuntu Linux 20.04 LTS, y se eligió la v3.0.0, la más reciente, como fuente de la información y respaldo. El bloqueo se aplica con `pam_faillock` (controles 5.3.2.2 y 5.3.3.1.1 a 5.3.3.1.3).

En un contenedor de laboratorio, tras alcanzar el límite se rechaza incluso la contraseña correcta, y las cuatro auditorías pasan de FAIL a PASS con `pam-auth-update`.

Como segunda recomendación se propone `pam_pwquality` y `pam_pwhistory`: mínimo de 14 caracteres e historial de 24 contraseñas.

## Infografía

![Infografía de tarea cis](infographic.png)

## Diagramas por pregunta

### 1. ¿Cómo se aplica el bloqueo?

```mermaid
flowchart LR
    R["Respaldar"] --> A["Auditar"]
    A --> C["Configurar faillock.conf"]
    C --> M["Activar con pam-auth-update"]
    M --> P["Probar acceso y bloqueo"]
```

Un error en PAM puede impedir todo inicio de sesión, por eso se respalda y se prueba desde otra terminal.

### ¿Qué pasa en cada intento de acceso?

```mermaid
flowchart TD
    I["Intento de acceso"] --> B{"¿Cuenta bloqueada?"}
    B -- Sí --> X["Rechazado"]
    B -- No --> K{"¿Clave correcta?"}
    K -- Sí --> OK["Acceso y contador en cero"]
    K -- No --> F["Se registra el fallo"]
    F --> N{"¿Llegó a 5?"}
    N -- Sí --> BL["Bloqueo de 900 s"]
```

El bloqueo temporal frena la fuerza bruta sin depender siempre de un administrador.

### 2. ¿Qué otra recomendación se propone?

```mermaid
flowchart LR
    N["Nueva contraseña"] --> Q{"¿Cumple la calidad?"}
    Q -- No --> X["Rechazada"]
    Q -- Sí --> H{"¿Está en el historial?"}
    H -- Sí --> X
    H -- No --> OK["Aceptada"]
```

Cubre lo que el bloqueo no evita, como adivinar una contraseña débil en los primeros intentos.

## Conclusión

El bloqueo limita los intentos en línea. La calidad, el historial y MFA cubren los demás ataques.

## Notas

El procedimiento de la v2.0.1 (`pam_tally2`), el bloqueo de root y el desbloqueo automático no se probaron.
