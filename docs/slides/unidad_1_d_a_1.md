# UNIDAD 1 - DÍA 1
**Universidad Politécnica Salesiana - Ecuador**  
**Maestría en Software** | *Diseño y Desarrollo de Software Seguro (Quinta Cohorte)*

---

## 1. Presentación de la Docente
* **Formación y Certificaciones:**
  * Magíster en Seguridad Informática (ESPOL)
  * Auditor Interno de Sistemas de Gestión de Seguridad de la Información (ISO 27001)
  * Microsoft Certified: Azure Fundamentals
  * CertiProf Scrum Foundation Professional Certification (SFPC™ 2025)
* **Roles:** Project Manager, Senior Backend Developer, Analista Técnico Funcional, Líder de Proyectos.
* **Contacto:** `@liliantbo`
* **Experiencia Laboral:**
  * **Abril 2026 - Actualidad:** Technical Business Analyst en *SoFi TECH SOLUTIONS* (validación integral de requisitos alineados a ciberseguridad, diseño seguro de autogestión TAG, especificaciones con controles de seguridad, segregación de funciones y autenticación/autorización).
  * **Octubre 2025 - Abril 2026:** Project Manager en *GALILEO FINANCIAL TECHNOLOGIES* (antes Technisys) (liderazgo del equipo TAG, análisis de riesgos y supervisión del ciclo completo de desarrollo seguro).
  * **Septiembre 2021 - Octubre 2025:** Technical Business Analyst en *GALILEO FINANCIAL TECHNOLOGIES* (especificaciones funcionales/técnicas seguras, coordinación con QA para pruebas de seguridad y análisis de causa raíz RCA de incidentes críticos).
  * **Noviembre 2020 - Agosto 2021:** Backend Developer en *GALILEO FINANCIAL TECHNOLOGIES* (integración SOAP/REST, herramientas DevSecOps como SonarQube, JUnit, Bitbucket, Azure DevOps; repositorios Redis y Oracle DB).
  * **Mayo 2007 - Marzo 2013:** Ingeniera de Proyectos, Departamento de Sistemas en *ECUAQUIMICA* (desarrollo de ERP en Java e integración de sistemas críticos).
  * **Enero 2007 - Mayo 2011:** Administradora de Infraestructura, Dpto. de Sistemas en *ECUAQUIMICA* (servidores, redes LAN/WAN, respaldos y continuidad operativa).
  * **Junio 2005 - Enero 2006:** Ingeniera VIP, Departamento de IAC en *TELCONET* (configuración de firewalls, VPNs, túneles seguros y controles en infraestructura).

---

## 2. Objetivos del Módulo
Desarrollar la capacidad de diseñar, construir y evaluar soluciones de software aplicando principios, buenas prácticas y metodologías que permitan prevenir vulnerabilidades desde las primeras etapas del ciclo de vida, garantizando aplicaciones seguras, trazables y alineadas con estándares internacionales.

---

## 3. Programa de Estudio y Metodología
1. **Fundamentos de seguridad y amenazas en software:** Caso de Estudio y Taller de explotación de vulnerabilidades.
2. **Ciclo de vida seguro, riesgo y DevSecOps:** Taller de controles proactivos.
3. **Amenazas en sistemas con inteligencia artificial:** Taller analítico de metodología por tipo de proyecto.
4. **Seguridad de agentes de IA y protección de datos sensibles:** Proyecto de Seguridad.

---

## 4. Procedimiento de Evaluación
* **Proyecto:** 40%
* **Talleres:** 30%
* **Examen:** 30%
* *Nota:* La participación en clase será interactiva y contará como puntos extras.

---

## 5. Bibliografía
### Textos básicos
* OWASP Foundation. *OWASP Top 10:2025* (`https://owasp.org/Top10/2025/`) y *OWASP Top 10 for LLM Applications 2025*.
* Adam Shostack. *Threat Modeling: Designing for Security*. Wiley, 2014.
* Gary McGraw. *Software Security: Building Security In*. Addison-Wesley, 2006.
* Chip Huyen. *AI Engineering: Building Applications with Foundation Models*. O'Reilly, 2025.
* Ortega Candel J. M. (2020). *Desarrollo seguro en ingeniería de software*. Primera Edición. Marcombo.
* Taimur Ijlal (2025). *The Secure Vibe Coding Handbook*.

### Lecturas recomendadas
* NIST. *AI 600-1: Artificial Intelligence Risk Management Framework, Generative Artificial Intelligence Profile*. Julio de 2024.
* MITRE. *ATLAS: Adversarial Threat Landscape for Artificial-Intelligence Systems*. Base de conocimiento vigente (incluye técnicas para agentes).
* OWASP. *Application Security Verification Standard (ASVS)*, versión 5.0.0, mayo de 2025.
* Google. *Building Secure and Reliable Systems*. O'Reilly, 2020.

---

