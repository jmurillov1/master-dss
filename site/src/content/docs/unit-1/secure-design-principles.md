---
title: Los 8 principios de diseño seguro
description: Principios para diseñar aplicaciones seguras desde el origen.
sidebar:
  order: 4
---

1. **Minimizar el área de ataque.** Deshabilitar módulos o componentes innecesarios; no todas las funcionalidades deben ser públicas.
2. **Seguridad por defecto.** La configuración predeterminada debe dar una experiencia segura.
3. **Privilegios mínimos.** Usuarios y procesos con los privilegios mínimos para completar sus tareas.
4. **Validación de datos de entrada.** No confiar en datos del usuario, de la infraestructura, de entidades externas ni de bases de datos.
5. **Defensa en profundidad.** Controles en cada capa y subsistema de la aplicación.
6. **Control seguro de errores.** Ante un error, el sistema se mantiene en un estado seguro; las respuestas no deben mostrar cómo fue desarrollada la aplicación.
7. **Separación de funciones.** Funciones y privilegios separados entre los distintos perfiles.
8. **Evitar la seguridad por oscuridad.** La seguridad no puede basarse solo en ocultar detalles; requiere buen diseño, control de acceso y auditorías periódicas.

## Cómo usarlos

Cuando analices un fallo (un incidente real o una categoría OWASP), pregunta qué principios se incumplieron. Por ejemplo, una inyección incumple la **validación de datos de entrada** y la **defensa en profundidad**; un acceso indebido a datos ajenos incumple **privilegios mínimos**.
