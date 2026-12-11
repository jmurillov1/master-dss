# UNIDAD 1 - DÍA 5
**Universidad Politécnica Salesiana - Ecuador**  
**Maestría en Software** | *Diseño y Desarrollo de Software Seguro (Quinta Cohorte)*

---

## 1. Resumen del Día 4
* **A01:2025 - Broken Access Control:** Explotación y mitigación de fallos de control de acceso (IDOR / BOLA).
* **A02:2025 - Security Misconfiguration:** Hardening y configuración segura de componentes (XML / XXE).
* **A05:2025 - Injection:** Explotación y corrección de SQL Injection, XML Injection y Cross-Site Scripting (XSS).

---

## 2. OWASP Top 10:2025 (Categorías A06 – A10)

### A06:2025 – Insecure Design
* **Descripción:** Riesgos relacionados con defectos de diseño y arquitectura, con énfasis en el modelado de amenazas, patrones de diseño seguro y arquitecturas de referencia.
* **Métricas 2025:** 39 CWEs mapeadas | Max Incidence Rate: 22.18% | Avg Incidence Rate: 1.86% | Avg Weighted Exploit: 6.96 | Avg Weighted Impact: 4.05 | Max Coverage: 88.76% | Avg Coverage: 35.18% | Total Occurrences: 729,882 | Total CVEs: 7,647.
* **CWEs incluidas:**
  * `CWE-209`: Generación de mensaje de error que contiene información confidencial.
  * `CWE-256`: Almacenamiento desprotegido de credenciales.
  * `CWE-501`: Violación de límites de confianza.
  * `CWE-522`: Credenciales insuficientemente protegidas.
* **¿Soy vulnerable?**
  * Falta de gestión de requisitos y recursos, o ausencia de requisitos de seguridad definidos.
  * El diseño seguro no forma parte de la cultura ni de la metodología (no se determinan flujos correctos ni estados de falla).
  * El ciclo de vida de desarrollo no incorpora seguridad desde el inicio.
* **¿Cómo prevenirlo?**
  * Establecer y usar un ciclo de vida de desarrollo seguro (SSDLC).
  * Utilizar patrones de diseño seguros y modelado de amenazas.
  * Escribir pruebas unitarias y de integración para validar que los flujos críticos resistan el modelo de amenazas.
  * Mantener segregación en las capas de sistema y de red.
  * Limitar el consumo de recursos por usuario o servicio.
* **Ejemplo de escenario de ataque:**
  * *Vulnerabilidad:* Flujos de recuperación de credenciales basados en "preguntas y respuestas" secretas. Están prohibidos por NIST SP 800-63B, OWASP ASVS y OWASP Top 10 porque más de una persona puede conocer las respuestas; deben eliminarse y reemplazarse por un diseño seguro.

---

### A07:2025 – Authentication Failures
* **Descripción:** Engloba todos los problemas relacionados con cómo la aplicación identifica al usuario y verifica que realmente es quien dice ser.
* **Métricas 2025:** 36 CWEs mapeadas | Max Incidence Rate: 15.80% | Avg Incidence Rate: 2.92% | Avg Weighted Exploit: 7.69 | Avg Weighted Impact: 4.44 | Max Coverage: 100.00% | Avg Coverage: 37.14% | Total Occurrences: 1,120,673 | Total CVEs: 7,147.
* **CWEs incluidas:**
  * `CWE-287`: Autenticación incorrecta.
  * `CWE-297`: Validación incorrecta del certificado.
  * `CWE-384`: Fijación de sesión (*Session Fixation*).
* **¿Soy vulnerable?**
  * Permite ataques automatizados como fuerza bruta o *credential stuffing*.
  * Permite contraseñas predeterminadas, débiles o conocidas (`Password1`, `admin/admin`).
  * Utiliza procesos débiles de recuperación de credenciales (como respuestas basadas en el conocimiento).
  * Almacena contraseñas en texto plano, cifradas de forma reversible o con *hashes* débiles.
  * No invalida correctamente los identificadores de sesión.
* **¿Cómo prevenirlo?**
  * Implementar autenticación multifactor (MFA) siempre que sea posible.
  * No desplegar con credenciales predeterminadas (especialmente cuentas administrativas).
  * Alinear las políticas de longitud, complejidad y rotación de contraseñas con **NIST SP 800-63B**.
  * Proteger rutas de registro, recuperación de credenciales y APIs contra ataques de enumeración de cuentas.
* **Ejemplo de escenario de ataque (Credential Stuffing):**
  * Uso automatizado de listas de usuarios y contraseñas filtradas en otros sitios web para acceder a cuentas donde los usuarios reutilizan sus credenciales.

---

