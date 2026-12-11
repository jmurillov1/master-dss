# OWASP Application Security Verification Standard (ASVS) — Version 5.0.0
**Fecha de publicación:** Mayo 2025  
**Licencia:** Creative Commons Attribution-ShareAlike 4.0 International License (CC BY-SA 4.0)  
**Project Leads:** Elar Lang, Josh C Grossman, Jim Manico, Daniel Cuthbert

---

## Introducción y Alcance
El **Application Security Verification Standard (ASVS)** define un conjunto de ~345–350 requisitos de seguridad verificables organizados en **17 capítulos**, diseñados para ayudar a arquitectos, desarrolladores, evaluadores (*testers*), profesionales de seguridad y compradores a definir, construir, probar y verificar aplicaciones y servicios web seguros.

### Pilares del Alcance
* **Application:** El producto de software en desarrollo (incluyendo componentes que procesan tráfico HTTP como WAFs, balanceadores de carga o *proxies*). Excluye infraestructura externa como DNS o copias de seguridad externas.
* **Security:** Cada requisito debe tener un impacto demostrable en la seguridad (reducir probabilidad o impacto de riesgo).
* **Verification:** Todo requisito debe ser verificable mediante un resultado binario (`Pass` / `Fail`).
* **Standard:** Define **qué** objetivo de seguridad lograr (requisitos obligatorios con *"must"*), dejando el **cómo** implementarlo a proyectos complementarios como *OWASP Cheat Sheet Series* o *Web Security Testing Guide (WSTG)*.
* **Decisiones de Seguridad Documentadas:** Cada capítulo inicia con requisitos de documentación que permiten adaptar reglas específicas de negocio y facilitar la verificación posterior.

### Niveles de Verificación (ASVS 5.0)
| Nivel | Cobertura Aprox. | Propósito y Perfil de Riesgo |
| :--- | :---: | :--- |
| **Level 1 (L1)** | ~20% (70 reqs) | Primera capa de defensa crítica contra ataques comunes; barrera de entrada accesible. |
| **Level 2 (L2)** | ~70% (L1 + ~50%) | Estándar recomendado para la mayoría de aplicaciones; protecciones más complejas y defensa en profundidad. |
| **Level 3 (L3)** | 100% (L1 + L2 + ~30%) | Máximo nivel de aseguramiento para aplicaciones críticas (banca, salud, infraestructura crítica). |

*Formato de referencia recomendado:* `v5.0.0-<capítulo>.<sección>.<requisito>` (ej. `v5.0.0-1.2.5`).

---

## V1: Encoding and Sanitization
*Objetivo:* Prevenir vulnerabilidades de interpretación de datos no confiables mediante APIs seguras (consultas parametrizadas, *auto-escaping*), codificación contextual y sanitización.

### V1.1 Encoding and Sanitization Architecture
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **1.1.1** | Decodificar o desescapar entradas a forma canónica una sola vez, únicamente cuando se espere dicho formato y antes de cualquier validación o sanitización. | **2** |
| **1.1.2** | Realizar codificación y escape de salida como paso final antes de ser consumido por el intérprete destino (o por el propio intérprete). | **2** |

### V1.2 Injection Prevention
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **1.2.1** | Codificar salidas para HTTP, HTML o XML según el contexto exacto (elementos, atributos, comentarios, CSS, cabeceras HTTP). | **1** |
| **1.2.2** | Codificar datos no confiables al construir URLs dinámicas (URL encoding / base64url) y permitir solo protocolos seguros (bloquear `javascript:`, `data:`). | **1** |
| **1.2.3** | Aplicar codificación/escape al construir contenido JavaScript o JSON dinámicamente. | **1** |
| **1.2.4** | Usar consultas parametrizadas, ORMs o *entity frameworks* para prevenir SQL, HQL, NoSQL y Cypher Injection (incluyendo procedimientos almacenados). | **1** |
| **1.2.5** | Proteger contra OS Command Injection usando llamadas parametrizadas al SO o codificación contextual de línea de comandos. | **1** |
| **1.2.6** | Proteger contra LDAP Injection mediante controles específicos. | **2** |
| **1.2.7** | Proteger contra XPath Injection mediante parametrización o consultas precompiladas. | **2** |
| **1.2.8** | Configurar procesadores LaTeX de forma segura (sin `-shell-escape`) y con *allowlist* de comandos. | **2** |
| **1.2.9** | Escapar caracteres especiales en expresiones regulares para evitar interpretación como metacaracteres. | **2** |
| **1.2.10** | Proteger contra CSV/Formula Injection siguiendo RFC 4180 y escapando con comilla simple los caracteres iniciales `=`, `+`, `-`, `@`, `\t`, `\0`. | **3** |

### V1.3 Sanitization
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **1.3.1** | Sanitizar toda entrada HTML no confiable (ej. editores WYSIWYG) usando librerías reconocidas (ej. DOMPurify). | **1** |
| **1.3.2** | Evitar `eval()` o ejecución dinámica de código (ej. SpEL); si es inevitable, sanitizar estrictamente las entradas. | **1** |
| **1.3.3** | Sanitizar datos antes de pasarlos a contextos peligrosos (permitir solo caracteres seguros y truncar longitud excesiva). | **2** |
| **1.3.4** | Validar o sanitizar contenido SVG proporcionado por usuarios para eliminar *scripts* y `foreignObject`. | **2** |
| **1.3.5** | Sanitizar o deshabilitar contenido expresivo de usuario como Markdown, hojas CSS/XSL o BBCode. | **2** |
| **1.3.6** | Proteger contra SSRF validando datos contra una *allowlist* de protocolos, dominios, rutas y puertos antes de invocar servicios externos. | **2** |
| **1.3.7** | Proteger contra Server-Side Template Injection (SSTI) evitando construir plantillas desde entradas no confiables. | **2** |
| **1.3.8** | Sanitizar entradas antes de consultas JNDI y configurar JNDI de forma segura. | **2** |
| **1.3.9** | Sanitizar contenido antes de enviarlo a *memcache*. | **2** |
| **1.3.10** | Sanitizar cadenas de formato (*format strings*) antes de procesarlas. | **2** |
| **1.3.11** | Sanitizar entradas de usuario antes de pasarlas a sistemas de correo (prevención de SMTP/IMAP Injection). | **2** |
| **1.3.12** | Asegurar que las expresiones regulares eviten *backtracking* exponencial y sanitizar entradas para mitigar ReDoS. | **3** |

### V1.4 Memory, String, and Unmanaged Code
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **1.4.1** | Usar manejo seguro de cadenas, copias de memoria y aritmética de punteros para prevenir desbordamientos de pila, búfer o *heap*. | **2** |
| **1.4.2** | Aplicar validación de signo, rango y entrada para prevenir *integer overflows*. | **2** |
| **1.4.3** | Liberar memoria asignada dinámicamente y anular punteros para prevenir *dangling pointers* y *use-after-free*. | **2** |

