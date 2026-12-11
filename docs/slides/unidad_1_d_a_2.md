# UNIDAD 1 - DÍA 2
**Universidad Politécnica Salesiana - Ecuador**  
**Maestría en Software** | *Diseño y Desarrollo de Software Seguro (Quinta Cohorte)*

---

## 1. Resumen del Día 1
* La seguridad no debe abordarse de manera aislada, sino como un conjunto integrado.
* **Información:** Datos que tienen algún significado.
* **Seguridad de la información:** Protege la información sin importar su forma (digital, impresa, física).
* **Ciberseguridad:** Protege aquello que es vulnerable a través de las TIC.
* **Seguridad de las TIC:** Protege la tecnología y lo que esta almacena o procesa en entornos empresariales/institucionales.
* **LLMs y Seguridad:** Generan código funcional que compila, pero introducen vulnerabilidades; resuelven mejor patrones aislados que fallos dependientes del contexto.
* **Defensa en Profundidad:** Múltiples capas de seguridad alrededor de los activos críticos.
* **Propiedades del software:** Confidencialidad, Integridad, Disponibilidad, Trazabilidad y No Repudio.

---

## 2. Principios del Diseño Seguro de Aplicaciones
1. **Minimizar el área de ataque:** Deshabilitar módulos o componentes innecesarios. No todas las funcionalidades deben ser públicas.
2. **Seguridad por defecto:** Facilitar configuración de seguridad predeterminada que brinde una experiencia segura.
3. **Privilegios mínimos:** Usuarios y procesos con privilegios mínimos para completar sus tareas.
4. **Validación de datos de entrada:** No confiar en los datos que el usuario, infraestructura, entidades externas o bases de datos puedan proporcionar.
5. **Defensa en profundidad:** Controles de defensa en cada una de las capas y subsistemas de la aplicación.
6. **Control seguro de errores:** Ante un error, el sistema se mantiene en un estado seguro. Controlar las respuestas y no mostrar información de cómo ha sido desarrollada la aplicación.
7. **Separación de funciones:** Separación de funciones y privilegios entre los distintos perfiles.
8. **Evitar la seguridad por oscuridad:** La seguridad no debe basarse exclusivamente en mantener detalles ocultos; requiere buen diseño, control de acceso y auditorías periódicas.

---

## 3. Caso de Estudio 2: CrowdStrike
* Analizar causa e impacto del incidente.
* Identificar las propiedades de ciberseguridad que se vieron afectadas.
* Identificar los principios de diseño seguro que no se cumplieron a cabalidad.

---

## 4. El Surgimiento del Vibe Coding y el Desarrollo Seguro
* **Definición:** Construir software describiendo lo que se quiere en lenguaje natural para que la IA genere el código (*prompt-driven development*).
* **Herramientas:** Cursor, ChatGPT con Code Interpreter, Claude, GitHub Copilot.
* **Riesgos:**
  * Código generado por IA que suena correcto, se ve correcto y funciona, pero no necesariamente es seguro ni está correctamente fundamentado.
  * El código se construye sobre patrones estadísticos, no sobre conocimiento contextual.
  * Personas sin formación técnica pueden generar código, amplificando el riesgo.
* *Fuente: Taimur Ijlal (2025), The Secure Vibe Coding Handbook.*

### Comparativa de Seguridad en Modelos LLM (*2026 GenAI Code Security Report - Veracode*)
> *"Que un modelo esté optimizado para escribir código más rápido no significa que lo escriba de forma más segura."*

| Modelo | Security Pass Rate | Syntax Pass Rate |
| :--- | :---: | :---: |
| Anthropic: Claude Opus 5.5 | 73% | 100% |
| OpenAI: GPT-6-Sol | 73% | 100% |
| Anthropic: Claude Sonnet 5.5 | 72% | 99% |
| OpenAI: GPT-5.6-Sol | 70% | 100% |
| xAI: Grok 4.7 | 69% | 100% |
| Alibaba: Qwen 3.8-Max-0902 | 68% | 100% |
| Anthropic: Claude Sonnet 5 | 66% | 100% |
| Z-AI: GLM 5.3 | 64% | 100% |
| Google: Gemini 3.8 Flash | 62% | 100% |
| Google: Gemini 3.7 Flash | 60% | 100% |
| DeepSeek: DeepSeek V4 Pro | 59% | 100% |
| Moonshot AI: Kimi K3 | 58% | 100% |
| xAI: Grok 4.6 | 58% | 100% |
| MiniMax: MiniMax M3 | 56% | 100% |
| Alibaba: Qwen 3.7-Max | 50% | 100% |
| Writer: Palmyra X5 | 50% | 91% |
| Amazon: Nova 2 Lite | 44% | 100% |

---

## 5. Aspectos Fundamentales y Tipos de Controles
### Asimetría Defensa vs. Atacante
* Quien defiende debe proteger todos los puntos; el atacante seleccionará solo uno: el más débil.
* Los encargados de la defensa procuran defenderse de ataques conocidos; el atacante probará nuevas formas.
* Quien defiende debe estar en constante estado de vigilancia.
* El defensor debe respetar las reglas; el atacante no.

### Tipos de Controles
1. **Controles preventivos:** Evitar que una amenaza se materialice *(ej. firewalls, políticas de seguridad, cifrado de datos, autenticación fuerte, capacitación)*.
2. **Controles de detección:** Identificar y responder a las amenazas una vez que han ocurrido *(ej. IDS, análisis de logs, monitoreo continuo, análisis forense)*.
3. **Controles proactivos:** Anticiparse a posibles amenazas y mitigar riesgos antes de que se conviertan en problemas, probando componentes continuamente mientras se desarrollan *(ej. pruebas de penetración, análisis de vulnerabilidades, políticas)*.

