---
title: Static analysis with SonarQube
description: Metrics, issue types, severities, ratings, quality profiles and Quality Gates.
sidebar:
  order: 6
---

**SonarQube** analyzes source code in more than 40 languages to find **bugs**, **vulnerabilities** and **code smells**. It covers the [static analysis](../risk-and-devsecops/) part of the DevSecOps flow.

## Components

| Component | What it does |
| --- | --- |
| **SonarQube Community Build** (26.12) | Free code verification server; blocks code that does not meet the defined conditions. |
| **SonarQube Cloud** | The cloud platform. |
| **SonarQube for IDE** | Analyzes code as you type; installed from each IDE's marketplace. |

In **connected mode**, the IDE applies the same rules as the server and is notified when the *Quality Gate* status changes. Some findings, such as injections, only show up while connected.

```mermaid
flowchart LR
  I["IDE<br/>early detection"] <-->|connected mode| S["Server<br/>final validation"]
  S --> G{"Quality Gate"}
  G --> P["Passed"]
  G --> F["Failed"]
```

## Main metrics

| Metric | What it measures |
| --- | --- |
| **Cyclomatic complexity** | Decision points in each function (`if`, loops, `case`, `&&`, `\|\|`). |
| **Duplicated code** | Repeated lines or blocks. |
| **Coverage** | Percentage of executable lines and conditions covered by tests. |
| **Issues** | Problems raised by the rules; each affects one or more software qualities. |

## Issue types and qualities

| Quality | Question it answers | Problem type |
| --- | --- | --- |
| **Security** | Can an attacker exploit it? | Vulnerability and *Security Hotspot* (sensitive code that needs human review) |
| **Reliability** | Can it fail at run time? | *Bug* |
| **Maintainability** | Is it hard to understand, change or test? | *Code Smell* |

## Severity and rating

The rating of each quality depends on its worst open issue.

| Severity | What it implies | Rating |
| --- | --- | :---: |
| *(none or* Info*)* | Recommendations with no expected impact. | **A** |
| **Low** | Minor impact; can be fixed in a later iteration. | **B** |
| **Medium** | Moderate impact; fix in the current cycle. | **C** |
| **High** | Fix before the code reaches production. | **D** |
| **Blocker** | Likely to affect application behavior; fix immediately. | **E** |

## Quality profiles and reports

A **Quality Profile** is the set of rules applied in each analysis. Each language has its own; *Sonar way* is the default and can be customized.

Reports show issues by quality and severity, vulnerabilities and *Security Hotspots*, coverage, duplicated code, and cyclomatic and cognitive complexity.

## Quality Gates

A **Quality Gate** decides whether the project passes. Each condition defines:

1. Whether it applies to *New Code* or *Overall Code*.
2. The metric (coverage, duplicated lines, complexity, security rating, etc.).
3. The comparison operator (greater than, less than, worse than).
4. The error value.

You also choose which projects it applies to.

| Criticality | Example conditions (MQR mode) |
| --- | --- |
| **Low** (internal tools, prototypes) | No new *Blocker* issues; new code coverage ≥ 60%. |
| **Medium** (business applications) | No new *Blocker* or *High* issues; *Security Hotspots* reviewed; new code coverage ≥ 80%; new code duplication < 3%. |
| **High** (finance, sensitive data, critical systems) | The above, plus an **A** rating for security and reliability on overall code; no security issues of *Medium* or higher; a minimum overall coverage. |