### V1.5 Safe Deserialization
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **1.5.1** | Configurar *parsers* XML de forma restrictiva deshabilitando entidades externas para prevenir XXE. | **1** |
| **1.5.2** | Aplicar *allowlists* de tipos de objetos permitidos al deserializar datos no confiables y prohibir mecanismos inseguros. | **2** |
| **1.5.3** | Garantizar consistencia entre distintos *parsers* del mismo tipo de dato (JSON, XML, URL) y codificación de caracteres para evitar RFI/SSRF o fallos de interoperabilidad. | **3** |

---

## V2: Validation and Business Logic
*Objetivo:* Asegurar que las entradas cumplan las expectativas de negocio, los flujos secuenciales no puedan omitirse y existan controles anti-automatización.

### V2.1 Validation and Business Logic Documentation
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **2.1.1** | Documentar reglas de validación de entrada para verificar formatos esperados (tarjetas, correos, teléfonos, formatos internos). | **1** |
| **2.1.2** | Documentar cómo validar la coherencia lógica y contextual entre datos combinados (ej. coincidencia de barrio y código postal). | **2** |
| **2.1.3** | Documentar límites y validaciones de lógica de negocio por usuario y de forma global en toda la aplicación. | **2** |

### V2.2 Input Validation
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **2.2.1** | Validar entradas mediante validación positiva (*allowlists* de valores, patrones y rangos). En L1 enfocado a decisiones críticas de seguridad/negocio; en L2+ para todas las entradas. | **1** |
| **2.2.2** | Ejecutar la validación de entrada en una capa de servicio confiable (nunca confiar únicamente en validación del lado cliente). | **1** |
| **2.2.3** | Verificar que las combinaciones de datos relacionados sean razonables según las reglas predefinidas. | **2** |

### V2.3 Business Logic Security
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **2.3.1** | Procesar flujos de lógica de negocio para un mismo usuario únicamente en el orden secuencial esperado y sin omitir pasos. | **1** |
| **2.3.2** | Implementar los límites de lógica de negocio documentados. | **2** |
| **2.3.3** | Utilizar transacciones a nivel de lógica de negocio (éxito completo o *rollback* al estado anterior). | **2** |
| **2.3.4** | Implementar bloqueos (*locking*) a nivel de lógica de negocio para evitar reservas duplicadas de recursos limitados. | **2** |
| **2.3.5** | Exigir aprobación multiusuario (*maker-checker*) para flujos críticos o de alto valor (grandes transferencias, contratos, anulaciones de seguridad). | **3** |

### V2.4 Anti-automation
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **2.4.1** | Implementar controles anti-automatización contra llamadas excesivas que provoquen exfiltración, agotamiento de cuotas o DoS. | **2** |
| **2.4.2** | Exigir tiempos humanos realistas en flujos de negocio para evitar envíos excesivamente rápidos. | **3** |

---

## V3: Web Frontend Security
*Objetivo:* Proteger aplicaciones basadas en navegador contra XSS, CSRF, secuestro de sesión en cookies, *clickjacking* y abuso de orígenes.

### V3.1 Web Frontend Security Documentation
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **3.1.1** | Documentar las características de seguridad requeridas en navegadores (HTTPS, HSTS, CSP) y el comportamiento ante navegadores no compatibles. | **3** |

### V3.2 Unintended Content Interpretation
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **3.2.1** | Evitar que el navegador renderice respuestas HTTP en un contexto incorrecto (validar cabeceras `Sec-Fetch-*`, usar `CSP sandbox` o `Content-Disposition: attachment`). | **1** |
| **3.2.2** | Mostrar contenido textual usando funciones seguras del DOM (`createTextNode`, `textContent`) en lugar de interpretación HTML. | **1** |
| **3.2.3** | Prevenir *DOM clobbering* en JavaScript mediante declaraciones explícitas, tipado estricto y aislamiento de espacios de nombres. | **3** |

### V3.3 Cookie Setup
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **3.3.1** | Establecer el atributo `Secure` en las cookies y usar el prefijo `__Secure-` (si no se usa `__Host-`). | **1** |
| **3.3.2** | Configurar `SameSite` según el propósito de la cookie para mitigar CSRF y ataques de superposición de interfaz. | **2** |
| **3.3.3** | Usar el prefijo `__Host-` en cookies salvo que deban compartirse explícitamente con otros *hosts*. | **2** |
| **3.3.4** | Marcar cookies sensibles (como tokens de sesión) con `HttpOnly` y transmitirlas exclusivamente vía `Set-Cookie`. | **2** |
| **3.3.5** | Asegurar que la longitud combinada de nombre y valor de una cookie no supere los 4096 bytes. | **3** |

### V3.4 Browser Security Mechanism Headers
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **3.4.1** | Incluir `Strict-Transport-Security` (HSTS) en todas las respuestas con `max-age` mínimo de 1 año (en L2+ incluir subdominios). | **1** |
| **3.4.2** | Configurar `Access-Control-Allow-Origin` con un valor fijo o validado contra *allowlist* de orígenes confiables (si se usa `*`, no devolver datos sensibles). | **1** |
| **3.4.3** | Incluir `Content-Security-Policy` (CSP) con `object-src 'none'`, `base-uri 'none'` y *allowlist* o *nonces*/*hashes* (obligatorio *nonces*/*hashes* por respuesta en L3). | **2** |
| **3.4.4** | Incluir `X-Content-Type-Options: nosniff` en todas las respuestas HTTP. | **2** |
| **3.4.5** | Configurar `Referrer-Policy` para evitar fugas de URLs o parámetros sensibles hacia terceros. | **2** |
| **3.4.6** | Usar la directiva `frame-ancestors` de CSP en cada respuesta HTTP para controlar el embebido en *frames* (no depender solo de `X-Frame-Options`). | **2** |
| **3.4.7** | Especificar un destino de reporte de violaciones en la cabecera CSP. | **3** |
| **3.4.8** | Incluir `Cross-Origin-Opener-Policy` (`same-origin` o `same-origin-allow-popups`) en respuestas HTML para prevenir *tabnabbing*. | **3** |

