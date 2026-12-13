# Caso 4: ¿Se justifica invertir en seguridad? (ROSI)

Financiera Andina S.A., ficticia, tiene una aplicación de banca móvil con 1,2 millones de clientes. La CISO propone invertir USD 250.000 al año en gestión de vulnerabilidades y control de acceso e identidad. El director financiero pide el ROSI antes de aprobar.

## Archivos

| Documento | Enlace |
| --- | --- |
| Enunciado | [PDF](Caso%204_%20ROSI.pdf) |
| Fuentes | [IBM, Cost of a Data Breach 2026](cost-of-a-data-breach-report-2026.pdf) · [Verizon, DBIR 2026](2026-dbir-data-breach-investigations-report.pdf) · [Veracode, State of Software Security 2026](https://www.veracode.com/wp-content/uploads/2026-State-of-Software-Security-Report.pdf) |
| Solución | [PDF](DSS_Caso_04_Grupo01.pdf) · [Word](DSS_Caso_04_Grupo01.docx) · [Reporte en Markdown](report-case4-rosi.md) |

## Enunciado

Caso de la docente Lilian Benavides: calcular SLE, ALE, ahorro y ROSI en tres escenarios (ataques sin IA, con IA y ambos) y responder tres preguntas de interpretación. Los datos de la financiera son ficticios; las cifras de referencia provienen de informes reales.

## Resumen del informe

Con AV de USD 20.000.000, mitigación de 0,30 y TCO de USD 250.000, los ataques sin IA dan un ROSI de −10 % y los ataques con IA de −64 %. Ninguno justifica la inversión por sí solo. Al sumar ambos, la ALE llega a USD 1.050.000, se evitan USD 315.000 y el ROSI es 26 %, con un beneficio neto de USD 65.000 al año.

El escenario con IA necesitaría una mitigación del 83,33 % para pagarse, un valor poco realista frente al 32,5 % que observa IBM. El escenario combinado solo necesita 23,81 %. La recomendación es aprobar con condiciones: controlar el TCO, priorizar vulnerabilidades explotables y control de acceso, y medir cada trimestre para recalcular el ROSI con datos reales.

## Infografía

![Infografía del caso 4](infographic.png)

## Diagramas por pregunta

### 5. Resultados por escenario

```mermaid
flowchart LR
    AV["AV<br/>20.000.000"] --> SLE["SLE = AV × EF"]
    EF["EF"] --> SLE
    SLE --> ALE["ALE = SLE × ARO"]
    ARO["ARO"] --> ALE
    ALE --> SAV["Savings = ALE × 0,30"]
    SAV --> ROSI(["ROSI = (Savings − TCO) / TCO"])
    TCO["TCO<br/>250.000"] --> ROSI
```

| Escenario | AV (USD) | ALE (USD) | Factor de mitigación | Savings (USD) | ROSI |
| --- | ---: | ---: | ---: | ---: | ---: |
| 1. Sin IA | 20.000.000 | 750.000 | 0,30 | 225.000 | −10 % |
| 2. Con IA | 20.000.000 | 300.000 | 0,30 | 90.000 | −64 % |
| 3. Ambos | 20.000.000 | 1.050.000 | 0,30 | 315.000 | 26 % |

### 7.1 ¿Por qué solo el escenario 3 justifica la inversión?

```mermaid
flowchart TD
    A["Sin IA: se evitan 225.000"] --> X["TCO 250.000: no se paga"]
    B["Con IA: se evitan 90.000"] --> X
    C["Ambos: se evitan 315.000"] --> Y["TCO 250.000 una sola vez: beneficio neto 65.000"]
```

Cada escenario por separado carga el costo completo de la solución con solo una parte del riesgo.

### 7.2 ¿Qué mitigación necesita el escenario 2?

```mermaid
flowchart LR
    F["Mitigación mínima = TCO / ALE"] --> E2["Con IA: 250.000 / 300.000 = 83,33 %"]
    F --> E3["Ambos: 250.000 / 1.050.000 = 23,81 %"]
    E2 --> R2["Poco realista frente al 32,5 % de IBM"]
    E3 --> R3["La meta de 30 % lo supera"]
```

### 7.3 ¿Aprobar, rechazar o aprobar con condiciones?

```mermaid
flowchart TD
    D["Aprobar con condiciones"] --> C1["Mantener el TCO en 250.000"]
    D --> C2["Priorizar vulnerabilidades explotables y control de acceso"]
    D --> C3["Medir cada trimestre y recalcular el ROSI"]
    C3 --> C4["Revisar la inversión si la mitigación baja de 23,81 %"]
```

## Conclusión

La inversión se justifica solo al cubrir ambos escenarios: ROSI de 26 % y beneficio neto de USD 65.000 al año. El riesgo residual es de USD 735.000, así que se aprueba con condiciones y se verifica que la mitigación real llegue al 30 %.

## Notas

El documento sigue el formato de ejemplo de la universidad. AV, ARO, TCO y factor de mitigación son supuestos del enunciado. El 82 % de organizaciones con deuda de seguridad (Veracode, *State of Software Security 2026*, p. 7) se usa como contexto y no entra en los cálculos.
