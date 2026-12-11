# Caso 3: Criptografía post-cuántica

El caso plantea dos situaciones sobre la transición a criptografía resistente a computadoras cuánticas: un banco regional con datos hipotecarios y una empresa de software que firma sus instaladores.

## Archivos

| Documento | Enlace |
| --- | --- |
| Enunciado: base de conocimiento y preguntas | [PDF](Caso%203%20-%20Criptografia%20post-cuantica.pdf) |
| Solución | [PDF](DSS_Caso_03_Grupo01.pdf) · [Word](DSS_Caso_03_Grupo01.docx) |

## Enunciado

Diapositiva "Caso de estudio 3: Criptografía post-cuántica". Planteamiento: el gobierno de Estados Unidos pidió que las organizaciones cambien sus sistemas a los nuevos algoritmos de NIST, que resisten a las computadoras cuánticas, y que lo hagan cuanto antes; las empresas firmaron para apoyar el cambio. Fases: Interpretación de datos y Análisis de decisión. El detalle de las preguntas está en el PDF del caso de la carpeta.

## Resumen del informe

El banco regional tiene 1,8 millones de clientes, certificados RSA-2048 y datos hipotecarios que debe conservar 20 años. Con 5 años de migración, la regla de Mosca (`x + y > z`) da 25 años, así que hay riesgo en cualquier escenario con z menor que 25 y no conviene esperar hasta 2030. Solo está inventariado el 60 % de los servicios.

El plan de 12 meses completa el inventario, refuerza la criptografía actual y prueba un intercambio de claves híbrido con ML-KEM.

En la empresa de software, la prioridad es la integridad: quien obtenga la clave privada puede firmar una actualización maliciosa que los clientes aceptarían. El informe propone ML-DSA-65 para las firmas habituales y deja SLH-DSA como alternativa basada en otros supuestos.

La copia de la clave en un servidor interno permite saltarse el HSM. Hay que generar una clave nueva no exportable dentro del HSM, sustituir el certificado y exigir dos aprobadores para firmar.

## Infografía

![Infografía del caso 3](infographic.png)

## Diagramas por pregunta

### Banco, pregunta 1: ¿se puede esperar hasta 2030?

```mermaid
flowchart LR
    X["x = 20 años protegiendo datos"] --> T["x + y = 25 años"]
    Y["y = 5 años de migración"] --> T
    T --> C{"¿25 es mayor que z?"}
    C -- Sí --> R["Hay riesgo: migrar ya"]
    C -- No --> M["Margen nulo o corto, con z incierto"]
```

`z` son los años que faltan para una computadora cuántica capaz de romper la criptografía actual. Un atacante puede capturar datos hoy y descifrarlos después.

### Banco, pregunta 2: ¿qué hacer en 12 meses?

```mermaid
flowchart LR
    A["Meses 1 a 3: completar el 40 % del inventario"] --> B["Meses 4 a 6: reforzar la criptografía actual"]
    B --> C["Meses 7 a 12: probar intercambio híbrido con ML-KEM"]
```

Primero se averigua qué hay, luego se corrige lo débil y al final se prueba la compatibilidad con los algoritmos post-cuánticos.

### Empresa, pregunta 1: ¿por qué la integridad es más urgente?

```mermaid
flowchart LR
    K["Clave privada robada"] --> F["Actualización maliciosa con firma válida"]
    F --> V["El cliente verifica y acepta"]
    V --> E["Código malicioso en bancos y entidades públicas"]
```

Cifrar el código no evitaría este ataque. Lo que está en juego es saber quién firmó el instalador y que nadie lo modificó.

### Empresa, pregunta 2: ¿ML-DSA o SLH-DSA?

```mermaid
flowchart TD
    Q{"¿Qué firma usar?"} --> M["ML-DSA-65: 3.309 B, rápida, basada en retículos"]
    Q --> S["SLH-DSA-192f: 35.664 B, más lenta, basada en hash"]
    M --> U["Elegida para las firmas habituales"]
    S --> A["Alternativa para firmas poco frecuentes"]
```

Los dos son estándares desde 2024. Antes de adoptar uno hay que verificar el HSM, la autoridad certificadora y los verificadores.

### Empresa, pregunta 3: ¿por qué usar un HSM con control dividido?

```mermaid
sequenceDiagram
    participant P as Pipeline
    participant A as Dos aprobadores
    participant H as HSM
    P->>H: Solicita firmar una versión concreta
    A->>H: Aprueban con autenticación fuerte
    H-->>P: Devuelve la firma, la clave no sale
```

La copia en el servidor permite saltarse el HSM. Con control dividido, una sola persona no puede autorizar una firma.

## Conclusión

El banco debe empezar la transición ya. La empresa debe proteger primero su clave de firma y adoptar ML-DSA después de verificar la compatibilidad con sus clientes.

## Notas

El enunciado no trae los apartados "Resultado de aprendizaje" ni "Instrucciones". Los del documento se redactaron a partir de su contenido.