## 6. Unidad 01: Fundamentos de Seguridad y Amenazas en Software

### Arquitectura de Aplicaciones Web
* **Frontend:** Lo que el usuario ve e interactúa (HTML, CSS, JavaScript). Recolecta datos y muestra resultados.
* **Backend:** Contiene la lógica de la aplicación (PHP, JavaScript, Python, Java), servidor web, sistema de archivos y bases de datos (MySQL, PostgreSQL, MongoDB).
* *Fuente: The Fundamentals of Web Application Architecture, Mark Dabbs. 2019.*

### Pilares de la Seguridad de la Información (Tríada CIA)
* **Confidencialidad**
* **Integridad**
* **Disponibilidad**
* *Fuente: Protección de la Información, CRUE Universidades Españolas.*

### Information Security vs. Cyber Security vs. ICT Security
* **Información:** Datos que tienen algún significado.
* **Seguridad de la Información (Information Security):** Protege la información sin importar su forma (digital, impresa, física, etc.). Identifica, clasifica y protege según sensibilidad.
  * *Caso real:* Desaparición de cinco cajas físicas con información de contratos y proyectos en el Archivo General del Municipio de Guayaquil (Primicias Noticias, 2023).
* **Ciberseguridad (Cyber Security):** Protege aquello que es vulnerable a través de las TIC (sistemas, redes o dispositivos conectados).
  * *Caso real:* Exposición pública de base de datos con información personal e historias clínicas de más de 1.5 millones de personas en una plataforma del Ministerio de Salud Pública (Radio Pichincha, 2021).
* **Seguridad de las TIC (ICT Security):** Parte especializada en la protección de la información digital y sus componentes tecnológicos (hardware y software) en un contexto empresarial o institucional.
* *Fuente: Understanding difference between Cyber Security & Information Security - CISO Platform.*

---

## 7. Caso de Estudio 1: *2026 GenAI Code Security Report* (Veracode)
* **Hallazgo general:** Los modelos modernos generan código compilable casi el **100%** de las veces, pero la tasa promedio de aprobación de seguridad es de apenas **62%**.
* **Tasa de aprobación de seguridad por lenguaje:**
  * **Python:** 64.22%
  * **C# (Csharp):** 59.55%
  * **JavaScript:** 56.99%
  * **Java:** 31.00% (mostró el mayor riesgo: aproximadamente el **69%** de sus muestras fallaron las pruebas de seguridad).
* **Desempeño por tipo de debilidad (CWE ID):** Los modelos resuelven mejor patrones reconocibles y aislados que fallos dependientes del contexto:
  * **CWE-327** (Uso de algoritmo criptográfico roto/riesgoso): 87.36%
  * **CWE-89** (SQL Injection): 83.72%
  * **CWE-80** (Cross-Site Scripting básico): 18.00%
  * **CWE-117** (Improper Output Neutralization for Logs): 12.55%

---

## 8. Defensa en Profundidad y Software Security
* **Defensa en Profundidad (Defense in Depth):** Enfoque por capas concéntricas alrededor de los activos críticos (*Mission Critical Assets*):
  1. **Data Security:** PKI, IAM, clasificación de datos, monitoreo de integridad, cifrado, DLP.
  2. **Application Security:** SAST/Code Review, DAST, WAF, monitoreo de base de datos.
  3. **Endpoint Security:** Host IDS/IPS, firewall de escritorio, antivirus/antimalware, gestión de parches.
  4. **Network Security:** NAC, filtrado web proxy, IDS/IPS empresarial, seguridad inalámbrica, acceso remoto seguro.
  5. **Perimeter Security:** Firewall perimetral, DMZ seguras, IDS/IPS perimetral, Honeypots.
  * *Capas transversales:* Prevención y Gestión de Políticas (gobernanza, modelado de amenazas, gestión de riesgos, capacitación) y Operaciones, Monitoreo y Respuesta (SOC/NOC 24x7, SIEM, CIRT, forense digital).
* **Rol del desarrollador:** Trabaja principalmente en las capas de aplicación y datos, pero debe entender el resto de capas para construir software alineado a políticas de seguridad y actuar de forma proactiva (hardening, revisiones, controles).
* **Software Security:** Se enfoca en diseñar, desarrollar e implementar software de forma segura, aplicando buenas prácticas, métodos, herramientas y controles que reducen vulnerabilidades.

### Propiedades del Software Seguro
| Propiedad | Definición |
| :--- | :--- |
| **Confidencialidad** | Proteger de la observación o divulgación no autorizada. |
| **Integridad** | Modificado solo por usuarios autorizados. |
| **Disponibilidad** | Accesible a los usuarios autorizados siempre que se requiera. |
| **Trazabilidad** | Todas las acciones relevantes de seguridad de un usuario se deben registrar. |
| **No Repudio** | Prevenir que un usuario niegue la responsabilidad de acciones ejecutadas. |