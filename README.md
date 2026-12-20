# Maestría en Software UPS - Diseño y Desarrollo de Software Seguro

Este repositorio reúne las tareas, los talleres, los casos de estudio y el proyecto final de la asignatura.

## Datos generales

| | |
| --- | --- |
| Universidad | Universidad Politécnica Salesiana (Ecuador), Posgrados |
| Programa | Maestría en Software |
| Asignatura | Diseño y Desarrollo de Software Seguro |
| Docente | Ing. Lilian Benavides, MSc. |
| Grupo | 01 |

## Integrantes

- Luiggi Jalca Saltos
- Mauro Emiliano Cadme Vázquez
- Galo Fabian Suarez
- Eduardo Luis Lima Galarza
- Jilson Ariel Narváez López
- Enzo Aliatis Ramírez
- Jordan Murillo

## Estructura

| Carpeta | Contenido |
| --- | --- |
| [`tasks/`](tasks/) | Tareas. En `01-cis` están las respuestas sobre CIS Ubuntu 20.04 ([MD](tasks/01-cis/answers-cis-ubuntu20.04.md)) y un laboratorio de PAM para el bloqueo de cuentas y la calidad de contraseñas, con su evidencia. En `02-stride`, el modelado de amenazas STRIDE. |
| [`workshop/`](workshop/) | Talleres prácticos, con su material, la corrección de la vulnerabilidad y el informe. |
| [`case-studies/`](case-studies/) | Casos de estudio resueltos, en Word y PDF. |
| [`final-project/`](final-project/) | Proyecto final sobre A01:2025 Broken Access Control. |
| [`docs/slides/`](docs/slides/) | Apuntes de clase (Unidades 1 a 3) y OWASP ASVS 5.0.0. |

## Sitio web

El directorio [`site/`](site/) contiene un sitio de estudio (Astro Starlight) con **solo la teoría** de la materia, en español e inglés, con modo claro/oscuro y diagramas Mermaid. Se publica en GitHub Pages: <https://jmurillov1.github.io/master-dss/>.

```bash
cd site && pnpm install && pnpm dev
```

## Talleres

| Taller | Tema | Informe |
| --- | --- | --- |
| 1 | Control de acceso roto (Tic-Tac-Toe) | [MD](workshop/01-bac/report-workshop1-bac.md) |
| 2 | Inyección XML | [MD](workshop/02-xml/report-workshop2-xml.md) |
| 3 | Inyección SQL | [MD](workshop/03-sql/report-workshop3-sql.md) |
| 4 | Cross-site scripting (comment-killer) | [MD](workshop/04-xss/report-workshop4-xss.md) |
| 5 | Análisis local con SonarQube for IDE | [MD](workshop/05-ide/report-workshop5-sonarqube-ide.md) |
| 6 | Instalación de SonarQube | [MD](workshop/06-sonar/report-workshop6-sonarqube-install.md) |
| 7 | Análisis estático de código con SonarQube | [MD](workshop/07-sast/report-workshop7-sast.md) |

> Advertencia: los talleres incluyen aplicaciones vulnerables a propósito. Ejecútelas solo en un entorno local y aislado.

## Tareas

| Tarea | Tema | Entregable |
| --- | --- | --- |
| [1](tasks/01-cis/) | CIS Benchmark de Ubuntu 20.04 | [PDF](tasks/01-cis/DSS_Tarea01_Grupo01.pdf) · [Word](tasks/01-cis/DSS_Tarea01_Grupo01.docx) |
| [2](tasks/02-stride/) | STRIDE en un flujo de autenticación (individual, Jordan Murillo) | [PDF](tasks/02-stride/DSS_Tarea02_JordanMurillo.pdf) · [Word](tasks/02-stride/DSS_Tarea02_JordanMurillo.docx) |

## Proyecto final

[A01:2025 Broken Access Control](final-project/): un banco ficticio con la API vulnerable y la corregida, los ataques antes y después, el análisis con SonarQube y el SSDLC. Entregable: [PDF](final-project/DSS_Proyecto_Grupo01.pdf) · [Word](final-project/DSS_Proyecto_Grupo01.docx) · [presentación](final-project/presentation-a01.pptx).

## Casos de estudio

| Caso | Tema | Entregable |
| --- | --- | --- |
| [01](case-studies/01-genai_code_security_report/) | Seguridad del código generado por IA | [PDF](case-studies/01-genai_code_security_report/DSS_Caso_01_Grupo01.pdf) · [Word](case-studies/01-genai_code_security_report/DSS_Caso_01_Grupo01.docx) |
| [02](case-studies/02-crowdstrike/) | Incidente de CrowdStrike Falcon (Channel File 291) | [PDF](case-studies/02-crowdstrike/DSS_Caso_02_Grupo01.pdf) · [Word](case-studies/02-crowdstrike/DSS_Caso_02_Grupo01.docx) |
| [03](case-studies/03-post_quantum_cryptography/) | Criptografía post-cuántica | [PDF](case-studies/03-post_quantum_cryptography/DSS_Caso_03_Grupo01.pdf) · [Word](case-studies/03-post_quantum_cryptography/DSS_Caso_03_Grupo01.docx) |
| [04](case-studies/04-rosi/) | ¿Se justifica invertir en seguridad? (ROSI) | [PDF](case-studies/04-rosi/DSS_Caso_04_Grupo01.pdf) · [Word](case-studies/04-rosi/DSS_Caso_04_Grupo01.docx) |

