---
title: A10:2025 Mishandling of Exceptional Conditions
description: Manejo incorrecto de condiciones excepcionales.
sidebar:
  order: 10
---

**Categoría nueva en 2025.** Ocurre cuando la aplicación no controla bien los errores, las excepciones o los límites de recursos y deja el sistema en un estado inseguro, por ejemplo concediendo acceso tras un error de autorización o revelando detalles internos.

## Métricas 2025

24 CWEs mapeadas · incidencia máxima 20.67 % · promedio 2.95 % · explotación ponderada promedio 7.11 · impacto ponderado promedio 3.81 · cobertura máxima 100 % · cobertura promedio 37.95 % · 769,581 ocurrencias · 3,416 CVEs.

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
