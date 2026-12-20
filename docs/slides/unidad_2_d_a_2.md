# Diseño y Desarrollo de Software Seguro
**Universidad Politécnica Salesiana - Ecuador**  
**Maestría en Software**  
*Unidad 2 - Día 2*

---

## 1. Resumen: Riesgos, Costos y Enfoques de Seguridad

* Los atacantes van tras sus activos; los motivos financieros impulsan la gran mayoría de las infracciones.
* **Panorama al 2026:**
  * **88%** son amenazas externas (de las cuales el **87%** corresponde a crimen organizado).
  * **12%** son amenazas internas (de las cuales el **75%** corresponde a usuarios finales).
* **Costo de una fuga de datos:** Varía según la región y la industria. Actualmente, el costo promedio es de **USD $4.99 M**.

### Categorías de costos de una vulneración
1. **Detección y escalamiento:** Actividades que permiten detectar una vulneración (ej. análisis forense, auditorías, etc.).
2. **Notificación:** Actividades para avisar a los sujetos de los datos, organismos de control y otros (correos, llamadas salientes, avisos generales, determinación de requisitos normativos, involucramiento de expertos externos).
3. **Pérdida de negocio:** Actividades que intentan minimizar las pérdidas por interrupción del negocio, pérdida de clientes, adquisición de nuevos clientes y pérdidas de reputación.
4. **Respuesta posterior a la vulneración:** Actividades que ayudan a las víctimas a comunicarse con la empresa y compensaciones para víctimas y organismos de control (servicio de asistencia técnica, protección de identidad, emisión de tarjetas de crédito, descuentos en productos, multas normativas).

### Ciclo de vida de una vulneración de datos
$$\text{Ciclo de vida} = \text{MTTI} + \text{MTTC}$$
* Actualmente el promedio es de **247 días**.
* **MTTI (Tiempo medio para identificar):** Tiempo que le toma a una organización descubrir una vulneración de datos.
* **MTTC (Tiempo medio para contener):** Tiempo necesario para resolver una vulneración de datos una vez identificada.

### Enfoques de gestión del riesgo
* **Software Security:** Incluye Tecnología, Procesos y Personas. Tiene un enfoque a **largo plazo**.
* **Application Security:** Se basa en la solución de problemas. Tiene un enfoque a **corto plazo**.
* **Justificación de inversión:** Se determina mediante el retorno de inversión en seguridad:
  $$\text{ROSI} > 0$$

---

## 2. Resumen: SSDLC y Pruebas de Seguridad

* **Fases clave del Desarrollo de Software:** Análisis, Diseño, Desarrollo, Pruebas y Operaciones.
* **SDLC:** Documento/marco que sirve para planificar, diseñar, implementar, probar y mantener software de manera efectiva.
* **SSDLC:** Conjunto de principios de diseño y buenas prácticas a implantar en el SDLC para asegurar la **integridad, disponibilidad y confidencialidad** del software.

### Análisis y Diseño
* Los **requerimientos de seguridad** se definen mediante una lista clara de requerimientos funcionales y no funcionales que describen qué propiedades de seguridad deben integrarse en el software.
* **OWASP ASVS (Application Security Verification Standard):** Lista de alrededor de 200 requerimientos en diferentes niveles de severidad que define las propiedades de seguridad a incorporar en el software.
* **Fórmula del Riesgo:**
  $$\text{Riesgo} = \text{Probabilidad de Amenaza} \times \text{Impacto del Daño}$$
* **Matriz de Riesgo (Mapa de Calor):** Ayuda a establecer el **Tratamiento del Riesgo**: *mitigar, asumir, transferir o eliminar*.

### Preparación Técnica y Análisis de Código
* Antes de programar debe existir una fase de **Preparación técnica**.
* **DevSecOps:** Automatizar las tareas de seguridad clave incorporando controles y procesos de seguridad en el flujo de trabajo de DevOps.
* **Controles y prácticas:**
  * Librerías y servicios de seguridad (controles reutilizables).
  * Capacitación a Developers y QAs.
  * Casos de Uso / Abuso.
* **Análisis de código estático (SCA / SAST - Static Application Security Testing):** Se realiza directamente sobre el código fuente.
* **Análisis de código dinámico (DSA / DAST - Dynamic Application Security Testing):** Se utiliza para probar una aplicación en ejecución.
* **Herramientas:** Extensión para IDE y SonarQube Server.

---

## 3. Taller: Análisis Estático de Código con SonarQube

**SonarQube** analiza el código fuente en más de 40 lenguajes para detectar **Bugs**, **Vulnerabilidades** y **Code Smells**.

