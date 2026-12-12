---
title: A10:2025 Mishandling of Exceptional Conditions
description: Manejo incorrecto de condiciones excepcionales.
sidebar:
  order: 10
---

**Categoría nueva en 2025.** Ocurre cuando la aplicación no controla bien los errores, las excepciones o los límites de recursos y deja el sistema en un estado inseguro, por ejemplo concediendo acceso tras un error de autorización o revelando detalles internos.

## Métricas 2025

| CWEs | Incidencia máx. / prom. | Cobertura máx. / prom. | Explotación / impacto | Ocurrencias | CVEs |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 24 | 20.67 % / 2.95 % | 100.00 % / 37.95 % | 7.11 / 3.81 | 769,581 | 3,416 |

## CWEs incluidas

- `CWE-209`: mensajes de error con información sensible.
- `CWE-636`: no fallar de forma segura (*fail-open*).
- `CWE-755`: manejo impropio de condiciones excepcionales.

## ¿Soy vulnerable?

- Los mensajes de error muestran trazas de pila (*stack traces*), consultas o rutas internas.
- Un fallo de autenticación o autorización deja la sesión abierta.
- Peticiones sin límite agotan los recursos del servidor.
- Hay bloques `catch` vacíos o el código sigue ejecutándose tras un error.
- No se prueba el comportamiento ante fallos de dependencias externas.

## ¿Cómo prevenirlo?

- Definir un estado seguro por defecto: ante la duda, denegar (*fail-closed*).
- Mostrar mensajes genéricos al usuario y registrar el detalle técnico solo en el servidor.
- Manejar cada excepción de forma explícita, con acciones concretas.
- Usar transacciones con reversión (*rollback*) para evitar operaciones a medias.
- Probar de forma automatizada los escenarios de error y los fallos de dependencias.

## Escenario de ataque

`CVE-2025-47813` (Wing FTP Server < 7.4.4): al enviar una cookie `UID` excesivamente larga a `loginok.html`, el servidor responde con un error que expone la ruta completa de instalación de la aplicación. *Solución:* actualizar a la versión 7.4.4 o superior.

## Relación con otros temas

Capítulo **V16 Security Logging and Error Handling** de ASVS (sección `V16.5`) y el principio de [control seguro de errores](../../fundamentals/secure-design-principles/).

## Según la ficha oficial de OWASP

**Medidas adicionales de la ficha oficial:**

- Planificar las excepciones y capturarlas donde ocurren.
- Añadir un manejador global de excepciones como red de seguridad.
- Revertir las transacciones y fallar de forma cerrada (*fail closed*).
- Aplicar límites de tasa y cuotas de recursos.
- Incluir el manejo de excepciones en el modelado de amenazas y en las pruebas.

**Para profundizar:**

- Ficha oficial: <https://top10.owasp.org/2025/A10_2025-Mishandling_of_Exceptional_Conditions/>
- Capítulo ASVS: V16 Security Logging and Error Handling (V16.5, manejo de errores)
- OWASP Cheat Sheets: [Error Handling](https://cheatsheetseries.owasp.org/cheatsheets/Error_Handling_Cheat_Sheet.html), [Logging](https://cheatsheetseries.owasp.org/cheatsheets/Logging_Cheat_Sheet.html)

<details>
<summary>Lista completa de las 24 CWE mapeadas</summary>

- [CWE-209](https://cwe.mitre.org/data/definitions/209.html): Generation of Error Message Containing Sensitive Information
- [CWE-215](https://cwe.mitre.org/data/definitions/215.html): Insertion of Sensitive Information Into Debugging Code
- [CWE-234](https://cwe.mitre.org/data/definitions/234.html): Failure to Handle Missing Parameter
- [CWE-235](https://cwe.mitre.org/data/definitions/235.html): Improper Handling of Extra Parameters
- [CWE-248](https://cwe.mitre.org/data/definitions/248.html): Uncaught Exception
- [CWE-252](https://cwe.mitre.org/data/definitions/252.html): Unchecked Return Value
- [CWE-274](https://cwe.mitre.org/data/definitions/274.html): Improper Handling of Insufficient Privileges
- [CWE-280](https://cwe.mitre.org/data/definitions/280.html): Improper Handling of Insufficient Permissions or Privileges
- [CWE-369](https://cwe.mitre.org/data/definitions/369.html): Divide By Zero
- [CWE-390](https://cwe.mitre.org/data/definitions/390.html): Detection of Error Condition Without Action
- [CWE-391](https://cwe.mitre.org/data/definitions/391.html): Unchecked Error Condition
- [CWE-394](https://cwe.mitre.org/data/definitions/394.html): Unexpected Status Code or Return Value
- [CWE-396](https://cwe.mitre.org/data/definitions/396.html): Declaration of Catch for Generic Exception
- [CWE-397](https://cwe.mitre.org/data/definitions/397.html): Declaration of Throws for Generic Exception
- [CWE-460](https://cwe.mitre.org/data/definitions/460.html): Improper Cleanup on Thrown Exception
- [CWE-476](https://cwe.mitre.org/data/definitions/476.html): NULL Pointer Dereference
- [CWE-478](https://cwe.mitre.org/data/definitions/478.html): Missing Default Case in Multiple Condition Expression
- [CWE-484](https://cwe.mitre.org/data/definitions/484.html): Omitted Break Statement in Switch
- [CWE-550](https://cwe.mitre.org/data/definitions/550.html): Server-generated Error Message Containing Sensitive Information
- [CWE-636](https://cwe.mitre.org/data/definitions/636.html): Not Failing Securely ('Failing Open')
- [CWE-703](https://cwe.mitre.org/data/definitions/703.html): Improper Check or Handling of Exceptional Conditions
- [CWE-754](https://cwe.mitre.org/data/definitions/754.html): Improper Check for Unusual or Exceptional Conditions
- [CWE-755](https://cwe.mitre.org/data/definitions/755.html): Improper Handling of Exceptional Conditions
- [CWE-756](https://cwe.mitre.org/data/definitions/756.html): Missing Custom Error Page

Fuente: [OWASP Top 10:2025](https://top10.owasp.org/2025/A10_2025-Mishandling_of_Exceptional_Conditions/).

</details>
