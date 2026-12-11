# UNIDAD 3: Metodologías de Desarrollo Seguro
**Universidad Politécnica Salesiana - Ecuador**  
**Maestría en Software** | *Diseño y Desarrollo de Software Seguro*

---

## 1. OWASP SAMM (*Software Assurance Maturity Model*)
Marco de referencia para medir, gestionar y mejorar la madurez de seguridad del desarrollo de software adaptado a los riesgos específicos de cada organización (`https://owaspsamm.org/model/`).

* **Propósito:** Evaluación de madurez en seguridad, mejora continua, integración en cada fase del desarrollo y adaptabilidad a cualquier organización *(caso de uso citado: Dell, Inc.)*.
* **Estructura (5 Funciones de Negocio y 15 Prácticas de Seguridad):**
  1. **Governance (Gobernanza):** *Strategy & Metrics*, *Policy & Compliance*, *Education & Guidance*.
  2. **Design (Diseño):** *Threat Assessment*, *Security Requirements*, *Secure Architecture*.
  3. **Implementation (Implementación):** *Secure Build*, *Secure Deployment*, *Defect Management*.
  4. **Verification (Verificación):** *Architecture Assessment*, *Requirements-driven Testing*, *Security Testing*.
  5. **Operations (Operaciones):** *Incident Management*, *Environment Management*, *Operational Management*.
* **Niveles de madurez (Ejemplo en *Implementación $\rightarrow$ Seguridad en la Construcción*):**
  * **Nivel 1 (Básico):** Validación manual de la seguridad del código al finalizar cada ciclo de desarrollo.
  * **Nivel 2 (Intermedio):** Implementación de pruebas automatizadas y herramientas básicas de análisis estático (SAST) durante el desarrollo.
  * **Nivel 3 (Avanzado):** Uso avanzado de herramientas automatizadas, análisis dinámico y validación continua integrada en pipelines CI/CD.

---

## 2. Correctness by Construction (CbyC)
Metodología formal orientada a aplicaciones de software que requieren un nivel de seguridad crítico (aeronáutica, defensa, medicina, finanzas).

* **Beneficios:** Reducción drástica de errores desde el diseño, ahorro de costos de mantenimiento y alta confiabilidad *(ej. Proyecto Tokeneer desarrollado por Altran Praxis para la NSA, alcanzando certificación EAL 5)*.
* **Flujo de trabajo:**
  1. Requerimientos $\rightarrow$ Diseño de alto nivel y Especificación del software.
  2. Especificaciones de pruebas y Diseño detallado.
  3. Especificación del módulo $\rightarrow$ Código $\rightarrow$ Construcción verificada del software.

---

## 3. Microsoft Secure Development Lifecycle (SDL)
Metodología compuesta por **16 procedimientos** divididos en **7 fases**, aplicable en versión rígida (secuencial) o versión ágil (incremental con mayor frecuencia de seguimiento):

### Fase 1: Entrenamiento
* **Procedimiento 1 (Requisitos de formación):** Capacitación anual obligatoria en seguridad y privacidad para todos los roles técnicos (desarrolladores, evaluadores y administradores de programas).

### Fase 2: Requerimientos
* **Procedimiento 2 (Requisitos de seguridad):** Definir requisitos de seguridad y privacidad en una fase temprana.
* **Procedimiento 3 (Umbrales de calidad y límites de errores):** Establecer criterios mínimos aceptables de calidad y *bug bars* antes de iniciar.
* **Procedimiento 4 (Evaluación de los riesgos de seguridad y privacidad):** Procesos obligatorios SRA y PRA para identificar componentes que requieren modelado de riesgos, revisión de diseño, *pentesting* externo, *fuzzing* e impacto en privacidad.

### Fase 3: Diseño
* **Procedimiento 5 (Requisitos de diseño):** Distinguir entre *características de seguridad* (funcionalidades como Kerberos o firewalls) y *características seguras* (funcionalidad diseñada rigurosamente contra ataques, como validación de entradas y criptografía robusta).
* **Procedimiento 6 (Reducción de la superficie de ataques):** Restringir accesos, cerrar servicios innecesarios, aplicar mínimo privilegio y defensa por capas.
* **Procedimiento 7 (Modelos de riesgos / Modelado de amenazas con STRIDE):** Descomponer el sistema y evaluar cada componente frente a las 6 amenazas de **STRIDE**:
  * **S**poofing Identity (Suplantación de identidad)
  * **T**ampering with Data (Manipulación de datos)
  * **R**epudiation (Repudio)
  * **I**nformation Disclosure (Revelación de información)
  * **D**enial of Service (Denegación de servicios)
  * **E**levation of Privilege (Elevación de privilegios)

