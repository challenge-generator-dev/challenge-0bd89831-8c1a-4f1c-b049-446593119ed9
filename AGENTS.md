# AGENTS.md

Instrucciones para el agente de IA que abra este repositorio (Claude Code, Cursor, Codex, Copilot, Gemini). Se cargan solas: no hay que pegar nada en ningun chat.

## Que es este repositorio

Es el codigo base de un reto de aprendizaje de Pragma: **Implementación de algoritmos estructurados en TypeScript**.

| | |
|---|---|
| Tema | Fundamentos de algoritmos |
| Nivel | advanced-l2 |
| Chapter | Backend |
| Especialidad | Java |
| Stack | Java / Spring Boot 3.5 |
| Patron arquitectonico | Hexagonal ligera con núcleo algorítmico puro, casos de uso en la capa de aplicación y adaptadores de consola y persistencia en memoria |
| Tiempo estimado | 10 horas |

## Herramientas

- **TypeScript**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.

## Receta del stack

Esqueleto obligatorio:

- `pom.xml en la raiz`
- `clase con @SpringBootApplication`
- `application.yml en src/main/resources`
- `capa de dominio con entidades y puertos`
- `capa de aplicacion con casos de uso`
- `capa de infraestructura con adaptadores y @RestController`

Trampas conocidas:

- TODA `<version>` del pom va con tres segmentos: la del parent (ej. `3.5.6`) y la de cada dependencia que la lleve (ej. Resilience4j `2.2.0`). `3.4` y `2.0` no existen como artefacto y el build muere resolviendo dependencias.
- Las dependencias que el parent POM gestiona van SIN `<version>`: `spring-boot-starter-web`, `-data-jpa`, `-validation`, `-test`, etc.
- Resilience4j publica un artefacto por linea de Spring Boot. Con Spring Boot 3 va `resilience4j-spring-boot3` con version de tres segmentos (ej. `2.2.0`, no `2.0`). `resilience4j-spring-boot2` es de Spring Boot 2 y rompe el arranque.
- Si usas anotaciones de validacion (`@NotNull`, `@Size`, `@Positive`) declara `spring-boot-starter-validation`: el starter web no las trae.
- El `spring-boot-maven-plugin` tiene que estar en `<build><plugins>` o no se empaqueta ejecutable.
- Spring Boot 3 usa `jakarta.*`, nunca `javax.*`.
- Cada archivo empieza con su `package` y con un `import` por cada clase del proyecto que viva en otro paquete. Usar `PaymentService` desde `infrastructure` sin `import com.x.application.PaymentService` no compila.

Dependencias:

- org.springframework.boot:spring-boot-starter-web
- org.springframework.boot:spring-boot-starter-test
- org.springframework.boot:spring-boot-starter

## Tu tarea

Dejar este proyecto en estado **verificable**: que el comando de verificacion corra sin errores. Escribi los archivos en disco, en este repositorio. No generes ZIPs ni archivos adjuntos.

En orden:

1. Corre `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` y mira que falla.
2. Completa lo que falte de la lista de abajo: manifiesto de dependencias, punto de entrada, capa de interfaz y las capas del patron declarado.
3. Arregla SOLO los errores que impiden compilar o arrancar.
4. Volve a correr `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` hasta que pase.
5. Pará ahí.

## Regla dura: las fases son trabajo del humano

**PROHIBIDO implementar los entregables de las fases.** El valor del reto esta en que la persona los resuelva. Tu trabajo es que tenga un proyecto que arranca; el hueco pedagogico se queda como esta.

No resuelvas nada de esto:

- **Fase 1 — Definición de tipos de datos y operaciones básicas**: Tipo de datos `Producto` y funciones `leerProducto` y `mostrarProducto`.
- **Fase 2 — Implementación de sentencias de control y validaciones**: Funciones `validarProducto` y `manejarProducto` que incluyen validaciones y sentencias de control.
- **Fase 3 — Uso de arreglos y estructuras de datos**: Arreglo `productos` y funciones `agregarProducto`, `eliminarProducto` y `buscarProducto`.
- **Fase 4 — Integración y prueba de algoritmos**: Sistema completo de gestión de productos con pruebas integradas.

Distincion operativa:

- **Arreglar** (si): import faltante, tipo que no existe, dependencia sin declarar, error de sintaxis, archivo referenciado que no existe.
- **No tocar** (no): logica de negocio incompleta, validaciones ausentes, secretos hardcodeados, APIs deprecadas que funcionan, concurrencia insegura, patrones mejorables. Eso es lo que la persona tiene que encontrar.