### V3.5 Browser Origin Separation
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **3.5.1** | Validar el origen de peticiones sensibles mediante tokens anti-CSRF o cabeceras personalizadas no incluidas en la *safelist* de CORS si no se usa *CORS preflight*. | **1** |
| **3.5.2** | Si se confía en *CORS preflight*, impedir que las operaciones sensibles puedan invocarse mediante peticiones simples que omitan el *preflight*. | **1** |
| **3.5.3** | Usar métodos HTTP apropiados (`POST`, `PUT`, `PATCH`, `DELETE`) para operaciones sensibles (nunca `GET`/`HEAD`/`OPTIONS`) o validar estrictamente `Sec-Fetch-*`. | **1** |
| **3.5.4** | Alojar aplicaciones independientes en distintos *hostnames* para aprovechar el aislamiento de *Same-Origin Policy*. | **2** |
| **3.5.5** | Descartar mensajes recibidos vía `postMessage` si el origen no es confiable o la sintaxis es inválida. | **2** |
| **3.5.6** | Deshabilitar JSONP en toda la aplicación para prevenir Cross-Site Script Inclusion (XSSI). | **3** |
| **3.5.7** | No incluir datos que requieran autorización dentro de archivos JavaScript estáticos/dinámicos (prevención de XSSI). | **3** |
| **3.5.8** | Proteger recursos autenticados mediante validación de `Sec-Fetch-*` o cabecera `Cross-Origin-Resource-Policy` (CORP). | **3** |

### V3.6 External Resource Integrity & V3.7 Other Browser Security Considerations
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **3.6.1** | Alojar recursos externos (CDN) solo si son estáticos, versionados y validados con **Subresource Integrity (SRI)**. | **3** |
| **3.7.1** | Usar únicamente tecnologías cliente soportadas (prohibido Flash, ActiveX, Silverlight, Java applets, NPAPI). | **2** |
| **3.7.2** | Permitir redirecciones automáticas externas únicamente hacia destinos en una *allowlist*. | **2** |
| **3.7.3** | Mostrar advertencia con opción de cancelar antes de redirigir al usuario fuera del dominio controlado. | **3** |
| **3.7.4** | Registrar el dominio principal en la lista pública **HSTS Preload**. | **3** |
| **3.7.5** | Aplicar el comportamiento documentado (advertir o bloquear) si el navegador carece de soporte de seguridad. | **3** |

---

## V4: API and Web Service
*Objetivo:* Asegurar servicios web, estructuras HTTP, GraphQL y WebSockets contra *request smuggling*, manipulación de cabeceras y abusos de consultas.

### V4.1 Generic Web Service Security
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **4.1.1** | Incluir `Content-Type` acorde al cuerpo real de cada respuesta HTTP junto con el parámetro `charset` seguro (ej. `UTF-8`). | **1** |
| **4.1.2** | Redirigir automáticamente HTTP a HTTPS solo en *endpoints* orientados a navegadores humanos; no hacerlo en APIs *machine-to-machine* para no ocultar fugas en claro. | **2** |
| **4.1.3** | Impedir que el usuario final pueda sobrescribir cabeceras añadidas por intermediarios (`X-Real-IP`, `X-Forwarded-*`, `X-User-ID`). | **2** |
| **4.1.4** | Permitir únicamente los métodos HTTP soportados explícitamente por la API y bloquear los demás. | **3** |
| **4.1.5** | Utilizar firmas digitales por mensaje para transacciones altamente sensibles o que atraviesen múltiples sistemas. | **3** |

### V4.2 HTTP Message Structure Validation
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **4.2.1** | Determinar los límites de mensajes HTTP según la versión del protocolo para evitar *HTTP Request Smuggling* (ignorar `Content-Length` si existe `Transfer-Encoding` en HTTP/1.x; validar longitud contra tramas `DATA` en HTTP/2 y HTTP/3). | **2** |
| **4.2.2** | Evitar conflictos entre `Content-Length` y el entramado del protocolo al generar mensajes HTTP. | **3** |
| **4.2.3** | No enviar ni aceptar cabeceras específicas de conexión (como `Transfer-Encoding`) en HTTP/2 o HTTP/3. | **3** |
| **4.2.4** | Rechazar peticiones HTTP/2 y HTTP/3 con secuencias CR (`\r`), LF (`\n`) o CRLF (`\r\n`) en cabeceras. | **3** |
| **4.2.5** | Validar longitud de URIs y cabeceras salientes para evitar errores DoS por exceso de tamaño. | **3** |

### V4.3 GraphQL & V4.4 WebSocket
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **4.3.1** | Aplicar *allowlist* de consultas, límite de profundidad, cantidad o análisis de costo en GraphQL para evitar DoS por consultas anidadas. | **2** |
| **4.3.2** | Deshabilitar consultas de introspección (*introspection*) de GraphQL en producción salvo que la API sea pública para terceros. | **2** |
| **4.4.1** | Utilizar WebSocket sobre TLS (`WSS`) para todas las conexiones WebSocket. | **1** |
| **4.4.2** | Validar la cabecera `Origin` contra una *allowlist* durante el *handshake* inicial de WebSocket. | **2** |
| **4.4.3** | Usar tokens dedicados que cumplan los requisitos de gestión de sesiones si no se usa la sesión estándar de la aplicación. | **2** |
| **4.4.4** | Obtener o validar los tokens dedicados de WebSocket a través de la sesión HTTPS previamente autenticada. | **2** |

---

## V5: File Handling
*Objetivo:* Mitigar riesgos derivados de carga, almacenamiento, descompresión y descarga de archivos (RCE, *Path Traversal*, *Zip Slip*, DoS).

### V5.1 Documentation & V5.2 File Upload and Content
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **5.1.1** | Documentar tipos de archivo permitidos, extensiones, tamaño máximo (incluyendo descomprimido) y manejo de archivos maliciosos. | **2** |
| **5.2.1** | Aceptar únicamente archivos cuyo tamaño pueda procesarse sin degradación de rendimiento ni DoS. | **1** |
| **5.2.2** | Validar que la extensión coincida con las permitidas y que el contenido real corresponda al tipo declarado (*magic bytes*, reescritura de imágenes, librerías especializadas). En L1 para archivos críticos; en L2+ para todos. | **1** |
| **5.2.3** | Verificar tamaño total descomprimido y cantidad máxima de archivos dentro de contenedores comprimidos (`zip`, `docx`, `odt`) antes de extraerlos. | **2** |
| **5.2.4** | Aplicar cuotas de tamaño y cantidad máxima de archivos por usuario. | **3** |
| **5.2.5** | Rechazar archivos comprimidos que contengan enlaces simbólicos (*symlinks*) salvo necesidad justificada con *allowlist*. | **3** |
| **5.2.6** | Rechazar imágenes que superen las dimensiones máximas en píxeles permitidas (prevención de *pixel flood*). | **3** |

