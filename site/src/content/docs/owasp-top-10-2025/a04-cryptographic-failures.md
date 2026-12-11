---
title: A04:2025 Cryptographic Failures
description: Fallos relacionados con la criptografía o con su ausencia.
sidebar:
  order: 4
---

## Métricas 2025

32 CWEs mapeadas · tasa de incidencia máxima 13.77 % · promedio 3.80 % · 1,665,348 ocurrencias · 2,185 CVEs.

## CWEs incluidas

- `CWE-259`: uso de contraseña codificada (*hardcoded*).
- `CWE-327`: algoritmo criptográfico roto o riesgoso.
- `CWE-331`: entropía insuficiente.

## ¿Cómo prevenirlo?

- Clasificar los datos que se procesan, almacenan o transmiten.
- Cifrar todos los datos confidenciales en reposo y en tránsito, con protocolos seguros.
- Evitar funciones hash en desuso como MD5 o SHA-1.
- Guardar las llaves sensibles en un **HSM** (*Hardware Security Module*) y rotarlas.
- Prepararse para la **criptografía post-cuántica** en sistemas de alto riesgo.

## Escenarios

- **Cifrado automático en base de datos** que se descifra al consultar: un ataque de SQL Injection recupera tarjetas de crédito en texto claro.
- **Contraseñas con hashes simples o sin *salt***: tras una fuga de la base de datos, se exponen con *rainbow tables*.

## Firmas digitales

- **Firma:** se calcula un hash del archivo y se cifra con la llave privada (por ejemplo, RSA) junto con el certificado.
- **Verificación:** el equipo receptor recalcula el hash del programa, descifra la firma con la llave pública y valida el certificado contra una autoridad de confianza.

## Criptografía post-cuántica

Transición recomendada por el gobierno de EE. UU. y NIST hacia nuevos algoritmos resistentes a computadoras cuánticas.
