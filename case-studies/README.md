# Casos de estudio

Cada caso tiene una carpeta con sus fuentes, el entregable y un README.

| Caso | Tema | Entregable |
| --- | --- | --- |
| [01](01-genai_code_security_report/) | Seguridad del código generado por IA | [PDF](01-genai_code_security_report/DSS_Caso_01_Grupo01.pdf) · [Word](01-genai_code_security_report/DSS_Caso_01_Grupo01.docx) |
| [02](02-crowdstrike/) | Incidente de CrowdStrike Falcon (Channel File 291) | [PDF](02-crowdstrike/DSS_Caso_02_Grupo01.pdf) · [Word](02-crowdstrike/DSS_Caso_02_Grupo01.docx) |
| [03](03-post_quantum_cryptography/) | Criptografía post-cuántica | [PDF](03-post_quantum_cryptography/DSS_Caso_03_Grupo01.pdf) · [Word](03-post_quantum_cryptography/DSS_Caso_03_Grupo01.docx) |
| [04](04-rosi/) | ¿Se justifica invertir en seguridad? (ROSI) | [PDF](04-rosi/DSS_Caso_04_Grupo01.pdf) · [Word](04-rosi/DSS_Caso_04_Grupo01.docx) |

## Resumen de los informes

### Caso 1: Seguridad del código generado por IA

La seguridad promedio es del 62 % y Java y la inyección de logs siguen siendo riesgos altos. Se recomienda un piloto con Claude Opus 5.5 y GPT-6-Sol, con controles automatizados y revisión humana.

### Caso 2: Incidente de CrowdStrike Falcon

Una inconsistencia entre 21 parámetros esperados y 20 entregados bloqueó equipos Windows. Se recomienda validar límites, ampliar las pruebas, desplegar por etapas y preparar la recuperación.

### Caso 3: Criptografía post-cuántica

El banco debe iniciar la transición ya. La empresa de software debe proteger su clave de firma en un HSM con control dividido y adoptar ML-DSA tras verificar la compatibilidad.

### Caso 4: ¿Se justifica invertir en seguridad? (ROSI)

Ni los ataques sin IA (ROSI −10 %) ni los ataques con IA (−64 %) justifican por sí solos los USD 250.000 al año, pero juntos dan un ROSI de 26 %. Se recomienda aprobar con condiciones: controlar el costo, priorizar vulnerabilidades explotables y medir cada trimestre.

## Mapa de los casos

```mermaid
flowchart LR
    A["Casos de estudio"] --> C1["01: código generado por IA"]
    A --> C2["02: incidente de CrowdStrike"]
    A --> C3["03: criptografía post-cuántica"]
    A --> C4["04: ROSI de la inversión"]
    C1 --> P1["¿Qué modelo aprobar y con qué controles?"]
    C2 --> P2["¿Qué falló y qué principios no se cumplieron?"]
    C3 --> P3["¿Cuándo migrar y cómo proteger la firma?"]
    C4 --> P4["¿Se paga la inversión y con qué condiciones?"]
```

Cada caso responde preguntas distintas sobre software seguro. El README de cada uno las explica con diagramas.

## Formato

Los casos siguen el formato de ejemplo de la universidad, con este orden:

1. Portada institucional con número y tema del caso.
2. Título, fecha, grupo, integrantes, resultados de aprendizaje, entregables e instrucciones.
3. Desarrollo, con subtítulos y tablas.
4. Conclusión y referencias.

Cada entregable está disponible en PDF y en Word.

## Cómo editar

Edite el documento en Word y vuelva a exportarlo desde Archivo, Guardar como, PDF. El PDF no se actualiza solo.