### V5.3 File Storage & V5.4 File Download
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **5.3.1** | Impedir que archivos subidos por usuarios y almacenados en carpetas públicas se ejecuten como código en el servidor al solicitarse vía HTTP. | **1** |
| **5.3.2** | Generar rutas de archivo internamente o sanitizar estrictamente nombres enviados por el usuario para evitar *Path Traversal*, LFI, RFI y SSRF. | **1** |
| **5.3.3** | Ignorar rutas internas proporcionadas por el usuario durante descompresiones en servidor para prevenir *Zip Slip*. | **3** |
| **5.4.1** | Validar o ignorar nombres de archivo enviados por el usuario al descargar y especificar el nombre en `Content-Disposition`. | **2** |
| **5.4.2** | Codificar/sanitizar nombres de archivo servidos en cabeceras HTTP o adjuntos (siguiendo RFC 6266). | **2** |
| **5.4.3** | Escanear con antivirus los archivos provenientes de fuentes no confiables antes de servirlos. | **2** |

---

## V6: Authentication
*Objetivo:* Garantizar autenticación robusta resistente a suplantación, fuerza bruta, *credential stuffing* y compromiso de credenciales.

### V6.1 Documentation & V6.2 Password Security
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **6.1.1** | Documentar controles de *rate limiting*, anti-automatización y respuesta adaptativa contra *credential stuffing* y fuerza bruta sin permitir bloqueos maliciosos de cuentas. | **1** |
| **6.1.2** | Documentar una lista de palabras específicas del contexto (nombre de empresa, producto, roles) prohibidas en contraseñas. | **2** |
| **6.1.3** | Documentar todos los flujos de autenticación múltiples asegurando consistencia de controles y fortaleza. | **2** |
| **6.2.1** | Exigir contraseñas de al menos **8 caracteres** (se recomienda encarecidamente un mínimo de **15 caracteres**). | **1** |
| **6.2.2** | Permitir que los usuarios cambien su contraseña. | **1** |
| **6.2.3** | Exigir la contraseña actual y la nueva al realizar un cambio de contraseña. | **1** |
| **6.2.4** | Verificar las contraseñas nuevas contra al menos las **3,000 contraseñas más comunes**. | **1** |
| **6.2.5** | Permitir cualquier composición de caracteres sin exigir reglas obligatorias de mayúsculas, minúsculas, números o símbolos. | **1** |
| **6.2.6** | Usar campos `type=password` para enmascarar la entrada (permitiendo visualización temporal opcional). | **1** |
| **6.2.7** | Permitir la función de pegar (*paste*) y el uso de gestores de contraseñas externos. | **1** |
| **6.2.8** | Verificar la contraseña exactamente como la ingresa el usuario, sin truncamientos ni conversiones de mayúsculas/minúsculas. | **1** |
| **6.2.9** | Permitir contraseñas de al menos **64 caracteres** de longitud. | **2** |
| **6.2.10** | No exigir rotación periódica arbitraria de contraseñas (mantener validez salvo compromiso o cambio voluntario). | **2** |
| **6.2.11** | Bloquear el uso de la lista documentada de palabras específicas del contexto en contraseñas. | **2** |
| **6.2.12** | Verificar las contraseñas contra bases de datos de contraseñas filtradas (*breached passwords*). | **2** |

### V6.3 General Authentication Security & V6.4 Recovery
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **6.3.1** | Implementar controles contra *credential stuffing* y fuerza bruta según la documentación. | **1** |
| **6.3.2** | Eliminar o deshabilitar cuentas predeterminadas (`root`, `admin`, `sa`). | **1** |
| **6.3.3** | Exigir **Autenticación Multifactor (MFA)** en L2+. En L3, al menos un factor debe ser **autenticación basada en hardware** resistente a *phishing* con intención física del usuario (ej. llave FIDO). | **2** |
| **6.3.4** | Garantizar que no existan rutas de autenticación no documentadas y que todas apliquen la misma fortaleza. | **2** |
| **6.3.5** | Notificar a los usuarios ante intentos sospechosos de autenticación (ubicación inusual, fallo tras inactividad, éxito tras varios fallos). | **3** |
| **6.3.6** | Prohibir el uso de correo electrónico como factor único o secundario de autenticación. | **3** |
| **6.3.7** | Notificar al usuario tras cambios en sus datos de autenticación (restablecimiento de credenciales, cambio de correo/usuario). | **3** |
| **6.3.8** | Evitar la enumeración de usuarios válidos mediante mensajes de error, códigos HTTP o tiempos de respuesta en login, registro y recuperación. | **3** |
| **6.4.1** | Generar contraseñas iniciales o códigos de activación de forma aleatoria segura, con expiración rápida y cambio obligatorio tras el primer uso. | **1** |
| **6.4.2** | Prohibir pistas de contraseña (*password hints*) y preguntas secretas basadas en conocimiento. | **1** |
| **6.4.3** | Asegurar que el proceso de restablecimiento de contraseña olvidada no omita los mecanismos MFA habilitados. | **2** |
| **6.4.4** | Exigir el mismo nivel de prueba de identidad que en el registro inicial cuando un usuario pierde un factor MFA. | **2** |
| **6.4.5** | Enviar instrucciones de renovación con suficiente antelación antes de que expire un mecanismo de autenticación. | **3** |
| **6.4.6** | Permitir que administradores inicien el restablecimiento de contraseña de un usuario sin poder ver ni elegir la nueva contraseña. | **3** |

### V6.5 MFA, V6.6 Out-of-Band, V6.7 Cryptographic Auth & V6.8 IdP
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **6.5.1** | Garantizar que códigos de respaldo (*lookup secrets*), códigos OOB y TOTPs sean de un solo uso. | **2** |
| **6.5.2** | Almacenar *lookup secrets* con menos de 112 bits de entropía usando algoritmos lentos de *hashing* con *salt* de 32 bits. | **2** |
| **6.5.3** | Generar *lookup secrets*, códigos OOB y semillas TOTP usando un **CSPRNG**. | **2** |
| **6.5.4** | Garantizar al menos 20 bits de entropía en *lookup secrets* y códigos OOB (ej. 6 dígitos aleatorios). | **2** |
| **6.5.5** | Limitar la validez máxima a **10 minutos** para solicitudes OOB y **30 segundos** para TOTP. | **2** |
| **6.5.6** | Permitir revocar cualquier factor de autenticación (incluidos dispositivos físicos) ante robo o pérdida. | **3** |
| **6.5.7** | Usar autenticación biométrica únicamente como factor secundario combinado con algo que se tiene o se sabe. | **3** |
| **6.5.8** | Validar códigos TOTP contra una fuente de tiempo confiable del servidor (nunca del cliente). | **3** |
| **6.6.1** | Restringir OTPs por teléfono/SMS (PSTN) solo si el número fue validado previamente y existen alternativas más fuertes; prohibir teléfono/SMS en **L3**. | **2** |
| **6.6.2** | Vincular códigos/tokens OOB a la solicitud de autenticación original que los generó. | **2** |
| **6.6.3** | Proteger códigos OOB contra fuerza bruta con *rate limiting* (se recomienda $\ge 64$ bits de entropía). | **2** |
| **6.6.4** | Aplicar *rate limiting* (y considerar *number matching*) en notificaciones *push* para evitar *push bombing*. | **3** |
| **6.7.1 – 6.7.2** | Proteger certificados de validación criptográfica contra modificación (L3) y usar *nonces* de desafío de al menos 64 bits únicos (L3). | **3** |
| **6.8.1** | Identificar usuarios en escenarios multi-IdP combinando el ID del IdP y el ID del usuario para evitar suplantación entre proveedores. | **2** |
| **6.8.2** | Validar siempre la firma digital en aserciones (JWT, SAML), rechazando las no firmadas o inválidas. | **2** |
| **6.8.3** | Procesar aserciones SAML una sola vez dentro de su periodo de validez para evitar *replay attacks*. | **2** |
| **6.8.4** | Verificar fortaleza, método y frescura de autenticación mediante *claims* OIDC (`acr`, `amr`, `auth_time`) o asumir nivel mínimo documentado. | **2** |

