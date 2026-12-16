# Implementación de algoritmos estructurados en TypeScript

El sistema de gestión de inventario requiere la implementación de algoritmos estructurados para procesar datos de productos. Los productos tienen atributos como nombre, precio, stock y categoría. El sistema debe prohibir precios negativos y nombres duplicados. Además, debe manejar correctamente los casos borde del dominio, como productos con stock cero o categorías inválidas.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Fundamentos de algoritmos |
| **Nivel** | advanced-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 10 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y ejecutar el comando de verificación antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y ejecuta `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Si el comando falla, revisa el mensaje: puede deberse a bloques de práctica (`TODO(reto)`) todavía vacíos; el resto del repositorio no debería romperlo.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** Ejecuta `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`; debe terminar sin errores. Si falla, revisa el mensaje antes de tocar código.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Definición de tipos de datos y operaciones básicas

**Objetivo:** Definir los tipos de datos primitivos y realizar operaciones de entrada y salida para productos.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Crea un tipo de datos para representar un producto con sus atributos.
- Implementa una función para leer la información de un producto desde la entrada estándar.
- Implementa una función para mostrar la información de un producto en la salida estándar.

**Entregable:** Tipo de datos `Producto` y funciones `leerProducto` y `mostrarProducto`.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que los tipos de datos primitivos en TypeScript incluyen números, cadenas y booleanos.
- Las operaciones de entrada y salida pueden realizarse utilizando `console.log` y `console.readLine`.

</details>

### Fase 2: Implementación de sentencias de control y validaciones

**Objetivo:** Implementar sentencias de control para validar los atributos de los productos y manejar casos borde.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Agrega validaciones para prohibir precios negativos y nombres duplicados.
- Implementa sentencias de control para manejar productos con stock cero o categorías inválidas.

**Entregable:** Funciones `validarProducto` y `manejarProducto` que incluyen validaciones y sentencias de control.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza sentencias `if`, `else` y `switch` para implementar las validaciones y manejo de casos borde.
- Recuerda que los nombres duplicados pueden verificarse utilizando un conjunto (`Set`).

</details>

### Fase 3: Uso de arreglos y estructuras de datos

**Objetivo:** Utilizar arreglos para almacenar y procesar una colección de productos.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Crea un arreglo para almacenar productos.
- Implementa funciones para agregar, eliminar y buscar productos en el arreglo.

**Entregable:** Arreglo `productos` y funciones `agregarProducto`, `eliminarProducto` y `buscarProducto`.

<details>
<summary>Pistas de conocimiento</summary>

- Los arreglos en TypeScript se pueden crear utilizando corchetes `[]` y se pueden manipular utilizando métodos como `push`, `pop` y `find`.
- Recuerda que los arreglos pueden contener objetos de tipo `Producto`.

</details>

### Fase 4: Integración y prueba de algoritmos

**Objetivo:** Integrar y probar los algoritmos implementados en las fases anteriores.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Integra las funciones implementadas en las fases anteriores para crear un flujo completo de gestión de productos.
- Prueba el sistema con diferentes casos de prueba, incluyendo casos borde y errores comunes.

**Entregable:** Sistema completo de gestión de productos con pruebas integradas.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza un enfoque de prueba de caja negra para probar el sistema con diferentes entradas y verificar los resultados esperados.
- Recuerda que los casos de prueba deben cubrir tanto los casos felices como los casos borde y errores comunes.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son los tipos de datos primitivos y cómo se utilizan en TypeScript?
- **paraQueSirve**: ¿Para qué sirven las sentencias de control en la validación de atributos de productos?
- **comoSeUsa**: ¿Cómo se utilizan los arreglos para almacenar y procesar una colección de productos?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar algoritmos estructurados y cómo se pueden evitar?
- **queDecisionesImplica**: ¿Qué decisiones implica la integración y prueba de algoritmos en un sistema de gestión de productos?

## Criterios de Evaluacion

- Definición correcta de tipos de datos primitivos y operaciones básicas de entrada y salida.
- Implementación de sentencias de control para validar atributos de productos y manejar casos borde.
- Uso correcto de arreglos para almacenar y procesar una colección de productos.
- Integración y prueba efectiva de algoritmos en un sistema de gestión de productos.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Definición de tipos de datos y operaciones básicas | tipos primitivos y conversión en operaciones de entrada | — | leerProducto construye un Producto a partir de una entrada de texto y rechaza campos faltantes o valores que no son números válidos.; mostrarProducto devuelve una línea de texto con los atributos del producto y un texto por defecto para atributos opcionales ausentes. | — | — |
| f1 — Definición de tipos de datos y operaciones básicas | operaciones de salida y formateo de primitivos | — | leerProducto construye un Producto a partir de una entrada de texto y rechaza campos faltantes o valores que no son números válidos.; mostrarProducto devuelve una línea de texto con los atributos del producto y un texto por defecto para atributos opcionales ausentes. | — | — |
| f2 — Implementación de sentencias de control y validaciones | validación con sentencias de control y acumulación de errores | — | validarProducto devuelve valido=false con motivos específicos para precio no positivo, stock negativo o nombre vacío.; manejarProducto acepta productos válidos, rechaza inválidos con sus motivos y trata valores límite con una decisión explícita. | — | — |
| f2 — Implementación de sentencias de control y validaciones | decisiones de flujo con if/else y switch sobre casos borde | — | validarProducto devuelve valido=false con motivos específicos para precio no positivo, stock negativo o nombre vacío.; manejarProducto acepta productos válidos, rechaza inválidos con sus motivos y trata valores límite con una decisión explícita. | — | — |
| f3 — Uso de arreglos y estructuras de datos | adaptador de salida con arreglos: inserción, eliminación y búsqueda | `src/main/java/com/pragma/inventario/infrastructure/persistence/ProductoRepository.java:ProductoRepository` | agregarProducto incorpora un producto al arreglo y rechaza un id duplicado sin alterar la colección.; eliminarProducto y buscarProducto distinguen el éxito de la inexistencia del id solicitado. | `src/test/java/acceptance/f3/AcceptanceTest.java` | `mvn -q -B test -Dtest='acceptance.f3.AcceptanceTest'` |
| f4 — Integración y prueba de algoritmos | integración de algoritmos y mapeo de errores de colaboradores | `src/main/java/com/pragma/inventario/application/SistemaProductos.java:SistemaProductos` | registrarProducto integra la entrada cruda, la validación y el almacenamiento, y devuelve un resultado de éxito o rechazo con motivos.; Un fallo del repositorio o una eliminación de un id inexistente se reportan como errores controlados sin corromper el estado. | `src/test/java/acceptance/f4/AcceptanceTest.java` | `mvn -q -B test -Dtest='acceptance.f4.AcceptanceTest'` |

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Herramientas

- **TypeScript**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.

## Verificacion

Ejecuta este comando; debe terminar sin errores. Si falla, revisa el mensaje antes de tocar codigo:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