---

## 6. Controles Proactivos OWASP y Taxonomía
* **OWASP (Open Web Application Security Project):** Fundación sin fines de lucro que trabaja para mejorar la seguridad del software (`https://owasp.org/`).
* **OWASP Top 10:** Categoría de riesgo que agrupa la causa raíz *(ej. A05 Injection)* — indica **dónde** están los riesgos.
* **CWE (Common Weakness Enumeration):** Debilidad técnica concreta en el código o diseño *(ej. CWE-89, SQL Injection)* — explica **qué** falló.
* **CVE (Common Vulnerabilities and Exposures):** Caso real de vulnerabilidad en un producto específico *(ej. CVE-2024-5184: Prompt Injection en EmailGPT)* — muestra el **impacto real**.

### Comparativa OWASP Top 10: 2021 vs. 2025
| OWASP 2021 | OWASP 2025 | Cambio |
| :--- | :--- | :--- |
| A01 Control de acceso roto | A01 Control de acceso roto | Se mantiene en #1; absorbe SSRF |
| A02 Fallos criptográficos | A04 Fallos criptográficos | Baja de #2 a #4 |
| A03 Inyección | A05 Inyección | Baja de #3 a #5 |
| A04 Diseño inseguro | A06 Diseño inseguro | Baja de #4 a #6 |
| A05 Configuración de seguridad incorrecta | A02 Configuración de seguridad incorrecta | Sube de #5 a #2 |
| A06 Componentes vulnerables y desactualizados | A03 Fallos en la cadena de suministro de software | Se amplía y sube a #3 |
| A07 Fallos de identificación y autenticación | A07 Fallos de autenticación | Mismo puesto; nombre simplificado |
| A08 Fallos de integridad de software y datos | A08 Fallos de integridad de software y datos | Mismo puesto |
| A09 Fallos de registro y monitoreo | A09 Fallos de registro y alertas | Mismo puesto; énfasis en alertas |
| A10 Server-Side Request Forgery (SSRF) | *(Integrado en A01)* | Se integra en A01 |
| *(Nueva)* | A10 Manejo incorrecto de condiciones excepcionales | Categoría nueva |

### Tres Cambios Clave de la Edición 2025
1. **Cadena de suministro (A03):** Controlar de dónde vienen librerías, herramientas de construcción y actualizaciones.
2. **Manejo de excepciones (A10):** Nueva categoría que revisa errores que dejan el sistema abierto o revelan información interna.
3. **Configuración y consolidación:** Configuración de seguridad incorrecta sube al #2 y SSRF se integra en control de acceso (A01).

---

## 7. A01:2025 – Broken Access Control (Incluye SSRF)
* **Métricas 2025:** 40 CWEs mapeadas | Max Incidence Rate: 20.15% | Avg Incidence Rate: 3.74% | Total Occurrences: 1,839,701 | Total CVEs: 32,654.
* **CWEs destacadas:**
  * `CWE-200`: Exposición de información confidencial a un actor no autorizado.
  * `CWE-201`: Inserción de información confidencial en datos enviados.
  * `CWE-352`: Falsificación de solicitudes entre sitios (CSRF).
  * `CWE-918`: Falsificación de solicitudes del lado del servidor (SSRF).
* **Indicadores de vulnerabilidad:** Violación de mínimo privilegio, bypass de chequeos, ver/editar cuenta ajena (IDOR), APIs sin control en `POST`/`PUT`/`DELETE`, escalamiento de privilegios, manipulación de metadatos y CORS mal configurado.
* **Prevención:** Denegar por defecto, mecanismos reutilizables de control de acceso, deshabilitar listado de directorios, registrar fallas y alertar, e invalidar identificadores de sesión en el servidor al hacer logout.
* **Ejemplos de código:**
  * *Vulnerable (Roles codificados en duro):*
    ```java
    if (user.hasRole("ADMIN") || user.hasRole("MANAGER")) {
        deleteAccount();
    }
    ```
  * *Recomendado (Permisos granulares):*
    ```java
    if (user.hasAccess("DELETE_ACCOUNT")) {
        deleteAccount();
    }
    ```

### SSRF (CWE-918) dentro de A01:2025
* El servidor accede a recursos internos o externos que el usuario no debería alcanzar.
* **Vectores comunes de ataque:**
  * `http://127.0.0.1/admin`: Paneles de administración locales.
  * `http://192.168.1.10:8080`: Servicios de red interna no expuestos a Internet.
  * `http://169.254.169.254/latest/meta-data/`: Servicio de metadatos de nube (AWS, GCP, Azure) para obtener credenciales temporales.
  * `file:///etc/passwd`: Lectura de archivos locales si la librería acepta el esquema `file://`.
* **Mitigación:** Crear una lista de permitidos (*allowlist*) con dominios confiables y realizar una verificación estricta sensible a mayúsculas/minúsculas.

### Taller Práctico: Explotar Broken Access Control (TicTacToe)
* Uso de entorno `secDevLabs` (`owasp-top10-2021-apps/a1/tictactoe`).
* Explotación vía `curl` consultando (`GET /statistics/data?user=userLilian2`) y alterando resultados (`POST /game-data-binary`) de otro usuario utilizando la cookie de sesión JWT de `userLilian1`.