---

## V7: Session Management
*Objetivo:* Garantizar sesiones únicas, no predecibles, con expiración controlada e invalidación efectiva.

### V7.1 Documentation & V7.2 Fundamental Session Security
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **7.1.1 – 7.1.3** | Documentar tiempos de inactividad, vida máxima absoluta, límite de sesiones concurrentes y coordinación de sesiones en entornos federados/SSO. | **2** |
| **7.2.1** | Validar todos los tokens de sesión en un servicio *backend* confiable. | **1** |
| **7.2.2** | Usar tokens dinámicos (autocontenidos o de referencia) para sesiones; nunca secretos o llaves API estáticas. | **1** |
| **7.2.3** | Generar tokens de referencia con un **CSPRNG** y al menos **128 bits de entropía**. | **1** |
| **7.2.4** | Generar un nuevo token de sesión tras cada autenticación o reautenticación e invalidar el anterior (prevención de *Session Fixation*). | **1** |

### V7.3 Timeout, V7.4 Termination, V7.5 Abuse Defenses & V7.6 Federated
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **7.3.1 – 7.3.2** | Aplicar expiración por inactividad y tiempo de vida máximo absoluto exigiendo reautenticación. | **2** |
| **7.4.1** | Invalidar efectivamente la sesión al cerrar sesión o expirar (en backend para sesiones con estado; lista de revocación o rotación de clave por usuario para tokens autocontenidos). | **1** |
| **7.4.2** | Terminar todas las sesiones activas cuando una cuenta de usuario es deshabilitada o eliminada. | **1** |
| **7.4.3** | Ofrecer opción para cerrar todas las demás sesiones activas tras cambiar contraseña o configuración MFA. | **2** |
| **7.4.4** | Proveer acceso visible y sencillo al cierre de sesión (*logout*) en todas las páginas autenticadas. | **2** |
| **7.4.5** | Permitir a los administradores cerrar sesiones activas de un usuario específico o de todos los usuarios. | **2** |
| **7.5.1** | Exigir reautenticación completa antes de modificar atributos sensibles de recuperación/autenticación (correo, teléfono, MFA). | **2** |
| **7.5.2** | Permitir al usuario visualizar y cerrar cualquiera o todas sus sesiones activas tras reautenticarse. | **2** |
| **7.5.3** | Exigir autenticación adicional con al menos un factor antes de ejecutar transacciones u operaciones altamente sensibles. | **3** |
| **7.6.1 – 7.6.2** | Coordinar tiempos de vida entre RP e IdP según lo documentado y exigir consentimiento o acción explícita del usuario para crear sesiones federadas. | **2** |

---

## V8: Authorization
*Objetivo:* Aplicar el Principio de Mínimo Privilegio (POLP) a nivel de función, objeto y propiedad, mitigando IDOR, BOLA y BOPLA.

| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **8.1.1** | Documentar reglas de restricción de acceso a nivel de función y de datos según permisos y atributos. | **1** |
| **8.1.2** | Documentar restricciones de acceso a nivel de campo (lectura y escritura) según permisos y estado del objeto. | **2** |
| **8.1.3 – 8.1.4** | Documentar atributos contextuales/ambientales (hora, ubicación, IP, dispositivo) y cómo determinan decisiones adaptativas (*allow*, *challenge*, *deny*, *step-up*). | **3** |
| **8.2.1** | Restringir el acceso a nivel de función únicamente a consumidores con permisos explícitos. | **1** |
| **8.2.2** | Restringir el acceso a registros específicos únicamente a consumidores autorizados para mitigar **IDOR** y **BOLA**. | **1** |
| **8.2.3** | Restringir el acceso a campos específicos de un objeto para mitigar **BOPLA** (*Broken Object Property Level Authorization*). | **2** |
| **8.2.4** | Implementar controles de seguridad adaptativos basados en contexto tanto al iniciar sesión como durante sesiones activas. | **3** |
| **8.3.1** | Aplicar las reglas de autorización en una capa de servicio confiable (nunca confiar en controles en cliente/JavaScript). | **1** |
| **8.3.2** | Aplicar inmediatamente cambios en permisos o atributos de autorización (o implementar alertas y reversión si se usan tokens autocontenidos). | **3** |
| **8.3.3** | Evaluar permisos de acceso a objetos basándose en el sujeto originador (token del usuario) y no en los permisos de un servicio intermediario. | **3** |
| **8.4.1** | Implementar aislamiento entre inquilinos (*cross-tenant controls*) en aplicaciones *multi-tenant*. | **2** |
| **8.4.2** | Proteger interfaces administrativas con múltiples capas (verificación continua de identidad, postura del dispositivo y análisis contextual, sin depender solo de ubicación de red). | **3** |

---

## V9: Self-contained Tokens
*Objetivo:* Garantizar integridad, validez temporal y alcance correcto en tokens autocontenidos (JWT, aserciones SAML).

| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **9.1.1** | Validar la firma digital o MAC de todo token autocontenido antes de aceptar su contenido. | **1** |
| **9.1.2** | Restringir algoritmos de creación/verificación mediante *allowlist*, prohibiendo explícitamente el algoritmo `None` y evitando confusión entre claves simétricas y asimétricas. | **1** |
| **9.1.3** | Obtener material de claves de validación únicamente desde fuentes confiables preconfiguradas (validar cabeceras JWT `jku`, `x5u`, `jwk` contra *allowlist*). | **1** |
| **9.2.1** | Verificar que el tiempo actual esté dentro del periodo de validez del token (validar *claims* `nbf` y `exp` en JWT). | **1** |
| **9.2.2** | Verificar que el token sea del tipo y propósito esperado (aceptar solo *access tokens* para autorización y solo *ID tokens* para autenticación). | **2** |
| **9.2.3** | Validar que el token esté destinado al servicio receptor verificando el *claim* `aud` (*audience*) contra una *allowlist*. | **2** |
| **9.2.4** | Incluir restricciones únicas de audiencia cuando un emisor use la misma clave privada para emitir tokens a múltiples audiencias. | **2** |

