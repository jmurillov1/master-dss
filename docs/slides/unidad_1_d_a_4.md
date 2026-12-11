# UNIDAD 1 - DÍA 4
**Universidad Politécnica Salesiana - Ecuador**  
**Maestría en Software** | *Diseño y Desarrollo de Software Seguro (Quinta Cohorte)*

---

## 1. Resumen del Día 3 (OWASP Top 10:2025)
* **A01:2021/2025 - Broken Access Control:** El control de acceso implica que los usuarios no puedan actuar fuera de sus permisos previstos.
* **A02:2025 - Security Misconfiguration:** Configuraciones por defecto, incompletas o inseguras exponen el sistema a ataques.
* **A03:2025 - Software Supply Chain Failures:** Dependencias, librerías o herramientas de terceros comprometidas introducen vulnerabilidades.
* **A04:2025 - Cryptographic Failures:** La criptografía débil o ausente deja expuestos los datos sensibles.
* **A05:2025 - Injection:** Datos no confiables se ejecutan como comandos o consultas (SQL, NoSQL, sistema operativo, XSS).

---

## 2. Taller 1: A01:2021 - Broken Access Control
* **Entorno de laboratorio:** `secDevLabs/owasp-top10-2021-apps/a1/tictactoe` (`http://localhost:10005`).
* **Objetivos del taller:**
  1. **Identificar** las vulnerabilidades de control de acceso roto.
  2. **Explotar** las vulnerabilidades mediante peticiones HTTP (`curl`):
     * Consultar estadísticas de `userLilian1` y `userLilian2` (`GET /statistics/data?user=...`) empleando únicamente la cookie de sesión JWT (`tictacsession`) de `userLilian1`.
     * Alterar el historial de partidas de otro usuario (`POST /game-data-binary` con payload `user=userLilian2&result=lose`) aprovechando la falta de validación de propiedad del recurso en el servidor.
  3. **Analizar** opciones para mitigar las vulnerabilidades.

---

## 3. Taller 2: SQL Injection, XML Injection y XSS
* **Objetivos del taller:**
  1. **Identificar** las vulnerabilidades de inyección (SQL Injection, XML Injection y Cross-Site Scripting) en las aplicaciones de prueba.
  2. **Explotar** las vulnerabilidades identificadas.
  3. **Corregir** el código fuente aplicando mecanismos de sanitización, validación de entradas, límites de procesamiento XML y consultas parametrizadas.