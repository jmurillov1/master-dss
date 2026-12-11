# UNIDAD 2 - DÍA 1: Ciclo de Vida del Software Seguro (SSDLC)
**Universidad Politécnica Salesiana - Ecuador**  
**Maestría en Software** | *Diseño y Desarrollo de Software Seguro (Quinta Cohorte)*

---

## 1. Riesgos, Actores y Costos de las Brechas de Seguridad

### Incidentes Históricos de Alto Impacto
* **2024 – CrowdStrike:** 8.5 millones de equipos fuera de servicio y $5,400 millones en pérdidas (`securityweek.com`).
* **2020 – CAM4:** 10 mil millones de registros expuestos; millones de usuarios vulnerables a *phishing*, *pretexting* y chantaje (`Wired.com`).
* **2017 – WannaCry:** *Ransomware* contra el Servicio Nacional de Salud (NHS) de Inglaterra; 1 semana de interrupción y 19,000 citas canceladas (`nao.org.uk`).

### Panorama de Amenazas (*2026 Data Breach Investigations Report*, Verizon)
* **¿Quién ataca?**
  * Actores externos: **88%** (crimen organizado en el 87% de los casos, afiliados a estados en el 15%).
  * Actores internos: **12%** (usuarios finales 75%, administradores de sistemas 19%, desarrolladores 4.1%).
* **¿Por qué atacan?**
  * Motivación financiera (**88%**), espionaje (**13%**), ideología (0.4%), conveniencia (0.2%).
* **¿Cómo entran?**
  * Vectores de acceso inicial: Explotación de vulnerabilidades (31%), *phishing* (16%), abuso de credenciales (13%), *pretexting* (6%).
  * Accesos remotos comprometidos: VPN (44%), RDP (35%), SSO (3.2%), ProxyShell (1.3%), RMM (1.3%).
  * Vectores de ingeniería social: Correo electrónico (98%), redes sociales (25%), aplicaciones web (24%).
* **¿Qué comprometen dentro del sistema?**
  * Atributos afectados: Confidencialidad (83%), Integridad (64%), Disponibilidad (53%).
  * Tipos de datos comprometidos: Datos internos (67%), credenciales (28%), datos personales (23%), secretos (12%).

### Costos y Ciclo de Vida de una Brecha (*Cost of a Data Breach Report 2026*, IBM Security)
* **Costo promedio global:** Alcanza los **$4.99 millones USD** en 2026 (subiendo desde $4.44M en 2025 y $4.88M en 2024).
* **Costo promedio por país/región (2026 vs. 2025, en millones USD):**
  * Estados Unidos: $11.50M (vs. $10.22M)
  * Medio Oriente: $8.00M (vs. $7.29M)
  * Benelux: $7.37M (vs. $6.24M)
  * Canadá: $5.20M (vs. $4.84M)
  * Alemania: $4.93M (vs. $4.03M)
  * **LATAM:** **$4.65M** (vs. $3.81M)
  * Reino Unido: $4.17M (vs. $4.14M)
  * Italia: $4.12M (vs. $3.44M)
* **Industrias más costosas (2026, en millones USD):** Atención sanitaria/Healthcare ($6.64M), Financiero ($6.29M), Industrial ($5.50M), Tecnología ($5.50M), Entretenimiento ($5.38M), Farmacéutica ($5.25M), Energía ($5.24M).
* **Componentes del costo (2026, en millones USD):**
  * Detección y escalamiento (forense, auditoría, manejo de crisis): **$1.64M**
  * Pérdida de negocio (inactividad, pérdida de clientes y reputación): **$1.54M**
  * Respuesta *ex-post* (asistencia técnica, protección de identidad, multas): **$1.36M**
  * Notificación (avisos y cumplimiento normativo): **$0.45M**
* **Tiempos medios (2026):**
  * Tiempo medio para identificar (**MTTI**): **183 días**.
  * Tiempo medio para contener (**MTTC**): **64 días**.
  * Ciclo total de vida de la brecha: **247 días**.

---