---

## V10: OAuth and OIDC
*Objetivo:* Asegurar flujos de autorización delegada (OAuth 2.0/2.1) e identidad federada (OpenID Connect).

### V10.1 Generic & V10.2 OAuth Client
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **10.1.1** | Enviar tokens solo a componentes que los necesiten estrictamente (en aplicaciones SPA con patrón BFF, mantener *access* y *refresh tokens* solo en el *backend*). | **2** |
| **10.1.2** | Vincular secretos generados por el cliente (`code_verifier` de PKCE, `state`, `nonce` de OIDC) de forma no predecible a la sesión y transacción del navegador. | **2** |
| **10.2.1** | Proteger el flujo `code` contra CSRF mediante **PKCE** o validación del parámetro `state`. | **2** |
| **10.2.2** | Mitigar ataques *mix-up* si el cliente interactúa con múltiples servidores de autorización (validando el parámetro `iss`). | **2** |
| **10.2.3** | Solicitar únicamente los *scopes* mínimos necesarios en peticiones al servidor de autorización. | **3** |

### V10.3 Resource Server & V10.4 Authorization Server
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **10.3.1 – 10.3.4** | En el Resource Server: validar `aud` (L2), aplicar decisiones basadas en `sub`, `scope` y `authorization_details` (L2), identificar usuarios con `iss` + `sub` (L2) y validar `acr`/`amr`/`auth_time` (L2). | **2** |
| **10.3.5** | Exigir tokens vinculados al remitente (*sender-constrained*: **mTLS** o **DPoP**) en el Resource Server para impedir robo y *replay*. | **3** |
| **10.4.1** | Validar `redirect_uri` mediante comparación exacta de cadenas contra una *allowlist* preregistrada por cliente. | **1** |
| **10.4.2** | Permitir el uso de cada *authorization code* una sola vez; si se reutiliza, rechazar y revocar todos los tokens asociados. | **1** |
| **10.4.3** | Limitar la vida del *authorization code* a un máximo de **10 minutos** (L1/L2) y **1 minuto** (L3). | **1** |
| **10.4.4** | Permitir solo los *grants* necesarios por cliente; prohibir los flujos `token` (*Implicit*) y `password` (*ROPC*). | **1** |
| **10.4.5** | Mitigar *replay* de *refresh tokens* en clientes públicos mediante DPoP, mTLS o rotación estricta con revocación total ante reuso. | **1** |
| **10.4.6** | Exigir **PKCE** en el Authorization Server para el flujo `code`, rechazando `code_challenge_method=plain`. | **2** |
| **10.4.7 – 10.4.11** | Validar metadatos en registro dinámico (L2), establecer expiración absoluta en *refresh tokens* (L2), permitir revocación por usuario (L2), autenticar clientes confidenciales en *backchannel* (L2) y asignar solo *scopes* requeridos (L2). | **2** |
| **10.4.12 – 10.4.16** | En L3: restringir `response_mode` (L3), exigir **PAR** (*Pushed Authorization Requests*) junto con `code` (L3), emitir solo tokens *sender-constrained* mTLS/DPoP (L3), proteger `authorization_details` con PAR/JAR (L3) y exigir autenticación asimétrica fuerte (`tls_client_auth` o `private_key_jwt`) (L3). | **3** |

### V10.5 OIDC Client, V10.6 OpenID Provider & V10.7 Consent
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **10.5.1 – 10.5.5** | En OIDC Client: validar `nonce` contra *replay* (L2), identificar usuario con `sub` (L2), validar URL `iss` exacta en metadatos (L2), verificar `aud == client_id` (L2) y validar `logout+jwt` sin `nonce` en *back-channel logout* (L2). | **2** |
| **10.6.1 – 10.6.2** | En OpenID Provider: permitir solo `code`, `ciba`, `id_token` o `id_token code` (prohibido `token`) y validar `id_token_hint` o confirmación explícita en *logout*. | **2** |
| **10.7.1 – 10.7.3** | Exigir consentimiento explícito del usuario con información clara sobre *scopes*, aplicación y duración, y permitir revisar y revocar consentimientos otorgados. | **2** |

---

## V11: Cryptography
*Objetivo:* Implementar criptografía moderna, ágil y resistente, con gestión adecuada del ciclo de vida de llaves y preparación post-cuántica.

### V11.1 Inventory & V11.2 Secure Implementation
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **11.1.1 – 11.1.2** | Documentar política de gestión de llaves (ej. NIST SP 800-57) sin sobrecompartir claves y mantener un inventario actualizado de llaves, algoritmos y certificados. | **2** |
| **11.1.3 – 11.1.4** | Usar descubrimiento automatizado de activos criptográficos (L3) y mantener un plan documentado de migración hacia **Criptografía Post-Cuántica (PQC)** (L3). | **3** |
| **11.2.1** | Usar implementaciones criptográficas validadas por la industria. | **2** |
| **11.2.2** | Diseñar con **agilidad criptográfica** (*crypto agility*) permitiendo reemplazar algoritmos, longitudes de llave y re-cifrar datos fácilmente. | **2** |
| **11.2.3** | Garantizar un mínimo de **128 bits de seguridad efectiva** en todas las primitivas (ej. ECC 256 bits o RSA 3072 bits). | **2** |
| **11.2.4 – 11.2.5** | Ejecutar operaciones criptográficas en tiempo constante (*constant-time*) (L3) y fallar de forma segura sin exponer oráculos como *Padding Oracle* (L3). | **3** |

