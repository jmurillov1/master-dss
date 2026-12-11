---
title: Vibe Coding y seguridad del código generado por IA
description: Riesgos de generar código con IA y cifras del informe 2026 de Veracode.
sidebar:
  order: 5
---

## Qué es el vibe coding

Construir software describiendo en lenguaje natural lo que se quiere para que la IA genere el código (*prompt-driven development*). Herramientas citadas: Cursor, ChatGPT con Code Interpreter, Claude, GitHub Copilot.

**Riesgos**

- El código suena correcto, se ve correcto y funciona, pero no necesariamente es seguro ni está bien fundamentado.
- Se construye sobre patrones estadísticos, no sobre conocimiento contextual.
- Personas sin formación técnica pueden generar código, lo que amplifica el riesgo.

*Fuente: Taimur Ijlal (2025), The Secure Vibe Coding Handbook.*

Como contramedida, la sección de ciclo de vida seguro presenta el [Spec-Driven Development](../../secure-lifecycle/ssdlc-and-sdd/), que introduce especificaciones y seguridad desde el inicio.

## 2026 GenAI Code Security Report (Veracode)

**Hallazgo general:** los modelos modernos generan código compilable casi el 100 % de las veces, pero la tasa promedio de aprobación de seguridad es de apenas **62 %**.

> Que un modelo esté optimizado para escribir código más rápido no significa que lo escriba de forma más segura.

### Aprobación de seguridad por lenguaje

| Lenguaje | Aprobación |
| --- | ---: |
| Python | 64.22 % |
| C# | 59.55 % |
| JavaScript | 56.99 % |
| Java | 31.00 % (≈ 69 % de las muestras falló) |

### Aprobación por tipo de debilidad

Los modelos resuelven mejor patrones reconocibles y aislados que fallos dependientes del contexto.

| CWE | Debilidad | Aprobación |
| --- | --- | ---: |
| CWE-327 | Algoritmo criptográfico roto o riesgoso | 87.36 % |
| CWE-89 | SQL Injection | 83.72 % |
| CWE-80 | Cross-Site Scripting básico | 18.00 % |
| CWE-117 | Neutralización incorrecta de salida en logs | 12.55 % |

### Comparativa por modelo (selección)

| Modelo | Security pass | Syntax pass |
| --- | ---: | ---: |
| Anthropic: Claude Opus 5.5 | 73 % | 100 % |
| OpenAI: GPT-6-Sol | 73 % | 100 % |
| Anthropic: Claude Sonnet 5.5 | 72 % | 99 % |
| Google: Gemini 3.8 Flash | 62 % | 100 % |
| Alibaba: Qwen 3.7-Max | 50 % | 100 % |
| Amazon: Nova 2 Lite | 44 % | 100 % |

El informe compara más modelos; aquí se muestra una selección de los extremos y del centro.