## Material de clase

Apuntes en [`docs/slides/`](docs/slides/). Los talleres, los casos de estudio y el proyecto final parten de este contenido.

| Unidad y día | Tema | Lo más importante |
| --- | --- | --- |
| [U1, día 1](docs/slides/unidad_1_d_a_1.md) | Arquitectura web, tríada CIA, defensa en profundidad | Caso de Estudio 1 (Veracode): 62 % de aprobación de seguridad en promedio, con Java en 31 % y XSS en 18 %. |
| [U1, día 2](docs/slides/unidad_1_d_a_2.md) | Principios de diseño seguro, Vibe Coding, OWASP Top 10:2025 | Los 8 principios de diseño seguro; cambios de OWASP 2021 a 2025 (Misconfiguration sube al puesto 2, nueva categoría de manejo de excepciones); detalle de A01:2025 Broken Access Control. |
| [U1, día 3](docs/slides/unidad_1_d_a_3.md) | A02 a A05 de OWASP Top 10:2025 | Security Misconfiguration (CIS Benchmarks, XXE), Software Supply Chain Failures (Log4j2, Shai-Hulud), Cryptographic Failures (criptografía post-cuántica) e Injection (SQL, XSS, Prompt Injection). |
| [U1, día 4](docs/slides/unidad_1_d_a_4.md) | Enunciados de los talleres | Objetivos e instrucciones de los talleres 1 (Broken Access Control) y 2 (SQL Injection, XML Injection y XSS). |
| [U1, día 5](docs/slides/unidad_1_d_a_5.md) | A06 a A10 de OWASP Top 10:2025 y vectores de ataque | Cierre de las diez categorías y su relación con los vectores del Verizon DBIR 2026. |
| [U2, día 1](docs/slides/unidad_2_d_a_1.md) | Ciclo de vida del software seguro (SSDLC) | Costo de las brechas, ROSI, SDLC y SSDLC, requisitos con ASVS 5.0.0 y DevSecOps. |
| [U2, día 2](docs/slides/unidad_2_d_a_2.md) | Análisis estático con SonarQube y evolución del OWASP Top 10 | Métricas, severidades, Quality Gates y cambios de 2017 a 2025. |
| [U3](docs/slides/unidad_3.md) | Metodologías de desarrollo seguro | OWASP SAMM, Correctness by Construction, Microsoft SDL y DevSecOps. |
| [ASVS](docs/slides/owasp_asvs_v5_0_0.md) | OWASP ASVS 5.0.0 | Requisitos de verificación por capítulo y niveles. |

## Conceptos clave

Base teórica de [`docs/slides/`](docs/slides/), aplicada en los talleres y los casos de estudio.

### Propiedades del software seguro

| Propiedad | Definición | Se evalúa en |
| --- | --- | --- |
| Confidencialidad | Proteger de la observación o divulgación no autorizada. | Casos 1 y 3 |
| Integridad | Modificado solo por usuarios autorizados. | Talleres 1, 3 y 4; Casos 2 y 3 |
| Disponibilidad | Accesible a los usuarios autorizados siempre que se requiera. | Taller 2; Caso 2 |
| Trazabilidad | Todas las acciones relevantes de seguridad de un usuario se deben registrar. | Taller 1; Caso 2 |
| No repudio | Prevenir que un usuario niegue la responsabilidad de acciones ejecutadas. | Caso 3 (firmas digitales) |

### Principios de diseño seguro

1. Minimizar el área de ataque
2. Seguridad por defecto
3. Privilegios mínimos
4. Validación de datos de entrada
5. Defensa en profundidad
6. Control seguro de errores
7. Separación de funciones
8. Evitar la seguridad por oscuridad

Cada informe de taller justifica el parche contra los principios que la versión vulnerable incumplía (ver "¿Cómo se corrige?" en el README de cada uno).

### OWASP Top 10:2025

| # | Categoría | Dónde aparece en este repositorio |
| --- | --- | --- |
| A01 | Control de acceso roto (incluye SSRF) | Taller 1; proyecto final |
| A02 | Configuración de seguridad incorrecta | Taller 2 |
| A03 | Fallos en la cadena de suministro de software | — |
| A04 | Fallos criptográficos | Talleres 5 y 7; Caso 3 |
| A05 | Inyección | Talleres 2, 3, 4, 5 y 7 |
| A06 | Diseño inseguro | — |
| A07 | Fallos de autenticación | Taller 7; Tarea 2 |
| A08 | Fallos de integridad de software y datos | — |
| A09 | Fallos de registro y alertas | — |
| A10 | Manejo incorrecto de condiciones excepcionales | — |

## Entregables de los casos

Cada caso se entrega en PDF y tiene una versión editable en Word. Todos siguen el formato de ejemplo de la universidad.