## 2. Economía de la Seguridad y Retorno de Inversión (ROSI)

* **Software Security vs. Application Security (AppSec):**
  * *Software Security:* Enfoque holístico a largo plazo basado en personas, procesos y tecnología a lo largo de todo el ciclo de vida (análisis de causa raíz y cambio organizacional).
  * *AppSec:* Subconjunto enfocado a corto plazo en aplicaciones individuales (parches, revisiones de código post-implementación).
* **Costo de reparación de defectos (Capers Jones):**
  * El **85%** de los defectos se introducen durante la codificación (costo base $1\times$).
  * Corregirlos cuesta $4\times$ en pruebas unitarias, $10\times$ en pruebas funcionales, $40\times$ en pruebas de sistema y hasta **$640\times$ en producción/lanzamiento**.
  * Eliminar una vulnerabilidad en diseño cuesta de **30 a 60 veces menos** que en producción (NIST, IBM, Gartner).
* **Fórmulas y Cálculo de ROSI (*Return on Security Investment*):**
  $$\text{ROSI} = \frac{(\text{ALE} \times \text{MitigationFactor}) - \text{Cost of Solution}}{\text{Cost of Solution}}$$
  * $\text{Savings} = (\text{ALE} \times \text{Factor de mitigación}) - \text{Costo de solución}$
  * $\text{ALE} = \text{SLE} \times \text{ARO}$ (Pérdida anual esperada = Pérdida esperada en evento único $\times$ Frecuencia anual esperada)
  * $\text{SLE} = \text{AssetValue (AV)} \times \text{ExposureFactor (EF)}$
  * Si $\text{ROSI} \le 0$, no se justifica la inversión en seguridad.
  * *Ejemplo:* $\text{ALE} = \$17\text{M}$, mitigación del $75\%$, costo de solución $\$4\text{M} \rightarrow \text{Savings} = \$8.75\text{M}$, $\text{ROSI} = 2.18$ (218% de retorno de inversión).
  * **Tarea 3:** Calcular el ROSI y el ahorro en dólares para determinar si alguna de las soluciones propuestas justifica la inversión.

---

## 3. SDLC, SSDLC y Spec-Driven Development (SDD)

* **Modelos SDLC:** Waterfall, RAD, Spiral, V-Model, Incremental, Agile, Iterative y Big Bang.
* **Fases clave del SDLC:** Análisis $\rightarrow$ Diseño $\rightarrow$ Desarrollo $\rightarrow$ Pruebas $\rightarrow$ Operaciones.
* **Principios de seguridad en el ciclo de vida:**
  1. La seguridad es invasiva.
  2. La seguridad no puede ser aplicada como un parche al final del proyecto.
  3. Debemos construir proyectos *security "on"*.
  4. No subestimar la resistencia del equipo.
  5. Mantener una comunicación cercana con expertos en seguridad desde el inicio.
* **Documentación de SDLC:** Documento de Requisitos, Diseño, Plan de Proyecto, Pruebas, Implementación, Mantenimiento, Seguridad, Entrenamiento del Usuario e Informe de Evaluación de Riesgos.
* **SSDLC (*Secure Software Development Lifecycle*):** Conjunto de principios y buenas prácticas integradas en cada fase del SDLC (requerimientos de seguridad, diseño seguro, análisis de código seguro, *penetration testing*, DAST/SAST) para obtener software robusto y confiable.
* **Spec-Driven Development (SDD):** Introducir especificaciones y seguridad desde el inicio del SDLC para evitar el caos del *vibe coding* improvisado con IA.

---

## 4. Requerimientos de Seguridad y OWASP ASVS 5.0.0