### V11.3 Encryption, V11.4 Hashing, V11.5 Random, V11.6 Public Key & V11.7 In-Use Data
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **11.3.1** | Prohibir modos de bloque inseguros (ej. `ECB`) y esquemas de relleno débiles (ej. `PKCS#1 v1.5`). | **1** |
| **11.3.2** | Usar únicamente cifrados y modos aprobados como **AES-GCM** o **ChaCha20-Poly1305**. | **1** |
| **11.3.3 – 11.3.5** | Proteger datos cifrados contra modificación usando cifrado autenticado (AEAD) o *Encrypt-then-MAC* (L3), sin reutilizar jamás *nonces* o IVs para un mismo par clave-dato (L3). | **2–3** |
| **11.4.1** | Usar funciones *hash* aprobadas (SHA-256+, SHA-3, BLAKE2/3); prohibir **MD5** (y SHA-1 en nuevos diseños). | **1** |
| **11.4.2** | Almacenar contraseñas con KDFs computacionalmente intensivos aprobados (**Argon2id**, **scrypt**, **bcrypt**, **PBKDF2**). | **2** |
| **11.4.3 – 11.4.4** | Usar *hashes* resistentes a colisiones ($\ge 256$ bits) para firmas/integridad y KDFs con estiramiento de clave para derivar llaves desde contraseñas. | **2** |
| **11.5.1 – 11.5.2** | Generar valores aleatorios impredecibles mediante **CSPRNG** con $\ge 128$ bits de entropía (los UUID estándar no cumplen) (L2), manteniendo seguridad bajo alta carga (L3). | **2–3** |
| **11.6.1 – 11.6.2** | Usar algoritmos aprobados para generación de claves/firmas (evitando vulnerabilidades como factorización de Fermat en RSA) (L2) e intercambio seguro de claves como ECDH/FFDH (L3). | **2–3** |
| **11.7.1 – 11.7.2** | Utilizar cifrado completo de memoria (*full memory encryption*) para datos sensibles en uso (L3) y minimización con re-cifrado inmediato tras el procesamiento (L3). | **3** |

---

## V12: Secure Communication
*Objetivo:* Proteger datos en tránsito tanto hacia usuarios externos como entre servicios internos mediante TLS moderno y validación de certificados.

| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **12.1.1** | Habilitar únicamente versiones recomendadas de TLS (**TLS 1.2** y **TLS 1.3**), priorizando TLS 1.3. | **1** |
| **12.1.2** | Habilitar solo *cipher suites* recomendadas; en **L3** exigir exclusivamente suites con **Forward Secrecy**. | **2** |
| **12.1.3** | Validar que los certificados cliente en **mTLS** sean confiables antes de usar su identidad. | **2** |
| **12.1.4 – 12.1.5** | Habilitar revocación de certificados (**OCSP Stapling**) (L3) y **Encrypted Client Hello (ECH)** para proteger metadatos como SNI (L3). | **3** |
| **12.2.1 – 12.2.2** | Exigir TLS sin degradación (*fallback*) a texto plano y certificados emitidos por CAs públicas confiables en todos los servicios externos. | **1** |
| **12.3.1 – 12.3.4** | Cifrar con TLS todas las conexiones internas y salientes (BD, monitoreo, SSH, APIs, *middleware*) validando certificados contra CAs internas confiables. | **2** |
| **12.3.5** | Exigir autenticación mutua fuerte (ej. mTLS / *service mesh*) entre servicios internos (*intra-service*). | **3** |

---

## V13: Configuration
*Objetivo:* Garantizar configuraciones seguras por defecto, gestión centralizada de secretos y ausencia de fuga de información técnica.

### V13.1 Documentation & V13.2 Backend Communication Configuration
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **13.1.1 – 13.1.4** | Documentar necesidades de comunicación (L2), límites de *connection pools* y estrategias de *timeouts*/*retries*/*back-off* (L3), e inventario de secretos críticos con calendario de rotación (L3). | **2–3** |
| **13.2.1** | Autenticar comunicaciones entre componentes *backend* usando cuentas de servicio individuales, tokens de corta duración o certificados (nunca contraseñas estáticas o cuentas compartidas). | **2** |
| **13.2.2 – 13.2.3** | Aplicar mínimo privilegio en cuentas de servicio y prohibir credenciales por defecto (`root/root`, `admin/admin`). | **2** |
| **13.2.4 – 13.2.5** | Restringir destinos salientes de red y carga de recursos mediante *allowlists* en aplicación, servidor o firewall. | **2** |
| **13.2.6** | Aplicar los límites documentados de conexiones paralelas, *timeouts* y reintentos. | **3** |

### V13.3 Secret Management & V13.4 Unintended Information Leakage
| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **13.3.1** | Almacenar secretos en un gestor dedicado (*Key Vault*), nunca en código fuente ni artefactos de *build*. En **L3** exigir respaldo por hardware (**HSM**). | **2** |
| **13.3.2 – 13.3.4** | Aplicar mínimo privilegio al acceso de secretos (L2), ejecutar operaciones criptográficas dentro de módulos aislados/HSM (L3) y rotar secretos automáticamente según calendario (L3). | **2–3** |
| **13.4.1** | Desplegar sin metadatos de control de versiones (`.git`, `.svn`) o bloquear completamente su acceso. | **1** |
| **13.4.2 – 13.4.5** | En producción: deshabilitar modos *debug* (L2), deshabilitar listado de directorios (L2), deshabilitar el método `HTTP TRACE` (L2) y ocultar *endpoints* internos de documentación o monitoreo (L2). | **2** |
| **13.4.6 – 13.4.7** | Ocultar versiones detalladas de componentes *backend* (L3) y restringir el servidor web a servir únicamente extensiones de archivo permitidas (L3). | **3** |

---

## V14: Data Protection
*Objetivo:* Clasificar datos sensibles y protegerlos contra exposición en tránsito, caché de servidor, almacenamiento de navegador y metadatos.

| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **14.1.1 – 14.1.2** | Identificar y clasificar todos los datos sensibles (incluyendo datos codificados como Base64 o *payloads* JWT) y documentar sus requisitos de cifrado, integridad, retención y enmascaramiento en logs. | **2** |
| **14.2.1** | Enviar datos sensibles únicamente en el cuerpo HTTP o cabeceras; nunca en la URL o *query string* (ej. claves API o tokens). | **1** |
| **14.2.2 – 14.2.4** | Evitar el almacenamiento en caché de datos sensibles en balanceadores/proxies (L2), no enviarlos a rastreadores de terceros (L2) y aplicar controles según clasificación (L2). | **2** |
| **14.2.5** | Prevenir ataques **Web Cache Deception** cacheando solo respuestas con el `Content-Type` esperado y devolviendo 404/302 ante rutas inexistentes. | **3** |
| **14.2.6 – 14.2.8** | Aplicar minimización y enmascaramiento de datos en pantalla (L3), borrado automático según retención (L3) y eliminación de metadatos sensibles en archivos subidos (L3). | **3** |
| **14.3.1** | Limpiar datos autenticados del almacenamiento del cliente (DOM) al cerrar sesión, apoyándose en la cabecera `Clear-Site-Data` y limpieza local. | **1** |
| **14.3.2 – 14.3.3** | Establecer cabeceras anti-caché (`Cache-Control: no-store`) (L2) y no almacenar datos sensibles en `localStorage`, `sessionStorage` o `IndexedDB` salvo tokens de sesión (L2). | **2** |