## Superficie de practica (NO completes)

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs. No toques la logica que el reto pide completar.

- [ ] `src/main/java/com/pragma/inventario/infrastructure/cli/ConsolaInventario.java` — La fase f1 se implementa aqui: este archivo es el ejercicio.
- [ ] `src/main/java/com/pragma/inventario/infrastructure/persistence/ProductoRepository.java` — La pieza p5 (fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/com/pragma/inventario/application/SistemaProductos.java` — La pieza p6 (fase f4) vive aqui: este archivo es su unico dueno (blueprint v2).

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

## Pruebas de aceptacion y ubicacion de la logica

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

La logica de cada pieza va en su archivo; no la muevas a otro.

## Lo que falta y tenes que completar

No se detectaron huecos: estan los archivos declarados, el boilerplate del stack y ninguna referencia quedo colgando. Igual corre el comando de verificacion — que los archivos existan no garantiza que compilen.

### Presentes (17)

- `pom.xml`
- `src/main/java/com/pragma/inventario/domain/model/Producto.java`
- `src/main/java/com/pragma/inventario/domain/model/ResultadoValidacion.java`
- `src/main/java/com/pragma/inventario/domain/model/DecisionManejo.java`
- `src/main/java/com/pragma/inventario/domain/model/ResultadoManejo.java`
- `src/main/java/com/pragma/inventario/domain/port/ProductoRepositoryPort.java`
- `src/main/java/com/pragma/inventario/domain/service/LectorProducto.java`
- `src/main/java/com/pragma/inventario/infrastructure/persistence/ProductoRepository.java`
- `src/main/java/com/pragma/inventario/application/SistemaProductos.java`
- `src/main/java/com/pragma/inventario/domain/service/PresentadorProducto.java`
- `src/main/java/com/pragma/inventario/domain/service/ValidadorProducto.java`
- `src/main/java/com/pragma/inventario/domain/service/ManejadorProducto.java`
- `src/main/java/com/pragma/inventario/infrastructure/cli/ConsolaInventario.java`
- `src/main/resources/application.yml`
- `src/main/java/com/pragma/inventario/InventarioApplication.java`
- `src/test/java/acceptance/f3/AcceptanceTest.java`
- `src/test/java/acceptance/f4/AcceptanceTest.java`

### Capas del patron declarado

Son las capas que la propuesta arquitectonica plantea, marcadas segun existan hoy en el repo. Orientan donde poner el codigo nuevo; no son una condicion para compilar.

- `src/main/java/com/pragma/inventario` (presente)
- `src/main/java/com/pragma/inventario/domain/model` (presente)
- `src/main/java/com/pragma/inventario/domain/port` (presente)
- `src/main/java/com/pragma/inventario/domain/service` (presente)
- `src/main/java/com/pragma/inventario/application` (presente)
- `src/main/java/com/pragma/inventario/infrastructure/config` (ausente)
- `src/main/java/com/pragma/inventario/infrastructure/cli` (presente)
- `src/main/java/com/pragma/inventario/infrastructure/persistence` (presente)
- `src/main/resources` (presente)
- `src/test/java/com/pragma/inventario/integration` (ausente)

## Verificacion

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

El comando tiene que pasar SIN implementar los archivos de la superficie de practica: solo andamiaje.

Ese comando pasando es la definicion de "terminado" para vos.

## Convenciones que tenes que respetar

- Un solo ecosistema: no declares librerias de otro lenguaje ni mezcles gestores de paquetes.
- Toda libreria que uses tiene que estar declarada en el manifiesto de dependencias.
- Todo import declarado tiene que usarse; todo tipo usado tiene que existir o venir de una dependencia declarada.
- El patron es **Hexagonal ligera con núcleo algorítmico puro, casos de uso en la capa de aplicación y adaptadores de consola y persistencia en memoria**: los contratos (interfaces, puertos) los define la capa interna y los implementa la externa, nunca al revés.
- Los archivos que crees llevan implementacion real, no stubs: sin `TODO`, sin cuerpos vacios, sin `// getters y setters`.

## Contexto del candidato

Sirve para calibrar el nivel del codigo, no para resolver las fases.

- Perfil: Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2
- Brecha que el reto ataca: CONSTRUYE algoritmos estructurados aplicando los componentes básicos de lenguajes de programación: Tipos de datos primitivos, operaciones de entrada y salida, sentencias de control, arreglos.

---

*Generado por Challenge Generator — Pragma. `README.md` tiene el enunciado completo del reto para la persona. `PROMPT_MEJORA.md` es la variante para pegar en un chat, si se prefiere ese flujo.*