### A08:2025 – Software or Data Integrity Failures
* **Descripción:** Uno de los impactos ponderados más altos. Se relaciona con el código y la infraestructura que no protegen contra violaciones de integridad.
* **Métricas 2025:** 14 CWEs mapeadas | Max Incidence Rate: 8.98% | Avg Incidence Rate: 2.75% | Avg Weighted Exploit: 7.11 | Avg Weighted Impact: 4.79 | Max Coverage: 78.52% | Avg Coverage: 45.49% | Total Occurrences: 501,327 | Total CVEs: 3,331.
* **CWEs incluidas:**
  * `CWE-829`: Inclusión de funcionalidad no confiable.
  * `CWE-494`: Descarga de código sin verificación de integridad.
  * `CWE-502`: Deserialización de datos no confiables.
* **¿Soy vulnerable?**
  * Dependencia de complementos, bibliotecas o módulos desde fuentes, repositorios o CDNs no confiables.
  * Pipelines CI/CD inseguros que permiten acceso no autorizado o inserción de código malicioso.
  * Actualizaciones automáticas descargadas sin verificación de integridad.
* **¿Cómo prevenirlo?**
  * Utilizar firmas digitales para verificar que el software o los datos provienen de la fuente esperada y no fueron alterados.
  * Consumir únicamente repositorios de confianza y verificar vulnerabilidades conocidas.
  * Implementar revisiones de cambios de código y configuración.
  * Asegurar la configuración y el control de acceso del pipeline CI/CD.
* **Ejemplo de escenario de ataque:**
  * *Update sin firma (`CWE-502`):* Routers domésticos, decodificadores y firmware de dispositivos que aplican actualizaciones sin validar firmas digitales.

---

### A09:2025 – Security Logging & Alerting Failures
* **Descripción:** Fallas en el registro de eventos de seguridad y en la generación de alertas oportunas ante incidentes.
* **Métricas 2025:** 5 CWEs mapeadas | Max Incidence Rate: 11.33% | Avg Incidence Rate: 3.91% | Avg Weighted Exploit: 7.19 | Avg Weighted Impact: 2.65 | Max Coverage: 85.96% | Avg Coverage: 46.48% | Total Occurrences: 260,288 | Total CVEs: 723.
* **CWEs incluidas:**
  * `CWE-778`: Logging insuficiente.
  * `CWE-223`: Omisión de información relevante para la seguridad.
  * `CWE-532`: Inserción de información confidencial en el archivo de registro.
* **¿Soy vulnerable?**
  * No se registran eventos auditables (inicios de sesión exitosos/fallidos, transacciones de alto valor).
  * Advertencias y errores generan mensajes inexistentes, inadecuados o poco claros.
  * Los registros no se supervisan ni activan alertas ante pruebas de penetración o ataques activos.
* **¿Cómo prevenirlo?**
  * Registrar fallos de inicio de sesión, control de acceso y validación de entrada con suficiente contexto de usuario.
  * Generar registros en formatos estructurados consumibles por soluciones SIEM / gestión de logs.
  * Codificar correctamente los datos de registro (prevenir *Log Injection*).
  * Establecer monitoreo y alertas efectivas en DevSecOps para detectar y responder rápidamente.
* **Ejemplo de escenario de ataque:**
  * *Filtración de datos en Ecuador (VPNMentor, 2019):* Exposición pública en un servidor sin protección de una base de datos con ~20.8 millones de registros de ciudadanos (datos personales, familiares, financieros y vehiculares) detectada externamente por falta de monitoreo y control.

---

### A10:2025 – Manejo de Excepciones (*Improper Handling of Exceptional Conditions*)
* **Descripción:** Ocurre cuando la aplicación no controla adecuadamente los errores, excepciones o límites de recursos, dejando el sistema en un estado inseguro (ej. conceder acceso tras un error de autorización o revelar detalles internos).
* **Métricas 2025:** 24 CWEs mapeadas | Max Incidence Rate: 20.67% | Avg Incidence Rate: 2.95% | Avg Weighted Exploit: 7.11 | Avg Weighted Impact: 3.81 | Max Coverage: 100.00% | Avg Coverage: 37.95% | Total Occurrences: 769,581 | Total CVEs: 3,416.
* **CWEs incluidas:**
  * `CWE-209`: Mensajes de error con información sensible.
  * `CWE-636`: No fallar de forma segura (*fail-open*).
  * `CWE-755`: Manejo impropio de condiciones excepcionales.
* **¿Soy vulnerable?**
  * Los mensajes de error muestran trazas de pila (*stack traces*), consultas o rutas internas.
  * Un fallo de autenticación o autorización deja la sesión abierta.
  * Peticiones sin límite agotan los recursos del servidor.
  * El código tiene bloques `catch` vacíos o continúa ejecutándose tras un error.
  * No se prueba el comportamiento ante fallos de dependencias externas.
* **¿Cómo prevenirlo?**
  * Definir un estado seguro por defecto: ante la duda, denegar (*fail-closed*).
  * Mostrar mensajes genéricos al usuario y registrar el detalle técnico únicamente en el servidor.
  * Manejar cada excepción de forma explícita con acciones concretas.
  * Usar transacciones con reversión (*rollback*) para evitar operaciones a medias.
  * Probar escenarios de error y fallas de dependencias de forma automatizada.
