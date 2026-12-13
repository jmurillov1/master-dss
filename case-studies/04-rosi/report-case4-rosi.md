# Caso de estudio 4: ¿Se justifica invertir en seguridad? (ROSI)

**Asignatura:** Diseño y Desarrollo de Software Seguro · **Docente:** Lilian Benavides, MSc. · **Caso ficticio:** Financiera Andina S.A.

**Grupo base:** Grupo 01

**Integrantes:** Luiggi Jalca · Mauro Cadme · Galo Suarez · Eduardo Lima · Ariel Narváez · Enzo Aliatis · Jordan Murillo

> Los datos de la financiera son ficticios (AV, ARO, TCO y factor de mitigación son supuestos del enunciado). Las cifras de referencia vienen de informes reales de IBM, Verizon y Veracode.

## 1. Qué se pide

La CISO propone invertir **USD 250,000 al año** en dos controles: gestión de vulnerabilidades priorizada por explotabilidad y control de acceso e identidad para IA, APIs e integraciones. La aplicación de banca móvil tiene 1.2 millones de clientes y es el canal principal de la empresa. El director financiero pide el ROSI antes de aprobar.

Se calculan tres escenarios y se responden tres preguntas de interpretación.

## 2. Fórmulas y datos

| Cálculo | Fórmula |
| --- | --- |
| SLE (pérdida por evento) | AV × EF |
| ALE (pérdida anual esperada) | SLE × ARO |
| Savings (pérdida anual evitada) | ALE × factor de mitigación |
| ROSI | (Savings − TCO) / TCO × 100 |

```mermaid
flowchart LR
  AV["AV<br/>20,000,000"] --> SLE["SLE = AV × EF"]
  EF["EF"] --> SLE
  SLE --> ALE["ALE = SLE × ARO"]
  ARO["ARO"] --> ALE
  ALE --> SAV["Savings = ALE × mitigación"]
  MF["Mitigación 0.30"] --> SAV
  SAV --> ROSI(["ROSI = (Savings − TCO) / TCO"])
  TCO["TCO 250,000"] --> ROSI
```

Datos comunes: AV = USD 20,000,000; factor de mitigación = 0.30; TCO = USD 250,000 al año; ARO total = 0.20 (0.15 sin IA + 0.05 con IA).

## 3. Resultados por escenario

| Escenario | AV (USD) | EF | SLE (USD) | ARO | ALE (USD) | Factor de mitigación | Savings (USD) | TCO (USD) | ROSI |
| --- | ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: |
| 1. Sin IA | 20,000,000 | 0.25 | 5,000,000 | 0.15 | 750,000 | 0.30 | 225,000 | 250,000 | −10 % |
| 2. Con IA | 20,000,000 | 0.30 | 6,000,000 | 0.05 | 300,000 | 0.30 | 90,000 | 250,000 | −64 % |
| 3. Ambos | 20,000,000 | 0.2625* | 5,250,000* | 0.20 | 1,050,000 | 0.30 | 315,000 | 250,000 | 26 % |

\* En el escenario 3 la ALE es la suma de las ALE de los escenarios 1 y 2. El SLE y el EF son valores equivalentes que se obtienen al dividir: SLE = 1,050,000 / 0.20 y EF = 5,250,000 / 20,000,000. Es el promedio de los SLE ponderado por ARO.

**Escenario 1.** SLE = 20,000,000 × 0.25 = 5,000,000. ALE = 5,000,000 × 0.15 = 750,000. Savings = 750,000 × 0.30 = 225,000. ROSI = (225,000 − 250,000) / 250,000 × 100 = **−10 %**.

**Escenario 2.** SLE = 20,000,000 × 0.30 = 6,000,000. ALE = 6,000,000 × 0.05 = 300,000. Savings = 300,000 × 0.30 = 90,000. ROSI = (90,000 − 250,000) / 250,000 × 100 = **−64 %**.

**Escenario 3.** ALE = 750,000 + 300,000 = 1,050,000. Savings = 1,050,000 × 0.30 = 315,000. El costo se paga una sola vez: ROSI = (315,000 − 250,000) / 250,000 × 100 = **26 %**.

**Comprobación con los costos de IBM.** El SLE de 5,000,000 (EF 0.25) se acerca al costo medio de una brecha maliciosa sin IA, USD 5.03 M, y el de 6,000,000 (EF 0.30) al de una con IA, USD 6.04 M (IBM 2026, fig. 22). Los EF del enunciado son coherentes con los datos del sector, aunque los cálculos usan los EF del caso y no los costos de IBM.

## 4. Parte de interpretación

### 4.1 ¿Por qué solo el escenario 3 justifica la inversión?

El ALE es la pérdida anual esperada antes de aplicar controles. El ROSI compara la parte de esa pérdida que el control evita (Savings) con lo que cuesta el control (TCO). Una inversión se paga solo cuando Savings supera el TCO.