**Flujo del taller:**
1. Instalar plugin de SonarQube en el IDE.
2. Instalar SonarQube Server.
3. Analizar, interpretar y corregir hallazgos.

### Componentes y Trabajo Conjunto
* **SonarQube Community Build (26.12):**
  * Herramienta gratuita de verificación de código.
  * Soporta más de 40 lenguajes.
  * Bloquea el código que no cumple las condiciones definidas.
  * *Plataforma en la nube:* SonarQube Cloud.
* **SonarQube for IDE:**
  * Analiza el código mientras se escribe.
  * Se instala desde el marketplace de cada IDE (en VS Code cubre más de 40 lenguajes).
* **Trabajo conjunto (Modo conectado):**
  * El IDE aplica las mismas reglas que el servidor.
  * Algunos hallazgos, como inyecciones, solo aparecen con la conexión activa.
  * El servidor notifica al IDE cuando cambia el estado del *Quality Gate*.
  * Permite detección temprana en el editor y validación final en el servidor.

---

## 4. Métricas, Cualidades y Severidad en SonarQube

### Métricas principales
* **Complejidad:** Cuenta los puntos de decisión de cada función (`if`, bucles, `case`, operadores `&&` y `||`). Corresponde a la **complejidad ciclomática**.
* **Código duplicado:** Líneas o bloques de código repetidos.
* **Cobertura:** Porcentaje de líneas ejecutables y condiciones evaluadas que cubren las pruebas.
* **Issues:** Problemas detectados por las reglas. Cada uno afecta a una o más cualidades del software (seguridad, confiabilidad o mantenibilidad).

### Tipos de Issue
* **Bug:** Problema de confiabilidad.
* **Code Smell:** Problema de mantenibilidad.
* **Vulnerabilidad:** Problema de seguridad que puede ser explotado.
* **Security Hotspot:** Código sensible que requiere revisión humana.

### Las tres cualidades del software

| Cualidad | Pregunta que responde | Tipo de problema asociado |
| :--- | :--- | :--- |
| **Seguridad (Security)** | ¿Puede ser explotado el código por un atacante? | Vulnerabilidades y puntos de revisión de seguridad (Security Hotspots) |
| **Confiabilidad (Reliability)** | ¿Puede fallar o comportarse de forma incorrecta en ejecución? | Bugs |
| **Mantenibilidad (Maintainability)** | ¿Es difícil de entender, modificar o probar en el futuro? | Code Smells |

### Niveles de Severidad
* **Blocker:** Alta probabilidad de afectar el comportamiento de la aplicación.
* **High:** Debe ser revisado y modificado antes de subirlo a producción, aunque no es bloqueante para que la aplicación funcione.
* **Medium:** Impacto moderado. No detiene el despliegue, pero debe corregirse en el ciclo actual y no dejarse para una fecha lejana.
* **Low:** Impacto leve. No detiene el despliegue. Puede corregirse en una iteración futura o cuando se modifique ese código.
* **Info:** Recomendaciones sin impacto esperado en la aplicación.

### Escala de Calificaciones (Ratings)

| Calificación | Condición (peor issue abierto) | Significado |
| :---: | :--- | :--- |
| **A** | Ninguno, o solo issues *Info* | Sin impacto esperado en la aplicación en esa cualidad. Es el estado deseado. |
| **B** | Al menos un issue *Low* | Impacto leve. Se puede corregir en una iteración futura. |
| **C** | Al menos un issue *Medium* | Impacto moderado. Conviene corregirlo en el ciclo actual. |
| **D** | Al menos un issue *High* | Impacto alto. Debe corregirse antes de llevar el código a producción. |
| **E** | Al menos un issue *Blocker* | Impacto crítico. Debe corregirse de inmediato, porque es probable que afecte el comportamiento de la aplicación. |

---

## 5. Perfiles de Calidad, Informes y Quality Gates

* **Perfiles de calidad (Quality Profiles):** Conjunto de reglas que se aplican en cada análisis. Cada lenguaje tiene su perfil, y *Sonar way* es el perfil predeterminado (puede personalizarse).
* **Informes:**
  * Issues por cualidad y severidad.
  * Vulnerabilidades y Security Hotspots.
  * Cobertura de pruebas (líneas y condiciones).
  * Código duplicado.
  * Complejidad ciclomática y cognitiva.
* **Quality Gate (Pasa o no pasa):** Al definir una métrica se especifica:
  1. Si aplica al código nuevo (*On New Code*) o a todo el código (*On Overall Code*).
  2. La métrica (ej. *Coverage*, *Duplicated Lines*, *Cyclomatic Complexity*, *Security Rating*).
  3. Un operador de comparación (mayor que, menor que, peor que).
  4. Un valor límite (valor de error).
  5. Qué proyectos se evalúan con el Quality Gate.

