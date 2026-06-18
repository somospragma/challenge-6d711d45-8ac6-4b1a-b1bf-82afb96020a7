# Aplicación de principios SOLID, KISS, YAGNI y DRY en un proyecto de gestión de tareas

Una empresa de desarrollo de software necesita mejorar la calidad de su código en un proyecto de gestión de tareas. El objetivo es aplicar principios de código limpio como SOLID, KISS, YAGNI y DRY para hacer el código más legible, mantenible y escalable.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Principios de código limpio |
| **Nivel** | junior-l1 |
| **Tipo** | practical |
| **Tiempo estimado** | 3-4 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Identificación de problemas en el código existente

**Objetivo:** Identificar áreas del código que violan los principios de código limpio y proponer mejoras.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Analiza el código existente y encuentra ejemplos de violaciones a los principios SOLID, KISS, YAGNI y DRY.
- Documenta cada violación encontrada y propone una solución para corregirla.

**Entregable:** Documento con las violaciones encontradas y las soluciones propuestas.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que el principio de responsabilidad única implica que una clase debe tener una sola razón para cambiar.
- El principio de abierto/cerrado sugiere que el software debe estar abierto para extensión pero cerrado para modificación.

</details>

### Fase 2: Refactorización del código

**Objetivo:** Aplicar los principios de código limpio para refactorizar el código existente.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Usa las soluciones propuestas en la fase anterior para refactorizar el código.
- Aplica los principios SOLID, KISS, YAGNI y DRY para mejorar la estructura y calidad del código.

**Entregable:** Código refactorizado siguiendo los principios de código limpio.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que el principio de sustitución de Liskov implica que los objetos de una superclase deben ser reemplazables por objetos de sus subclases sin afectar el comportamiento del programa.
- El principio de segregación de interfaces sugiere que ninguna clase debería ser forzada a implementar interfaces que no usa.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es el principio de responsabilidad única y cómo se aplica en el código refactorizado?
- **paraQueSirve**: ¿Para qué sirve el principio de abierto/cerrado en el contexto del proyecto de gestión de tareas?
- **comoSeUsa**: ¿Cómo se aplica el principio de sustitución de Liskov en la refactorización del código?
- **erroresComunes**: ¿Qué errores comunes se encontraron al aplicar el principio de segregación de interfaces?
- **queDecisionesImplica**: ¿Qué decisiones implica aplicar el principio YAGNI en la refactorización del código?

## Criterios de Evaluacion

- Identificación de violaciones a los principios de código limpio en el código existente.
- Propuesta de soluciones para corregir las violaciones encontradas.
- Refactorización del código aplicando los principios SOLID, KISS, YAGNI y DRY.
- Aplicación correcta de los principios de código limpio en el código refactorizado.
- Justificación de las decisiones tomadas durante la refactorización basada en los principios de código limpio.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
