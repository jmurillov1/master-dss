---
title: How to choose a methodology
description: A process to compare secure development methodologies against a project's environment.
sidebar:
  order: 5
---

The methodologies in this section ([SAMM](../owasp-samm/), [Correctness by Construction](../correctness-by-construction/), [Microsoft SDL](../microsoft-sdl/) and [DevSecOps](../devsecops-toolchain/)) are not interchangeable. To choose one:

1. Read the project's environment information.
2. Do a comparative analysis of the methodologies.
3. Contrast each methodology with the project's environment.
4. Evaluate which one best fits the needs.

## What to look at in the environment

A scenario illustrates the criteria: a state-owned fuel company wants software to record and report tanker truck control analyses. Facts that weigh in the decision:

- Similar software already exists in other areas and plants of the same industry.
- There were no substantial changes in the practices or the analytical calculations, which are standardized by international and government regulations.

In other words, ask about the **stability of requirements**, the system's **criticality**, reusable **existing software** and the team's **maturity**.

## Quick comparison

| Methodology | Focus | Fits best when |
| --- | --- | --- |
| **SAMM** | Measure and improve the maturity of the whole organization. | You want to assess and evolve existing practices. |
| **Correctness by Construction** | Avoid errors with formal methods. | The system is safety-critical. |
| **Microsoft SDL** | Security controls per phase, with 16 practices. | There is a defined development cycle to reinforce. |
| **DevSecOps** | Automate security inside the CI/CD flow. | Delivery is continuous and agile. |

*The "Fits best when" column is a study synthesis based on the purposes described on each methodology page, not a literal quote.*