### Ejemplos de condiciones por criticidad (Modo MQR)

| Criticidad | Ejemplo de condiciones (modo MQR) |
| :--- | :--- |
| **Baja** (herramientas internas, prototipos) | Sin issues nuevos de severidad *Blocker*; cobertura del código nuevo $\ge 60\%$. |
| **Media** (aplicaciones de negocio) | Sin issues nuevos de severidad *Blocker* ni *High*; *Security Hotspots* revisados; cobertura del código nuevo $\ge 80\%$; duplicación del código nuevo $< 3\%$. |
| **Alta** (sistemas financieros, datos sensibles, críticos) | Lo anterior, más calificación de seguridad **A** y de confiabilidad **A** sobre el código general; sin issues abiertos de severidad *Medium* o superior en seguridad; cobertura general mínima definida. |

### Ejemplo práctico analizado en clase (`java-sonarqube`)
* **Archivo analizado:** `src/App.java` (42 líneas de código).
* **Hallazgos de seguridad detectados (3 issues):**
  1. *High (Security):* Uso de algoritmo de hash débil en un contexto sensible (`L43`).
  2. *Medium (Security):* Uso de generador de números pseudoaleatorios inseguro (`L16`).
  3. *Medium (Security) / Low (Maintainability):* Consulta SQL formateada dinámicamente (`L35`).
* **Ejemplo de fallo en Quality Gate:** Al agregar la condición `Security Rating is worse than C` sobre *Overall Code*, el proyecto pasa de estado **Passed** a **Failed** (al tener calificación **D** en seguridad).
* **Ejemplo con filtrado por OWASP Top 10 (A3 - Sensitive Data Exposure):**
  * *Minor:* Usar un logger para registrar excepciones (`L95`).
  * *Blocker:* Agregar protección por contraseña a la base de datos (`L159`).

---

## 6. Evolución de OWASP Top 10

### Comparativa OWASP Top 10: 2017 vs 2021

| 2017 | 2021 |
| :--- | :--- |
| A01:2017 - Injection | A01:2021 - Broken Access Control |
| A02:2017 - Broken Authentication | A02:2021 - Cryptographic Failures |
| A03:2017 - Sensitive Data Exposure | A03:2021 - Injection |
| A04:2017 - XML External Entities (XXE) | **(New)** A04:2021 - Insecure Design |
| A05:2017 - Broken Access Control | A05:2021 - Security Misconfiguration |
| A06:2017 - Security Misconfiguration | A06:2021 - Vulnerable and Outdated Components |
| A07:2017 - Cross-Site Scripting (XSS) | A07:2021 - Identification and Authentication Failures |
| A08:2017 - Insecure Deserialization | **(New)** A08:2021 - Software and Data Integrity Failures |
| A09:2017 - Using Components with Known Vulnerabilities | A09:2021 - Security Logging and Monitoring Failures* |
| A10:2017 - Insufficient Logging & Monitoring | **(New)** A10:2021 - Server-Side Request Forgery (SSRF)* |

### Comparativa OWASP Top 10: 2021 vs 2025

| 2021 | 2025 |
| :--- | :--- |
| A01:2021 - Broken Access Control | A01:2025 - Broken Access Control |
| A02:2021 - Cryptographic Failures | A02:2025 - Security Misconfiguration |
| A03:2021 - Injection | **(New)** A03:2025 - Software Supply Chain Failures* |
| A04:2021 - Insecure Design | A04:2025 - Cryptographic Failures |
| A05:2021 - Security Misconfiguration | A05:2025 - Injection |
| A06:2021 - Vulnerable and Outdated Components | A06:2025 - Insecure Design |
| A07:2021 - Identification and Authentication Failures | A07:2025 - Authentication Failures |
| A08:2021 - Software and Data Integrity Failures | A08:2025 - Software or Data Integrity Failures |
| A09:2021 - Security Logging and Monitoring Failures* | A09:2025 - Security Logging & Alerting Failures* |
| A10:2021 - Server-Side Request Forgery (SSRF)* | **(New)** A10:2025 - Mishandling of Exceptional Conditions |

*\* Categorías provenientes de la encuesta de la comunidad (From the Survey).*

---

## 7. ¿Qué hemos visto?

* Riesgos y Análisis de Costos
* SSDLC
* Requerimientos de Seguridad
* Análisis de Riesgos
* Desarrollo
* Análisis Estático (SAST)
* Análisis Dinámico (DAST)
* OWASP
* Taller de Herramientas e Informes (SonarQube)