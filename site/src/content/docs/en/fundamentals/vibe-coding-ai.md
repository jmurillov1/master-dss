---
title: Vibe Coding and the security of AI-generated code
description: Risks of generating code with AI and figures from Veracode's 2026 report.
sidebar:
  order: 5
---

## What vibe coding is

Building software by describing in natural language what you want so that AI generates the code (*prompt-driven development*). Tools mentioned: Cursor, ChatGPT with Code Interpreter, Claude, GitHub Copilot.

**Risks**

- The code sounds right, looks right and works, but is not necessarily secure or well grounded.
- It is built on statistical patterns, not contextual knowledge.
- People without technical training can generate code, which amplifies the risk.

*Source: Taimur Ijlal (2025), The Secure Vibe Coding Handbook.*

As a countermeasure, the secure lifecycle section presents [Spec-Driven Development](../../secure-lifecycle/ssdlc-and-sdd/), which brings specifications and security in from the start.

## 2026 GenAI Code Security Report (Veracode)

**Overall finding:** modern models generate compilable code almost 100% of the time, but the average security pass rate is only **62%**.

> A model being optimized to write code faster does not mean it writes it more securely.

### Security pass rate by language

| Language | Pass rate |
| --- | ---: |
| Python | 64.22% |
| C# | 59.55% |
| JavaScript | 56.99% |
| Java | 31.00% (≈ 69% of samples failed) |

### Pass rate by weakness type

Models do better with recognizable, isolated patterns than with context-dependent flaws.

| CWE | Weakness | Pass rate |
| --- | --- | ---: |
| CWE-327 | Broken or risky cryptographic algorithm | 87.36% |
| CWE-89 | SQL Injection | 83.72% |
| CWE-80 | Basic Cross-Site Scripting | 18.00% |
| CWE-117 | Improper output neutralization for logs | 12.55% |

### Comparison by model (selection)

| Model | Security pass | Syntax pass |
| --- | ---: | ---: |
| Anthropic: Claude Opus 5.5 | 73% | 100% |
| OpenAI: GPT-6-Sol | 73% | 100% |
| Anthropic: Claude Sonnet 5.5 | 72% | 99% |
| Google: Gemini 3.8 Flash | 62% | 100% |
| Alibaba: Qwen 3.7-Max | 50% | 100% |
| Amazon: Nova 2 Lite | 44% | 100% |

The report compares more models; this is a selection from the top, middle and bottom.