---

## V15: Secure Coding and Architecture
*Objetivo:* Gestionar dependencias de terceros (SBOM), aislar componentes riesgosos y aplicar patrones de codificación defensiva y concurrencia segura.

| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **15.1.1** | Documentar plazos de remediación basados en riesgo para actualizar componentes de terceros vulnerables. | **1** |
| **15.1.2 – 15.1.5** | Mantener un inventario **SBOM** desde repositorios confiables (L2), documentar operaciones costosas contra DoS (L2) y marcar componentes riesgosos y funcionalidades peligrosas (L3). | **2–3** |
| **15.2.1** | Garantizar que ningún componente utilizado exceda los plazos documentados de actualización y remediación. | **1** |
| **15.2.2 – 15.2.3** | Implementar defensas contra agotamiento de disponibilidad en procesos pesados (colas, procesamiento asíncrono) (L2) y eliminar código de prueba o desarrollo en producción (L2). | **2** |
| **15.2.4 – 15.2.5** | Prevenir *Dependency Confusion* verificando repositorios de dependencias transitivas (L3) y aislar funcionalidades peligrosas mediante *sandboxing*, contenedores o aislamiento de red (L3). | **3** |
| **15.3.1** | Devolver únicamente el subconjunto necesario de campos de un objeto de datos en las respuestas de la API. | **1** |
| **15.3.2 – 15.3.7** | Deshabilitar seguimiento automático de redirecciones en llamadas salientes (L2), prevenir **Mass Assignment** (L2), preservar la IP real del cliente desde proxies confiables (L2), evitar *Type Juggling* con comparaciones estrictas (L2), prevenir *Prototype Pollution* en JS usando `Map`/`Set` (L2) y mitigar *HTTP Parameter Pollution* (L2). | **2** |
| **15.4.1 – 15.4.4** | En código multihilo (L3): sincronizar acceso a objetos compartidos, ejecutar verificaciones de estado y uso como operaciones atómicas para evitar **TOCTOU**, prevenir *deadlocks* y evitar inanición de hilos (*thread starvation*). | **3** |

---

## V16: Security Logging and Error Handling
*Objetivo:* Registrar eventos de seguridad estructurados, proteger la integridad de los logs y garantizar fallos seguros (*fail-closed*) sin revelar detalles internos.

| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **16.1.1** | Mantener un inventario documentado de qué eventos se registran en cada capa, formatos, almacenamiento, control de acceso y retención. | **2** |
| **16.2.1 – 16.2.5** | Incluir metadatos forenses (*cuándo, dónde, quién, qué*), sincronizar relojes usando **UTC**, escribir solo en destinos inventariados, usar formatos estructurados correlacionables y enmascarar/hashear datos sensibles en logs. | **2** |
| **16.3.1 – 16.3.4** | Registrar intentos exitosos y fallidos de autenticación (L2), fallos de autorización (y accesos a datos sensibles en L3), intentos de evasión de controles y fallos de seguridad como errores TLS. | **2** |
| **16.4.1 – 16.4.3** | Codificar datos antes de escribirlos en logs para evitar **Log Injection**, proteger logs contra modificación/acceso no autorizado y transmitirlos de forma segura a un sistema aislado (SIEM). | **2** |
| **16.5.1 – 16.5.3** | Devolver mensajes de error genéricos sin *stack traces* ni consultas (L2), mantener operación segura ante fallos externos mediante *circuit breakers* (L2) y asegurar comportamiento **fail-closed** ante excepciones (L2). | **2** |
| **16.5.4** | Definir un manejador de errores de "último recurso" para capturar excepciones no controladas y evitar la caída del proceso. | **3** |

---

## V17: WebRTC
*Objetivo:* Asegurar servidores TURN, servidores multimedia (SFU/MCU) y servidores de señalización en comunicaciones en tiempo real.

| ID | Descripción | Nivel |
| :--- | :--- | :---: |
| **17.1.1 – 17.1.2** | Restringir servidores TURN para evitar acceso a direcciones IP reservadas/internas (IPv4/IPv6) (L2) y proteger contra agotamiento de puertos (L3). | **2–3** |
| **17.2.1 – 17.2.4** | En servidores multimedia: gestionar llaves DTLS según política (L2), usar suites DTLS-SRTP aprobadas (L2), verificar autenticación SRTP contra inyección RTP (L2) y tolerar paquetes SRTP malformados sin caer (L2). | **2** |
| **17.2.5 – 17.2.8** | Mantener procesamiento y grabación ante inundaciones de paquetes SRTP (L3), mitigar vulnerabilidades de *race condition* en DTLS `ClientHello` (L3) y validar el certificado DTLS contra el atributo *fingerprint* SDP (L3). | **3** |
| **17.3.1 – 17.3.2** | Proteger servidores de señalización mediante *rate limiting* contra inundaciones y validación estricta contra mensajes malformados. | **2** |

---

## Apéndices Clave
* **Apéndice A (Glosario):** Definiciones oficiales de términos como *Allowlist*, *BOLA/BOPLA*, *CSPRNG*, *DAST/SAST/SCA*, *mTLS*, *PKCE*, *SBOM*, *TOCTOU*, *Zero-Trust/Trusted Service Layer*.
* **Apéndice B (Referencias):** Enlaces a OWASP Top 10, WSTG, Cheat Sheet Series, SAMM, MASVS y estándares PCI-DSS / PCI-SSF.
* **Apéndice C (Estándares de Criptografía):**
  * **Aprobados (A):** AES-256/192 (GCM, CCM), ChaCha20-Poly1305, AEGIS, SHA-256/384/512, SHA-3, BLAKE2/3, Argon2id, scrypt, bcrypt ($\text{cost} \ge 10$), PBKDF2 ($\ge 210,000$ iteraciones con SHA-512), HKDF, ECDH ($f \ge 256$), EdDSA (Ed25519/Ed448), ECDSA (P-256/384/521), RSA-PSS ($\ge 3072$ bits) y estándares post-cuánticos **FIPS-203, FIPS-204, FIPS-205** (`mlkem768x25519`).
  * **Legacy (L):** AES-128, AES-CBC (solo con *Encrypt-then-MAC*), SHA-1, HMAC-SHA-1.
  * **Prohibidos (D):** DES, 3DES, RC4, Blowfish, IDEA, AES-ECB, MD4, MD5, CRC, RSA-PKCS#1 v1.5, DSA.
* **Apéndice D (Recomendaciones):** Mecanismos recomendados no obligatorios (`security.txt`, medidor de fortaleza de contraseñas, `robots.txt` / `X-Robots-Tag`, centralización de controles de acceso y prácticas de proceso como *threat modeling* y detección de *configuration drift*).