### Fase 4: Implementación
* **Procedimiento 8 (Usar herramientas aprobadas):** Definir y usar versiones actualizadas de compiladores y herramientas aprobadas por el asesor de seguridad.
* **Procedimiento 9 (Prohibir funciones no seguras):** Bloquear funciones y APIs inseguras mediante encabezados (ej. `banned.h`, `strsafe.h`) y análisis estático.
* **Procedimiento 10 (Análisis estático):** Ejecutar herramientas SAST sobre el código fuente complementadas con revisión manual de código.

### Fase 5: Verificación / Comprobación
* **Procedimiento 11 (Análisis dinámico de los programas):** Supervisar la aplicación en tiempo de ejecución (ej. *AppVerifier*) para detectar corrupción de memoria y fallos de privilegios.
* **Procedimiento 12 (Pruebas con datos aleatorios - *Fuzz Testing*):** Introducir datos aleatorios o malformados para provocar y detectar fallos inesperados.
* **Procedimiento 13 (Revisión de los modelos de riesgos y superficie de ataques):** Reevaluar riesgos y superficie de ataque una vez completado el código para cubrir desviaciones respecto al diseño inicial.

### Fase 6: Lanzamiento
* **Procedimiento 14 (Plan de respuesta a incidentes):** Definir equipo de ingeniería sostenida o respuesta a emergencias 24/7 y planes de soporte para código heredado y de terceros.
* **Procedimiento 15 (Revisión de seguridad final - *Final Security Review*):** Inspección deliberada de modelos de riesgos, excepciones, resultados de herramientas y cumplimiento de umbrales antes de liberar.
* **Procedimiento 16 (Lanzamiento o archivado):** Certificación formal por parte de los asesores de seguridad y privacidad para autorizar versiones RTM (*Release To Manufacturing*) o RTW (*Release To Web*).

### Fase 7: Respuesta
* Ejecución del plan de respuesta a incidentes ante vulnerabilidades descubiertas tras el despliegue.

---

## 4. DevSecOps (*Toolchain* y Enfoque MITRE)
Enfoque que integra desarrollo, seguridad, operaciones e infraestructura en un ciclo continuo y automatizado, desplazando la seguridad hacia etapas tempranas.

* **4 Claves de MITRE SecDevOps:**
  1. Propuesta de valor integral de DevSecOps.
  2. Desplazamiento a la izquierda (*Shift Left*).
  3. Integración natural entre *Agile* y DevSecOps.
  4. La automatización como pilar fundamental.
* **Flujo del *DevSecOps Toolchain* (10 etapas):**
  1. **Plan:** Deuda técnica de seguridad, métricas, modelado de amenazas, capacitación.
  2. **Create:** *Plugins* de seguridad en el IDE.
  3. **Verify:** SAST, DAST, IAST, SCA.
  4. **Preprod:** *Chaos Monkey*, *Input Fuzzing*, pruebas de integración.
  5. **Release:** Firma digital de software (*Software Signing*).
  6. **Prevent:** Verificación de firmas, controles de integridad, defensa en profundidad.
  7. **Detect:** RASP, UEBA, monitoreo de red, *Penetration Testing*.
  8. **Respond:** Orquestación de seguridad, bloqueo con RASP/WAF, ofuscación.
  9. **Predict:** Análisis correlacionado de vulnerabilidades, inteligencia de amenazas (STIX/TAXII).
  10. **Adapt:** Gestión de deuda técnica y actualización de respuesta a incidentes.
* **Categorías de herramientas:**
  * *Core:* IDE Plugins, SAST, DAST, SCA.
  * *Advanced:* IAST, RASP, Defect Manager, Threat Modeler.
  * *Complementary:* Secret Manager, Container Active Protection.
  * *Procedure:* Security Training and Awareness.

---

## 5. Caso de Estudio: Selección de Metodología
* **Proceso de evaluación:**
  1. Leer información de entorno del proyecto.
  2. Realizar análisis comparativo de metodologías.
  3. Contrastar metodologías con el entorno del proyecto.
  4. Evaluar qué metodología se acerca mejor a las necesidades del proyecto.
* **Escenario (Caso 1):** Una empresa estatal productora y comercializadora de combustibles hidrocarburos desea desarrollar un software para registrar y generar reportes de análisis de controles de cisternas de transporte. Se concluye que:
  * Ya existe software similar desarrollado en otras áreas y plantas del mismo rubro.
  * No ha habido cambios sustanciales en las prácticas ni en los cálculos analíticos, los cuales están estandarizados por reglamentos internacionales y gubernamentales.
  * No se prevén cambios futuros en los requerimientos al ser un proceso estable y bien definido.