* **OWASP ASVS v5.0.0 (Mayo 2025):** Lista de ~200 requisitos verificables en diferentes niveles de severidad, organizados en *Capítulos (Objetivos de Control) $\rightarrow$ Secciones $\rightarrow$ Requisitos (Controles)*.
* **Ejemplo Capítulo V6 (*Authentication* - 47 requisitos):**
  * Reparto por nivel: Nivel 1 (13 requisitos), Nivel 2 (22 requisitos), Nivel 3 (12 requisitos).
  * Ejemplos de controles Nivel 1 (`V6.2` / `V6.3` / `V6.4`):
    * `6.2.1`: Contraseñas de usuario de al menos 8 caracteres (se recomienda mínimo 15).
    * `6.2.4`: Verificar contraseñas contra al menos las 3,000 contraseñas más comunes.
    * `6.2.5`: Permitir cualquier composición de caracteres sin exigir reglas arbitrarias de mayúsculas/símbolos.
    * `6.2.7`: Permitir funcionalidad de pegar (*paste*) y gestores de contraseñas externos.
    * `6.3.1`: Límite de intentos contra fuerza bruta.
    * `6.3.2`: Sin cuentas por defecto activas (`admin`, `root`, `sa`).
    * `6.4.2`: Sin pistas ni preguntas secretas.
* **10 Pasos para adaptar ASVS:** (1) Definir alcance, (2) Elegir nivel, (3) Seleccionar capítulos, (4) Extraer requisitos, (5) Justificar no aplicables, (6) Redactar requisito con ID (`v5.0.0-6.2.1`), (7) Definir cómo verificarlo, (8) Asignar y priorizar, (9) Crear matriz de trazabilidad y (10) Revisar y controlar versiones.
* **Mapeo OWASP Top 10:2025 $\leftrightarrow$ ASVS 5.0.0:**
  * **A01 Pérdida de control de acceso:** `V8 Authorization` (N1: `8.2.1`, `8.2.2`, `8.3.1` | N2/N3: `8.2.3`, `8.4.2`).
  * **A02 Configuración de seguridad incorrecta:** `V13 Configuration` (N1: `13.4.1` | N2: `13.4.2`, `13.4.3`, `13.4.4`, `13.2.3`).
  * **A06 Diseño inseguro:** `V2 Validation and Business Logic` (N1: `2.1.1`, `2.2.1`, `2.2.2`, `2.3.1` | N2/N3: `2.3.3`, `2.3.4`, `2.4.1`, `2.3.5`).
  * **A07 Fallas de autenticación:** `V6 Authentication` y `V7 Session Management`.
  * **A10 Manejo inadecuado de condiciones excepcionales:** `V16 Security Logging and Error Handling` (sección `V16.5`).

---

## 5. Análisis de Riesgos, DevSecOps y Herramientas de Análisis

### Gestión de Riesgos
* **Fórmula:** $\text{Riesgo} = \text{Probabilidad de Amenaza} \times \text{Impacto del Daño}$
* **Estrategias de tratamiento:**
  * **Aceptar/Asumir:** Inversión en seguridad sobrepasa las pérdidas (Zona de riesgo bajo).
  * **Mitigar:** Implementar controles técnicos u operativos.
  * **Transferir/Compartir:** Contratar con terceros o contratar seguros.
  * **Evitar:** Eliminar la exposición o funcionalidad.

### DevSecOps y Análisis de Código
* **DevSecOps:** Automatiza construcción, pruebas de seguridad, despliegue, infraestructura y tableros de control dentro del flujo DevOps, apoyándose en librerías y controles de seguridad reutilizables.
* **SAST / SCA (*Static Code Analysis*):** Comprobaciones automatizadas sobre el código fuente antes de compilar o hacer *merge* al PR.
* **DAST / DSA (*Dynamic System Analysis*):** Pruebas sobre la aplicación en ejecución (*fuzzing* con consultas SQL, cadenas largas, desbordamientos de enteros y datos inesperados) para detectar fallos en tiempo de ejecución y configuración.
* **Herramientas OWASP:** SonarQube / SonarLint (SAST), Snyk Open Source (SCA de dependencias), Veracode, .NET Security Guard, 42Crunch, VisualCodeGrepper.
* **Taller Práctico:** Instalar el *plugin* de SonarQube/SonarLint en el IDE y el servidor SonarQube local para analizar, interpretar y corregir *bugs*, vulnerabilidades y *code smells*.