- Sin IA se evitan USD 225,000 al año: USD 25,000 menos que el TCO.
- Con IA se evitan USD 90,000: faltan USD 160,000. Los ataques con IA cuestan más por evento (SLE de 6 M frente a 5 M), pero ocurren con menos frecuencia (ARO 0.05 frente a 0.15), así que su ALE es menor.
- Los dos escenarios comparten la misma solución. Al sumarlos, el ALE sube a USD 1,050,000, se evitan USD 315,000 y el TCO se paga una sola vez. El beneficio neto es USD 65,000 al año.

Tomados por separado, cada escenario carga el costo completo de la solución con solo una parte del riesgo. Esa es la razón del resultado.

### 4.2 ¿Qué mitigación necesita el escenario 2 para pagarse?

La pregunta busca el punto de equilibrio, por eso se toma un ROSI de 0 %. En ese punto, el ahorro esperado por la reducción del riesgo es igual al costo anual de la solución (Savings = TCO), sin beneficio ni pérdida neta. Como Savings = ALE × factor de mitigación, la condición queda ALE × factor = TCO y, al despejar, factor mínimo = TCO / ALE.

| Escenario | Cálculo | Factor mínimo |
| --- | --- | ---: |
| 2. Con IA | 250,000 / 300,000 | 83.33 % |
| 3. Ambos | 250,000 / 1,050,000 | 23.81 % |

El 83.33 % es posible en teoría, pero difícil de sostener con la evidencia disponible. Está muy por encima del 30 % supuesto y del 32.5 % de reducción de costo que IBM observa entre el uso extensivo de IA y automatización y su ausencia (USD 5.93 M frente a USD 4.00 M, fig. 34). Esa cifra orienta el supuesto, pero no demuestra que estos controles logren el mismo efecto.

En el escenario combinado basta evitar el 23.81 % del ALE. La meta de 30 % queda 6.19 puntos porcentuales por encima de ese umbral.

### 4.3 ¿Aprobar, rechazar o aprobar con condiciones?

**Aprobar con condiciones.** El ROSI combinado es positivo (26 %) y la aplicación es el canal principal de la empresa. Pero el margen es estrecho: USD 65,000 al año sobre USD 250,000, y depende de supuestos (EF, ARO y mitigación). Condiciones propuestas:

1. **Control del presupuesto.** Mantener el TCO en USD 250,000 al año y confirmar que incluye licencias, personal, integración y mantenimiento.
2. **Eficacia de los controles.** Priorizar vulnerabilidades explotables (la explotación es el vector inicial más frecuente, 31 %, según Verizon) y aplicar mínimo privilegio, autenticación reforzada y control de identidades de servicio en IA, APIs e integraciones (el 92 % de las organizaciones con una brecha relacionada con IA no tenía controles de acceso adecuados, según IBM).
3. **Seguimiento trimestral.** Medir cobertura de controles, tiempo de corrección de vulnerabilidades explotables y resultados de pruebas de acceso. Recalcular EF, ARO, mitigación y ROSI con datos reales, y revisar la inversión si la mitigación estimada cae por debajo del 23.81 %.

## 5. Conclusión

La propuesta se justifica solo al cubrir ambos escenarios: evita USD 315,000 al año y deja un beneficio neto esperado de USD 65,000 (ROSI 26 %). El riesgo residual estimado es USD 735,000 al año (1,050,000 − 315,000), por lo que los controles deben mantenerse y evaluarse. Un ROSI positivo es una estimación basada en supuestos: no garantiza ausencia de incidentes ni ahorros efectivos cada año. Por eso la recomendación es aprobar con condiciones y medir si la mitigación real llega al 30 %, con 23.81 % como mínimo aceptable.

## 6. Sustento de los datos

- **IBM (2026).** Fig. 22: USD 5.03 M (sin IA) y USD 6.04 M (con IA). Fig. 20: 25 % de los ataques maliciosos con IA, 64 % sin IA y 11 % indeterminados; el caso simplifica a 25 % y 75 % y conserva el ARO del enunciado. Fig. 34: USD 5.93 M frente a USD 4.00 M (reducción de 32.55 %). P. 6: 92 % sin controles de acceso adecuados.
- **Verizon (2026).** P. 10 y fig. 5: la explotación de vulnerabilidades es el vector inicial más frecuente (31 %).
- **Veracode (2026).** *State of Software Security 2026*, p. 7: el 82 % de las organizaciones tiene deuda de seguridad, es decir, vulnerabilidades conocidas sin corregir por más de un año. La cifra se usa como contexto y no entra en los cálculos.

## Referencias

[1] Universidad Politécnica Salesiana. (s. f.). *Caso de estudio: ¿Se justifica invertir en seguridad? Caso 4: ROSI*. Material de clase.
[2] IBM. (2026). *Cost of a Data Breach Report 2026: The AI tipping point*.
[3] Verizon. (2026). *2026 Data Breach Investigations Report*.
[4] Veracode. (2026). *2026 State of Software Security Report: Prioritize, Protect, Prove*. https://www.veracode.com/wp-content/uploads/2026-State-of-Software-Security-Report.pdf