* **Ejemplo de escenario de ataque:**
  * *`CVE-2025-47813` (Wing FTP Server < 7.4.4):* Al enviar una cookie `UID` excesivamente larga a `loginok.html`, el servidor responde con un error que expone la ruta completa de instalación de la aplicación. *Solución:* Actualizar a la versión 7.4.4 o superior.

---

## 3. Actividad de Refuerzo
* **Dinámica:** Navegación a modo "libro abierto" en el proyecto **OWASP Top 10:2025** (`https://owasp.org/`) para investigar y responder preguntas técnicas sobre las categorías.

---

## 4. Vectores de Ataque y Tendencias (*Verizon DBIR 2026*)

### Conceptos Fundamentales
* **Vector de ataque:** Camino, método o vía específica utilizada para llevar a cabo un ataque.
* **Incidente:** Cualquier evento de seguridad que compromete la integridad, disponibilidad o confidencialidad de un sistema.
* **Brecha (*Breach*):** Incidente donde información confidencial fue vista o extraída por alguien no autorizado.
* **Vector inicial de acceso:** Primer paso o punto de entrada utilizado por el atacante.
* **Patrón de incidente:** Grupo de incidentes que comparten una misma dinámica (actor, método y activo afectado).

### Principales Vectores de Ataque
1. **Explotación de vulnerabilidades (31%):** Aprovechar fallos de software o configuración sin parchear.
2. **Phishing (16%):** Correos o mensajes falsos para engañar a la víctima.
3. **Abuso de credenciales (13%):** Uso de usuarios y contraseñas robadas mediante phishing, filtraciones o malware.
4. **Pretexting (6%):** Construcción de escenarios falsos de confianza para manipular a la víctima.
5. **Puerta trasera o C2 (*Backdoor / Command & Control*):** Malware que mantiene acceso remoto oculto.
6. **Fuerza bruta:** Prueba masiva de combinaciones de contraseñas.

### Relación entre Vectores (DBIR 2026) y OWASP Top 10:2025
| Vector (DBIR 2026) | Categoría OWASP Top 10:2025 | Relación |
| :--- | :--- | :--- |
| Explotación de vulnerabilidades | **A03** Fallos en la cadena de suministro de software | Componentes con fallos conocidos o sin parchear como vía de entrada. |
| Explotación de vulnerabilidades | **A05** Inyección | Casos típicos como SQL Injection. |
| Abuso de credenciales | **A07** Fallos de autenticación | Contraseñas débiles, falta de MFA y sesiones mal gestionadas. |
| Fuerza bruta y volcado de contraseñas | **A07** Fallos de autenticación | Aprovechamiento de contraseñas débiles o reutilizadas. |
| Escritorio remoto, VPN y RDP mal configurados | **A02** Configuración de seguridad incorrecta | Servicios de acceso remoto expuestos innecesariamente o con valores por defecto. |
| Abuso de privilegios | **A01** Control de acceso roto | Usuarios que acceden a datos o funciones fuera de sus permisos. |
| Malware y ransomware | **A08** Fallos de integridad de software y datos | Ingreso mediante actualizaciones o componentes no verificados. |
| Activos perdidos o robados | **A04** Fallos criptográficos | Si los datos del dispositivo no están cifrados, la pérdida se convierte en brecha. |

### Estadísticas y Evolución (2020–2026)
* **Técnicas asistidas por IA Generativa como acceso inicial ($n=837$):** Phishing (44%), Exploit (32%), Abuso de credenciales (21%), Terceros (3.0%).
* **Tendencia en brechas ($n=22,624$, 2026):** *System Intrusion* lidera con más del 60%, seguido por *Social Engineering* (~17%), *Basic Web Application Attacks* (~10%) y *Miscellaneous Errors* (~8%).

---

## 5. Cierre y Síntesis de la Unidad 1
Recorrido completo de los temas abordados en la Unidad 1:
1. **Introducción** (Arquitectura web, Tríada CIA, Seguridad de la Información vs. Ciberseguridad vs. ICT Security, Defensa en Profundidad).
2. **Propiedades del software seguro** (Confidencialidad, Integridad, Disponibilidad, Trazabilidad y No Repudio).
3. **Principios del diseño seguro de aplicaciones** (8 principios fundamentales).
4. **Casos de Estudio** (*2026 GenAI Code Security Report* de Veracode, Incidente *CrowdStrike* y Criptografía Post-Cuántica).
5. **Controles Proactivos OWASP** (OWASP Top 10:2025 A01–A10, CWE y CVE).
6. **Explotación y Talleres Prácticos** (A01 Broken Access Control, A02 Security Misconfiguration / XML Bomb y A05 Injection / SQLi / XSS).