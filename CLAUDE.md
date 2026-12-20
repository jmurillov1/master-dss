# CLAUDE.md (Maestría en Software UPS - Diseño y Desarrollo de Software Seguro)

Repositorio de la asignatura Diseño y Desarrollo de Software Seguro (Maestría en Software, UPS). Contiene tareas, talleres, casos de estudio y el proyecto final; casi todo es del Grupo 01 (el Taller 5 y la Tarea 2 son individuales).

## Estructura

- `docs/slides/` — apuntes de clase (Unidad 1, días 1 a 5; Unidad 2; Unidad 3) y el resumen de OWASP ASVS 5.0.0. Es la fuente de verdad para terminología OWASP Top 10:2025, CWE y el contenido teórico: todo informe, infografía o README debe ser consistente con lo que dicen estos apuntes (p. ej. "A01:2025 Broken Access Control", no "A01:2021").
- `case-studies/0N-*/` — cada caso tiene enunciado, fuentes, solución en Word/PDF, un README con resumen y diagramas Mermaid, y una `infographic.png`.
- `workshop/0N-*/` — cada taller tiene el PDF del enunciado, la app vulnerable (`*-original`/`*-Original`) y la corregida, un informe (`report-workshopN-*.md`), un README, una `infographic.png` y una carpeta `evidence/` con las capturas.
- `site/` — sitio Astro Starlight (ES/EN, claro/oscuro) con **solo la teoría** de `docs/slides/`: nunca se publican en él resoluciones de talleres, casos ni tareas. Los diagramas son bloques Mermaid dentro de cada página, compactos para verse sin scroll (no se usa archify ni iframes).
- `tasks/01-cis/` — respuestas de la tarea CIS con su propio laboratorio y capturas.
- `tasks/02-stride/` — tarea individual de modelado de amenazas STRIDE.
- `final-project/` — proyecto final sobre A01:2025: API vulnerable y corregida, informe en Word/PDF, presentación, README, `infographic.png` y `evidence/`.

## Convenciones ya establecidas

- Un commit por unidad lógica (un taller, un caso, una tarea), sin mezclar cambios de carpetas distintas.
- El usuario hace `git push` por su cuenta; no se hace push automáticamente.
- Los README siguen el patrón: resumen del informe, infografía, diagramas Mermaid "por pregunta", conclusión y notas.

## Entorno de ejecución

Los PDF de los talleres piden una máquina virtual de VirtualBox. Lo que se usó en realidad:

| Trabajo | Entorno |
| --- | --- |
| Talleres 1 y 4 | VirtualBox, VM de Kali (anfitrión Windows) |
| Talleres 2 y 3 | VirtualBox, VM `security-exercises` (el Taller 3, en un anfitrión macOS) |
| Taller 5 | VS Code en Windows conectado a WSL, sin VM ni Docker |
| Talleres 6 y 7, Tarea 1 y proyecto final | Docker sobre WSL2 |

El informe y el README de cada trabajo declaran siempre el entorno que se usó de verdad (nunca se debe dar a entender que se usó la VM si no fue así, ni al revés). Ninguna captura de evidencia puede presentarse como tomada en un entorno distinto del real.

## Capturas de evidencia

- Deben mostrar la aplicación corriendo de verdad (nada simulado ni inventado) y coincidir exactamente con los comandos y resultados que cita el informe.
- Deben mostrar el monitor completo, no solo la ventana, con la barra de tareas o de menús del sistema anfitrión (Windows o macOS; el anfitrión no tiene que ser siempre Windows).
- Los nombres de archivo de las capturas (y de cualquier otro archivo nuevo del repo) van en inglés, aunque el informe esté en español (p. ej. `03-recommendation-5.3.2.2.png`, no `03-recomendacion-5.3.2.2.png`).
- Antes de tomar una captura, verificar que no haya en pantalla ventanas con contenido sensible del usuario (correos, credenciales, reuniones, chats). Si las hay, usar un monitor libre de ese contenido o pedir confirmación antes de continuar.
- La automatización de teclado/mouse por inyección a nivel de Windows (PowerShell + SendKeys/mouse_event) puede ser bloqueada por el clasificador de modo automático como "Undermining Oversight". Si se necesita automatizar un navegador, preferir herramientas de automatización estándar (CDP vía Puppeteer/Playwright) ejecutadas como un script normal en vez de inyección de eventos de entrada a nivel de SO.
