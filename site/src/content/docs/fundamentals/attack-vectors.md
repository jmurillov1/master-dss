---
title: Vectores de ataque y tendencias
description: Conceptos, principales vectores del DBIR 2026 de Verizon y su relación con el OWASP Top 10:2025.
sidebar:
  order: 6
---

## Conceptos fundamentales

| Término | Definición |
| --- | --- |
| **Vector de ataque** | Camino, método o vía específica usada para llevar a cabo un ataque. |
| **Incidente** | Cualquier evento de seguridad que compromete la integridad, disponibilidad o confidencialidad de un sistema. |
| **Brecha** (*breach*) | Incidente donde información confidencial fue vista o extraída por alguien no autorizado. |
| **Vector inicial de acceso** | Primer paso o punto de entrada del atacante. |
| **Patrón de incidente** | Grupo de incidentes que comparten la misma dinámica (actor, método y activo afectado). |

## Principales vectores (Verizon DBIR 2026)

1. **Explotación de vulnerabilidades (31 %):** aprovechar fallos de software o configuración sin parchear.
2. **Phishing (16 %):** correos o mensajes falsos para engañar a la víctima.
3. **Abuso de credenciales (13 %):** uso de usuarios y contraseñas robadas por phishing, filtraciones o malware.
4. **Pretexting (6 %):** escenarios falsos de confianza para manipular a la víctima.
5. **Puerta trasera o C2** (*Backdoor / Command & Control*): malware que mantiene acceso remoto oculto.
6. **Fuerza bruta:** prueba masiva de combinaciones de contraseñas.

## Relación con el OWASP Top 10:2025

| Vector (DBIR 2026) | Categoría | Relación |
| --- | --- | --- |
| Explotación de vulnerabilidades | [A03](../../owasp-top-10-2025/a03-software-supply-chain-failures/) Cadena de suministro | Componentes con fallos conocidos o sin parchear como vía de entrada. |
| Explotación de vulnerabilidades | [A05](../../owasp-top-10-2025/a05-injection/) Inyección | Casos típicos como SQL Injection. |
| Abuso de credenciales | [A07](../../owasp-top-10-2025/a07-authentication-failures/) Autenticación | Contraseñas débiles, falta de MFA y sesiones mal gestionadas. |
| Fuerza bruta y volcado de contraseñas | [A07](../../owasp-top-10-2025/a07-authentication-failures/) Autenticación | Aprovechamiento de contraseñas débiles o reutilizadas. |
| Escritorio remoto, VPN y RDP mal configurados | [A02](../../owasp-top-10-2025/a02-security-misconfiguration/) Configuración | Servicios de acceso remoto expuestos innecesariamente o con valores por defecto. |
| Abuso de privilegios | [A01](../../owasp-top-10-2025/a01-broken-access-control/) Control de acceso | Usuarios que acceden a datos o funciones fuera de sus permisos. |
| Malware y ransomware | [A08](../../owasp-top-10-2025/a08-software-data-integrity-failures/) Integridad | Ingreso mediante actualizaciones o componentes no verificados. |
| Activos perdidos o robados | [A04](../../owasp-top-10-2025/a04-cryptographic-failures/) Fallos criptográficos | Si los datos del dispositivo no están cifrados, la pérdida se convierte en brecha. |

## Estadísticas y evolución (2020 a 2026)

- **Técnicas asistidas por IA generativa como acceso inicial (n = 837):** phishing 44 %, explotación 32 %, abuso de credenciales 21 %, terceros 3.0 %.
- **Tendencia en brechas (n = 22,624, 2026):** *System Intrusion* lidera con más del 60 %, seguido por *Social Engineering* (~17 %), *Basic Web Application Attacks* (~10 %) y *Miscellaneous Errors* (~8 %).

Más datos del mismo informe en el [panorama de brechas](../../secure-lifecycle/breach-landscape/).
