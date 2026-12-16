# Prompt para Mejorar el Codigo Base

Copia y pega el contenido del bloque de abajo en un asistente de IA (Claude, ChatGPT)
para obtener el proyecto completo y arrancable. Guarda los archivos que te devuelva en la
carpeta del repo, respetando exactamente las rutas.

Si preferis trabajar en tu editor con un agente local (Claude Code, Cursor, Copilot), usa `AGENTS.md` en vez de este archivo: dice lo mismo pero para que escriba los archivos en disco.

## Las dos reglas que no se negocian

1. **Completa el boilerplate.** Todo lo que el proyecto necesita para compilar y arrancar: manifiesto de dependencias, punto de entrada, configuracion, capa de interfaz, y las capas del patron arquitectonico declarado. Eso es andamiaje y es tu trabajo.
2. **NO resuelvas el reto.** Los entregables de las fases son el trabajo de la persona. El hueco pedagogico se deja como esta: el proyecto arranca, pero lo que el reto pide implementar NO esta implementado.

Dicho de otra forma: si algo impide compilar, arreglalo. Si algo es logica de negocio incompleta, validaciones ausentes, un secreto hardcodeado o un patron mejorable, dejalo exactamente como esta — es lo que la persona tiene que encontrar.

## Superficie de practica — NO resuelvas

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs.

- `src/main/java/com/pragma/inventario/infrastructure/cli/ConsolaInventario.java` — La fase f1 se implementa aqui: este archivo es el ejercicio.
- `src/main/java/com/pragma/inventario/infrastructure/persistence/ProductoRepository.java` — La pieza p5 (fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/com/pragma/inventario/application/SistemaProductos.java` — La pieza p6 (fase f4) vive aqui: este archivo es su unico dueno (blueprint v2).

## Herramientas

- **TypeScript**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2

### Brecha de conocimiento
CONSTRUYE algoritmos estructurados aplicando los componentes básicos de lenguajes de programación: Tipos de datos primitivos, operaciones de entrada y salida, sentencias de control, arreglos.

### Reto
- Tema: Fundamentos de algoritmos
- Seniority: advanced-l2
- Tipo: practical
- Título: Implementación de algoritmos estructurados en TypeScript
- Tiempo estimado: 10 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 1: Definición de tipos de datos y operaciones básicas — objetivo: Definir los tipos de datos primitivos y realizar operaciones de entrada y salida para productos. — entregable (NO resolver): Tipo de datos `Producto` y funciones `leerProducto` y `mostrarProducto`.
- Fase 2: Implementación de sentencias de control y validaciones — objetivo: Implementar sentencias de control para validar los atributos de los productos y manejar casos borde. — entregable (NO resolver): Funciones `validarProducto` y `manejarProducto` que incluyen validaciones y sentencias de control.
- Fase 3: Uso de arreglos y estructuras de datos — objetivo: Utilizar arreglos para almacenar y procesar una colección de productos. — entregable (NO resolver): Arreglo `productos` y funciones `agregarProducto`, `eliminarProducto` y `buscarProducto`.
- Fase 4: Integración y prueba de algoritmos — objetivo: Integrar y probar los algoritmos implementados en las fases anteriores. — entregable (NO resolver): Sistema completo de gestión de productos con pruebas integradas.

Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 0 — ¿Esto es un proyecto o una carcasa?
Antes de extraer archivos, leé el Briefing (si está) y diagnosticá el adjunto.

Es CARCASA si ocurre CUALQUIERA de estas:
- No hay manifiesto de dependencias del stack del briefing (manifest.json de VTEX IO / package.json / pom.xml / build.gradle / requirements.txt / go.mod / *.tf / *.csproj, según corresponda)
- Hay un "binario" que en realidad es un comentario ("no puede ser mostrado como texto plano", placeholder .fig/.docx vacío)
- Los markdowns ya completan entregables de fases posteriores ("se implementó fade-in", lista de áreas ya resuelta)

Si es CARCASA:
- MATERIALIZÁ un proyecto que arranca en el stack del briefing (VTEX IO Store Framework, Angular, Terraform, pytest, Nest, etc.). Incluí manifiesto, punto de entrada y capa de interfaz reales.
- NO copies los markdowns de "solución" como si fueran el producto. Son ruido de generación.
- NO resuelvas las fases del briefing (están marcadas PROHIBIDO). Dejá el hueco pedagógico: el flujo existe, las microinteracciones/calidad/infra que el reto pide NO están hechas.
- Después seguí al PASO 5 (entrega de archivos).

Si es un proyecto REAL (manifiesto + código que compila o arranca):
- Seguí PASO 1 en adelante. 🔴 compilación sí. 🟡 pedagógico no.

PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Entrega de archivos
Entregá cada archivo con su ruta completa, respetando exactamente la estructura de rutas
indicada por los marcadores: un bloque por archivo, precedido por su ruta. No generes ZIPs
ni archivos adjuntos.
La entrega debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: Entregá los archivos completos al finalizar. No preguntes si el usuario
quiere recibirlos. Simplemente entregalos; No debes desplegar en el chat el resumen de lo que arreglaste, solo entregá los archivos.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación, placeholders o binarios fake, NO la reproduzcas:
aplicá PASO 0 (materializar el proyecto del briefing). Reproducir la carcasa es un fallo.
No agregues texto después del último archivo entregado
No preguntes si el usuario quiere los archivos: simplemente entregalos siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:

// === ARCHIVO: pom.xml ===
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.13</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>reto</artifactId>
    <version>1.0.0</version>
    <name>reto</name>

    <properties>
        <java.version>21</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

// === ARCHIVO: src/main/java/com/pragma/inventario/domain/model/Producto.java ===
package com.pragma.inventario.domain.model;

/**
 * Representa la fotografía inmutable de un producto dentro del inventario.
 *
 * <p>El record actúa exclusivamente como estructura de transporte de datos: no
 * valida reglas de negocio, no normaliza valores y no depende de frameworks ni
 * de mecanismos de persistencia. Esas responsabilidades pertenecen a las
 * piezas de lectura, validación y manejo del dominio.</p>
 *
 * <p>Los seis primeros componentes forman parte del contrato obligatorio de un
 * producto. La descripción es opcional y puede ser {@code null} cuando la
 * fuente de entrada no la suministra. La obligatoriedad efectiva se comprueba
 * en la frontera de lectura antes de construir una instancia.</p>
 *
 * @param id identificador externo y único del producto
 * @param nombre nombre comercial utilizado también para detectar duplicados
 * @param precio precio unitario expresado como número de punto flotante
 * @param stock cantidad entera disponible en inventario
 * @param categoria categoría textual que posteriormente será normalizada
 * @param activo indicador del estado comercial del producto
 * @param descripcion información complementaria opcional; puede ser {@code null}
 */
public record Producto(
        String id,
        String nombre,
        double precio,
        int stock,
        String categoria,
        boolean activo,
        String descripcion) {
}

// === ARCHIVO: src/main/java/com/pragma/inventario/domain/model/ResultadoValidacion.java ===
package com.pragma.inventario.domain.model;

import java.util.List;

/**
 * Resultado inmutable de evaluar todas las reglas de validación de un producto.
 *
 * <p>Una validación exitosa se representa con {@code valido=true} y una lista
 * vacía de motivos. Cuando existen errores, {@code valido=false} y la lista
 * contiene todos los motivos acumulados, de modo que el llamador no necesita
 * repetir la validación para descubrir el siguiente problema.</p>
 *
 * <p>La lista recibida se copia de forma defensiva durante la construcción. Por
 * tanto, modificaciones posteriores sobre la colección original no alteran el
 * resultado y la colección expuesta por el record no puede modificarse.</p>
 *
 * @param valido indica si el producto satisface todas las reglas evaluadas
 * @param motivos errores acumulados; una referencia {@code null} se interpreta
 *                como una colección vacía
 */
public record ResultadoValidacion(boolean valido, List<String> motivos) {

    /**
     * Construye el resultado garantizando que sus motivos sean inmutables.
     */
    public ResultadoValidacion {
        motivos = motivos == null ? List.of() : List.copyOf(motivos);
    }
}

// === ARCHIVO: src/main/java/com/pragma/inventario/domain/model/DecisionManejo.java ===
package com.pragma.inventario.domain.model;

/**
 * Decisión tipada que resume el desenlace del procesamiento de un producto.
 *
 * <p>El uso de este enum evita comparar cadenas libres para decidir si un
 * producto puede persistirse, si debe informarse una condición especial o si la
 * operación fue rechazada. Cada valor tiene un significado estable para la
 * aplicación, la consola y las pruebas.</p>
 */
public enum DecisionManejo {

    /**
     * El producto superó las validaciones y conserva todos sus valores de
     * entrada, por lo que puede continuar hacia la operación solicitada.
     */
    ACEPTADO,

    /**
     * El producto es válido, pero alguno de sus valores fue llevado a una forma
     * canónica, como una categoría recortada y convertida a mayúsculas.
     */
    NORMALIZADO,

    /**
     * El producto es válido, pero su stock es cero; se informa la condición y
     * se actualiza su estado comercial según las reglas del dominio.
     */
    SIN_STOCK,

    /**
     * La lectura, la validación o una regla de unicidad impidió completar la
     * operación. Un producto rechazado nunca debe llegar al repositorio.
     */
    RECHAZADO
}

// === ARCHIVO: src/main/java/com/pragma/inventario/domain/model/ResultadoManejo.java ===
package com.pragma.inventario.domain.model;

import java.util.List;

/**
 * Resultado inmutable de una operación de manejo sobre un producto.
 *
 * <p>Combina la decisión algorítmica, el producto resultante cuando existe y los
 * motivos que explican rechazos o condiciones especiales. La aplicación puede
 * traducir errores de lectura o del puerto a esta estructura sin propagar
 * excepciones hacia la interfaz de consola.</p>
 *
 * <p>El producto puede ser {@code null} cuando la entrada no pudo convertirse o
 * cuando una eliminación no encontró el identificador solicitado. Los motivos
 * siempre se copian de forma defensiva y se exponen como una colección
 * inmutable; una referencia {@code null} se normaliza a una lista vacía.</p>
 *
 * @param decision desenlace tipado de la operación
 * @param producto producto aceptado, normalizado o afectado; puede ser
 *                 {@code null} si no existe un resultado material
 * @param motivos explicaciones legibles de errores o condiciones del flujo
 */
public record ResultadoManejo(
        DecisionManejo decision,
        Producto producto,
        List<String> motivos) {

    /**
     * Construye un resultado cuyo contenido no puede alterarse mediante la
     * colección entregada por el llamador.
     */
    public ResultadoManejo {
        motivos = motivos == null ? List.of() : List.copyOf(motivos);
    }
}

// === ARCHIVO: src/main/java/com/pragma/inventario/domain/port/ProductoRepositoryPort.java ===
package com.pragma.inventario.domain.port;

import com.pragma.inventario.domain.model.Producto;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida que define las operaciones de persistencia requeridas por el
 * dominio de inventario.
 *
 * <p>La capa de aplicación depende únicamente de este contrato. Los detalles
 * del almacenamiento —arreglo en memoria, base de datos u otro mecanismo— viven
 * en la infraestructura y no se filtran al núcleo algorítmico.</p>
 *
 * <p>Las implementaciones deben preservar la integridad de su estado ante
 * operaciones fallidas y no deben exponer estructuras internas mutables. Las
 * comparaciones de nombres para detectar duplicados ignoran mayúsculas y
 * espacios exteriores.</p>
 */
public interface ProductoRepositoryPort {

    /**
     * Agrega un producto nuevo al almacenamiento.
     *
     * @param producto producto válido que será incorporado
     * @return el producto almacenado
     * @throws IllegalArgumentException si el identificador ya existe o si el
     *                                  producto no puede agregarse
     */
    Producto agregarProducto(Producto producto);

    /**
     * Elimina el producto asociado al identificador suministrado.
     *
     * @param id identificador del producto buscado
     * @return {@code true} si existía y fue eliminado; {@code false} si no se
     *         encontró ningún producto con ese identificador
     */
    boolean eliminarProducto(String id);

    /**
     * Busca un producto por su identificador sin modificar el almacenamiento.
     *
     * @param id identificador del producto buscado
     * @return un {@link Optional} con el producto encontrado, o vacío cuando no
     *         existe una coincidencia
     */
    Optional<Producto> buscarProducto(String id);

    /**
     * Obtiene una fotografía de todos los productos almacenados.
     *
     * @return colección de productos que no expone ni permite modificar la
     *         estructura interna del repositorio
     */
    List<Producto> listarProductos();

    /**
     * Determina si ya existe un producto cuyo nombre coincide con el indicado,
     * ignorando mayúsculas y espacios exteriores.
     *
     * @param nombre nombre que se desea comprobar
     * @return {@code true} si existe un duplicado según la comparación del
     *         dominio; {@code false} en caso contrario
     */
    boolean existeNombre(String nombre);
}

// === ARCHIVO: src/main/java/com/pragma/inventario/domain/service/LectorProducto.java ===
package com.pragma.inventario.domain.service;

import com.pragma.inventario.domain.model.Producto;

import java.util.Map;

/**
 * Pieza algorítmica p1: convierte una entrada textual en un {@link Producto}.
 *
 * <p>La clase no mantiene estado entre invocaciones y puede utilizarse mediante
 * su constructor público sin argumentos. Su responsabilidad se limita a leer,
 * recortar y convertir los campos; las reglas de negocio como precios positivos,
 * categorías permitidas, stock válido o nombres duplicados se evalúan en fases
 * posteriores.</p>
 *
 * <p>Los campos {@code id}, {@code nombre}, {@code precio}, {@code stock},
 * {@code categoria} y {@code activo} son obligatorios. La descripción es
 * opcional y conserva su contenido original, incluido un posible valor vacío.
 * Toda ausencia o conversión inválida produce una
 * {@link IllegalArgumentException} cuyo mensaje identifica el campo afectado.</p>
 */
public class LectorProducto {

    /**
     * Crea una instancia sin estado de la pieza de lectura.
     */
    public LectorProducto() {
        // Constructor explícito requerido por el contrato de las piezas p1-p4.
    }

    /**
     * Lee y convierte los valores de un producto desde un mapa de cadenas.
     *
     * @param entradaCruda valores de entrada indexados por nombre de campo
     * @return producto construido con los valores convertidos
     * @throws IllegalArgumentException si falta un campo obligatorio, si un
     *                                  valor numérico no puede convertirse, si
     *                                  el precio no es finito o si el indicador
     *                                  activo no es {@code true} o {@code false}
     */
    public Producto leerProducto(Map<String, String> entradaCruda) {
        if (entradaCruda == null) {
            throw new IllegalArgumentException(
                    "La entrada del producto es obligatoria y no puede ser nula.");
        }

        String id = leerCampoObligatorio(entradaCruda, "id");
        String nombre = leerCampoObligatorio(entradaCruda, "nombre");
        double precio = leerPrecio(entradaCruda);
        int stock = leerStock(entradaCruda);
        String categoria = leerCampoObligatorio(entradaCruda, "categoria");
        boolean activo = leerActivo(entradaCruda);
        String descripcion = leerDescripcion(entradaCruda);

        return new Producto(
                id, nombre, precio, stock, categoria, activo, descripcion);
    }

    /**
     * Obtiene un campo requerido, comprueba su presencia efectiva y elimina los
     * espacios exteriores antes de entregarlo al flujo de conversión.
     */
    private String leerCampoObligatorio(
            Map<String, String> entradaCruda, String campo) {
        if (!entradaCruda.containsKey(campo)) {
            throw new IllegalArgumentException(
                    "El campo '" + campo + "' es obligatorio y no fue suministrado.");
        }

        String valor = entradaCruda.get(campo);
        if (valor == null) {
            throw new IllegalArgumentException(
                    "El campo '" + campo + "' es obligatorio y no puede ser nulo.");
        }
        if (valor.isBlank()) {
            throw new IllegalArgumentException(
                    "El campo '" + campo + "' es obligatorio y no puede estar vacio.");
        }

        return valor.trim();
    }

    /**
     * Convierte el precio y rechaza tanto formatos inválidos como NaN e
     * infinitos. La validación de rangos de negocio se realiza posteriormente.
     */
    private double leerPrecio(Map<String, String> entradaCruda) {
        String texto = leerCampoObligatorio(entradaCruda, "precio");
        final double precio;

        try {
            precio = Double.parseDouble(texto);
        } catch (NumberFormatException excepcion) {
            throw new IllegalArgumentException(
                    "El campo 'precio' debe contener un numero decimal valido.",
                    excepcion);
        }

        if (!Double.isFinite(precio)) {
            throw new IllegalArgumentException(
                    "El campo 'precio' debe contener un numero finito.");
        }

        return precio;
    }

    /**
     * Convierte el stock a un entero sin imponer todavía la regla de no
     * negatividad, que pertenece a la validación del producto.
     */
    private int leerStock(Map<String, String> entradaCruda) {
        String texto = leerCampoObligatorio(entradaCruda, "stock");

        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException excepcion) {
            throw new IllegalArgumentException(
                    "El campo 'stock' debe contener un numero entero valido.",
                    excepcion);
        }
    }

    /**
     * Acepta exclusivamente las representaciones true y false, sin distinguir
     * mayúsculas después de recortar los espacios exteriores.
     */
    private boolean leerActivo(Map<String, String> entradaCruda) {
        String texto = leerCampoObligatorio(entradaCruda, "activo");

        if ("true".equalsIgnoreCase(texto)) {
            return true;
        }
        if ("false".equalsIgnoreCase(texto)) {
            return false;
        }

        throw new IllegalArgumentException(
                "El campo 'activo' solo admite los valores 'true' o 'false'.");
    }

    /**
     * Recupera la descripción opcional sin exigir presencia ni contenido. Una
     * clave ausente o asociada a {@code null} produce una descripción nula.
     */
    private String leerDescripcion(Map<String, String> entradaCruda) {
        return entradaCruda.get("descripcion");
    }
}

// === ARCHIVO: src/main/java/com/pragma/inventario/infrastructure/persistence/ProductoRepository.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.pragma.inventario.infrastructure.persistence;

import com.pragma.inventario.domain.model.Producto;
import com.pragma.inventario.domain.port.ProductoRepositoryPort;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Adaptador de persistencia en memoria para el inventario de productos.
 *
 * <p>La colección se mantiene exclusivamente en el arreglo privado
 * {@code productos}. Toda operación que modifica su tamaño crea un arreglo
 * nuevo; las consultas trabajan sobre copias para impedir que un llamador
 * altere el estado interno del repositorio.</p>
 */
public class ProductoRepository implements ProductoRepositoryPort {

    private Producto[] productos;

    /**
     * Crea un repositorio vacío sin depender de una base de datos ni de un
     * contenedor de inversión de dependencias.
     */
    public ProductoRepository() {
        this.productos = new Producto[0];
    }

    /**
     * Inserta un producto después de comprobar que su identificador y su nombre
     * no estén registrados. El arreglo original no se modifica si alguna
     * comprobación falla.
     */
    @Override
    public Producto agregarProducto(Producto producto) {
      throw new UnsupportedOperationException("TODO(reto): agregarProducto");
    }

    /**
     * Localiza el identificador y compacta los elementos restantes en un
     * arreglo nuevo. Si no hay coincidencia, conserva intacto el arreglo actual.
     */
    @Override
    public boolean eliminarProducto(String id) {
      throw new UnsupportedOperationException("TODO(reto): eliminarProducto");
    }

    /**
     * Recorre la colección sin modificarla y devuelve el primer producto cuyo
     * identificador coincide exactamente con el solicitado.
     */
    @Override
    public Optional<Producto> buscarProducto(String id) {
      throw new UnsupportedOperationException("TODO(reto): buscarProducto");
    }

    /**
     * Entrega una copia inmutable de la colección, de modo que agregar,
     * eliminar o reemplazar elementos en el resultado no afecte al repositorio.
     */
    @Override
    public List<Producto> listarProductos() {
      throw new UnsupportedOperationException("TODO(reto): listarProductos");
    }

    /**
     * Comprueba nombres sobre una copia del arreglo aplicando trim e
     * insensibilidad a mayúsculas, igual que la regla de duplicados del alta.
     */
    @Override
    public boolean existeNombre(String nombre) {
      throw new UnsupportedOperationException("TODO(reto): existeNombre");
    }

    private boolean nombresCoinciden(String primerNombre, String segundoNombre) {
      throw new UnsupportedOperationException("TODO(reto): nombresCoinciden");
    }

    private boolean esTextoVacio(String valor) {
      throw new UnsupportedOperationException("TODO(reto): esTextoVacio");
    }
}

// === ARCHIVO: src/main/java/com/pragma/inventario/application/SistemaProductos.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.pragma.inventario.application;

import com.pragma.inventario.domain.model.Producto;
import com.pragma.inventario.domain.model.ResultadoManejo;
import com.pragma.inventario.domain.port.ProductoRepositoryPort;
import com.pragma.inventario.domain.service.LectorProducto;
import com.pragma.inventario.domain.service.ManejadorProducto;
import com.pragma.inventario.domain.service.ValidadorProducto;
import com.pragma.inventario.infrastructure.persistence.ProductoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * Caso de uso que integra las piezas algorítmicas del inventario.
 *
 * <p>Coordina la lectura de la entrada, la validación, la regla de unicidad de
 * nombres, la decisión de manejo y la persistencia a través del puerto
 * {@link ProductoRepositoryPort}. Ningún fallo de lectura o del repositorio se
 * propaga hacia la interfaz: cada uno se traduce a un {@link ResultadoManejo}.</p>
 */
@Service
public class SistemaProductos {

    private final LectorProducto lectorProducto;
    private final ValidadorProducto validadorProducto;
    private final ManejadorProducto manejadorProducto;
    private final ProductoRepositoryPort repositorio;

    /**
     * Crea el caso de uso con todas sus dependencias explícitas.
     *
     * @param lectorProducto lector de la entrada cruda del producto
     * @param validadorProducto validador de las reglas del dominio
     * @param manejadorProducto pieza que decide el desenlace del producto
     * @param repositorio puerto de persistencia del inventario
     */
    public SistemaProductos(
            LectorProducto lectorProducto,
            ValidadorProducto validadorProducto,
            ManejadorProducto manejadorProducto,
            ProductoRepositoryPort repositorio) {
        if (repositorio == null) {
            throw new IllegalArgumentException(
                    "El repositorio de productos es obligatorio para operar el inventario.");
        }
        this.lectorProducto = lectorProducto != null ? lectorProducto : new LectorProducto();
        this.validadorProducto = validadorProducto != null
                ? validadorProducto : new ValidadorProducto();
        this.manejadorProducto = manejadorProducto != null
                ? manejadorProducto : new ManejadorProducto();
        this.repositorio = repositorio;
    }

    /**
     * Constructor usado por el contenedor de Spring: solo recibe el puerto de
     * persistencia; las piezas algorítmicas se construyen sin estado adicional.
     *
     * @param repositorio puerto de persistencia del inventario
     */
    @Autowired
    public SistemaProductos(ProductoRepositoryPort repositorio) {
        this(new LectorProducto(), new ValidadorProducto(),
                new ManejadorProducto(), repositorio);
    }

    /**
     * Ejecuta el flujo completo de registro de un producto.
     *
     * @param entradaCruda valores textuales del producto indexados por campo
     * @return resultado controlado de la operación
     */
    public ResultadoManejo registrarProducto(Map<String, String> entradaCruda) {
      throw new UnsupportedOperationException("TODO(reto): registrarProducto");
    }

    /**
     * Elimina un producto por su identificador sin propagar fallos del puerto.
     *
     * @param id identificador del producto que se desea eliminar
     * @return resultado aceptado si existía, o un rechazo controlado
     */
    public ResultadoManejo eliminarProducto(String id) {
      throw new UnsupportedOperationException("TODO(reto): eliminarProducto");
    }

    /**
     * Obtiene la fotografía actual del inventario.
     *
     * @return productos almacenados, o una lista vacía si el puerto falla
     */
    public List<Producto> listarProductos() {
      throw new UnsupportedOperationException("TODO(reto): listarProductos");
    }

    /**
     * Construye un rechazo controlado con un único motivo legible.
     */
    private ResultadoManejo rechazo(Producto producto, String motivo) {
      throw new UnsupportedOperationException("TODO(reto): rechazo");
    }

    /**
     * Traduce un fallo del puerto a un resultado de error de almacenamiento.
     */
    private ResultadoManejo errorAlmacenamiento(
            Producto producto, String operacion, RuntimeException excepcion) {
              throw new UnsupportedOperationException("TODO(reto): errorAlmacenamiento");
            }

    /**
     * Obtiene un detalle estable del fallo sin exponer la traza al llamador.
     */
    private String describirFallo(RuntimeException excepcion) {
      throw new UnsupportedOperationException("TODO(reto): describirFallo");
    }

    /**
     * Registro del proveedor del puerto de persistencia para el contenedor de Spring.
     */
    @Configuration
    static class ProveedorRepositorioConfig {

        @Bean
        ProductoRepositoryPort productoRepositoryPort() {
            return new ProductoRepository();
        }
    }
}

// === ARCHIVO: src/main/java/com/pragma/inventario/domain/service/PresentadorProducto.java ===
package com.pragma.inventario.domain.service;

import com.pragma.inventario.domain.model.Producto;

import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * Pieza algorítmica p2: presenta un producto como una línea de texto estable.
 *
 * <p>No imprime directamente, no modifica el producto y produce un formato
 * determinista. El precio siempre se escribe con dos decimales y punto decimal,
 * independientemente de la configuración regional del equipo. Se registra como
 * componente de Spring para que la consola lo reciba por inyección.</p>
 */
@Component
public class PresentadorProducto {

    private static final String SIN_DESCRIPCION = "sin descripción";
    private static final String SIN_VALOR = "sin valor";

    /**
     * Crea una instancia sin estado de la pieza de presentación.
     */
    public PresentadorProducto() {
        // Constructor sin argumentos: la pieza no mantiene estado.
    }

    /**
     * Convierte todos los atributos del producto en una única línea estable.
     *
     * @param producto producto que se desea presentar; puede ser {@code null}
     * @return representación textual completa, sin referencias nulas visibles
     */
    public String mostrarProducto(Producto producto) {
        if (producto == null) {
            return "Producto[sin datos]";
        }

        String precioFormateado = String.format(
                Locale.ROOT, "%.2f", producto.precio());

        return "Producto[id=" + textoVisible(producto.id())
                + ", nombre=" + textoVisible(producto.nombre())
                + ", precio=" + precioFormateado
                + ", stock=" + producto.stock()
                + ", categoria=" + textoVisible(producto.categoria())
                + ", activo=" + producto.activo()
                + ", descripcion=" + descripcionVisible(producto.descripcion())
                + "]";
    }

    /**
     * Evita exponer referencias nulas en atributos textuales obligatorios.
     */
    private String textoVisible(String valor) {
        return valor == null ? SIN_VALOR : valor;
    }

    /**
     * Normaliza exclusivamente la representación visual de la descripción,
     * sin alterar el valor almacenado en el producto.
     */
    private String descripcionVisible(String descripcion) {
        if (descripcion == null || descripcion.isBlank()) {
            return SIN_DESCRIPCION;
        }
        return descripcion;
    }
}

// === ARCHIVO: src/main/java/com/pragma/inventario/domain/service/ValidadorProducto.java ===
package com.pragma.inventario.domain.service;

import com.pragma.inventario.domain.model.Producto;
import com.pragma.inventario.domain.model.ResultadoValidacion;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

/**
 * Pieza algorítmica p3: valida las reglas propias de los atributos de un
 * producto. Acumula todos los motivos en una sola pasada, sin detenerse
 * en el primer error.
 *
 * <p>La unicidad del nombre no se comprueba aquí porque depende del estado
 * del repositorio; esa regla pertenece a la orquestación de SistemaProductos.</p>
 */
public class ValidadorProducto {

    /**
     * Crea una instancia sin estado de la pieza de validación.
     */
    public ValidadorProducto() {
        // Constructor explícito requerido por el contrato de las piezas p1-p4.
    }

    /**
     * Evalúa nombre, precio y stock sin modificar el producto recibido.
     *
     * @param producto producto que se desea validar; puede ser {@code null}
     * @return resultado válido con motivos vacíos, o inválido con todos los
     *         motivos encontrados durante la evaluación
     */
    public ResultadoValidacion validarProducto(Producto producto) {
        if (producto == null) {
            return new ResultadoValidacion(
                    false,
                    List.of("El producto es obligatorio para realizar la validación."));
        }

        List<String> motivos = Stream.of(
                        validarNombre(producto.nombre()),
                        validarPrecio(producto.precio()),
                        validarStock(producto.stock()))
                .filter(Objects::nonNull)
                .toList();

        return new ResultadoValidacion(motivos.isEmpty(), motivos);
    }

    /**
     * Un nombre nulo o compuesto solo por espacios se considera vacío.
     *
     * @return motivo de error, o {@code null} si el nombre es válido
     */
    private String validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return "El nombre del producto no puede estar vacío.";
        }
        return null;
    }

    /**
     * El precio debe ser finito y estrictamente mayor que cero; NaN, infinito,
     * cero y los valores negativos son inválidos.
     *
     * @return motivo de error, o {@code null} si el precio es válido
     */
    private String validarPrecio(double precio) {
        if (!Double.isFinite(precio) || precio <= 0.0) {
            return "El precio del producto debe ser un número finito mayor que cero.";
        }
        return null;
    }

    /**
     * El stock debe ser mayor o igual que cero.
     *
     * @return motivo de error, o {@code null} si el stock es válido
     */
    private String validarStock(int stock) {
        if (stock < 0) {
            return "El stock del producto no puede ser negativo.";
        }
        return null;
    }
}

// === ARCHIVO: src/main/java/com/pragma/inventario/domain/service/ManejadorProducto.java ===
package com.pragma.inventario.domain.service;

import com.pragma.inventario.domain.model.DecisionManejo;
import com.pragma.inventario.domain.model.Producto;
import com.pragma.inventario.domain.model.ResultadoManejo;
import com.pragma.inventario.domain.model.ResultadoValidacion;

import java.util.List;
import java.util.Locale;

/**
 * Pieza algorítmica p4: decide qué hacer con un producto ya validado.
 *
 * <p>La clase aplica las invalidaciones mediante if/else y clasifica la
 * categoría normalizada mediante un switch. Las categorías aceptadas son
 * TECNOLOGIA, HOGAR, ALIMENTOS y OTROS. Cualquier otro valor se rechaza antes
 * de que el producto pueda llegar al repositorio.</p>
 *
 * <p>Como {@link Producto} es inmutable, toda normalización o cambio de estado
 * comercial se materializa en una nueva instancia. El producto recibido nunca
 * se modifica. La precedencia de decisiones es: validación o categoría inválida,
 * stock cero y, finalmente, categoría normalizada o aceptación directa.</p>
 */
public class ManejadorProducto {

    /**
     * Crea una instancia sin estado de la pieza de manejo.
     */
    public ManejadorProducto() {
        // Constructor explícito requerido por el contrato de las piezas p1-p4.
    }

    /**
     * Aplica las reglas de manejo y construye el resultado de la operación.
     *
     * <p>Una validación inválida conserva los motivos producidos por el
     * validador. Una categoría inválida genera su propio motivo. Si la
     * categoría es válida pero cambia al recortarla y convertirla a mayúsculas,
     * se crea una copia normalizada. Si el stock es cero, la decisión siempre es
     * SIN_STOCK y la copia resultante queda con {@code activo=false}, incluso
     * cuando la categoría también necesitó normalización.</p>
     *
     * @param producto producto evaluado; puede ser {@code null}
     * @param validacion resultado previo de las reglas de atributos
     * @return decisión, producto resultante cuando existe y motivos asociados
     */
    public ResultadoManejo manejarProducto(
            Producto producto, ResultadoValidacion validacion) {

        if (producto == null) {
            return new ResultadoManejo(
                    DecisionManejo.RECHAZADO,
                    null,
                    List.of("El producto es obligatorio para realizar el manejo."));
        } else if (validacion == null) {
            return new ResultadoManejo(
                    DecisionManejo.RECHAZADO,
                    producto,
                    List.of("La validación del producto es obligatoria."));
        } else if (!validacion.valido()) {
            return new ResultadoManejo(
                    DecisionManejo.RECHAZADO,
                    producto,
                    validacion.motivos());
        } else {
            return manejarProductoValidado(producto);
        }
    }

    /**
     * Procesa un producto cuya validación de atributos ya fue satisfactoria.
     */
    private ResultadoManejo manejarProductoValidado(Producto producto) {
        String categoriaOriginal = producto.categoria();
        String categoriaNormalizada = normalizarCategoria(categoriaOriginal);
        boolean categoriaValida;

        switch (categoriaNormalizada) {
            case "TECNOLOGIA":
            case "HOGAR":
            case "ALIMENTOS":
            case "OTROS":
                categoriaValida = true;
                break;
            default:
                categoriaValida = false;
                break;
        }

        if (!categoriaValida) {
            return new ResultadoManejo(
                    DecisionManejo.RECHAZADO,
                    producto,
                    List.of("La categoría '" + categoriaVisible(categoriaOriginal)
                            + "' no es válida. Use TECNOLOGIA, HOGAR, ALIMENTOS u OTROS."));
        } else {
            boolean categoriaCambio =
                    !categoriaNormalizada.equals(categoriaOriginal);

            if (producto.stock() == 0) {
                Producto productoSinStock = new Producto(
                        producto.id(),
                        producto.nombre(),
                        producto.precio(),
                        producto.stock(),
                        categoriaNormalizada,
                        false,
                        producto.descripcion());

                return new ResultadoManejo(
                        DecisionManejo.SIN_STOCK,
                        productoSinStock,
                        List.of("El producto tiene stock cero y queda inactivo."));
            } else if (categoriaCambio) {
                Producto productoNormalizado = new Producto(
                        producto.id(),
                        producto.nombre(),
                        producto.precio(),
                        producto.stock(),
                        categoriaNormalizada,
                        producto.activo(),
                        producto.descripcion());

                return new ResultadoManejo(
                        DecisionManejo.NORMALIZADO,
                        productoNormalizado,
                        List.of());
            } else {
                return new ResultadoManejo(
                        DecisionManejo.ACEPTADO,
                        producto,
                        List.of());
            }
        }
    }

    /**
     * Lleva la categoría a su forma canónica para comparar y persistir.
     */
    private String normalizarCategoria(String categoria) {
        if (categoria == null) {
            return "";
        }
        return categoria.trim().toUpperCase(Locale.ROOT);
    }

    /**
     * Produce un texto seguro para explicar el rechazo de una categoría.
     */
    private String categoriaVisible(String categoria) {
        if (categoria == null || categoria.isBlank()) {
            return "sin categoría";
        }
        return categoria;
    }
}

// === ARCHIVO: src/main/java/com/pragma/inventario/infrastructure/cli/ConsolaInventario.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.pragma.inventario.infrastructure.cli;

import com.pragma.inventario.application.SistemaProductos;
import com.pragma.inventario.domain.model.Producto;
import com.pragma.inventario.domain.model.ResultadoManejo;
import com.pragma.inventario.domain.service.PresentadorProducto;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * Adaptador de entrada que expone el inventario mediante una consola
 * interactiva. Solo se registra cuando la propiedad
 * {@code inventario.consola.habilitada} tiene el valor {@code true}.
 */
@Component
@ConditionalOnProperty(
        prefix = "inventario.consola",
        name = "habilitada",
        havingValue = "true",
        matchIfMissing = false)
public class ConsolaInventario implements CommandLineRunner {

    private final SistemaProductos sistemaProductos;
    private final PresentadorProducto presentadorProducto;

    public ConsolaInventario(
            SistemaProductos sistemaProductos,
            PresentadorProducto presentadorProducto) {
        this.sistemaProductos = sistemaProductos;
        this.presentadorProducto = presentadorProducto;
    }

    @Override
    public void run(String... args) {
      throw new UnsupportedOperationException("TODO(reto): run");
    }

    private boolean procesarComando(String linea, BufferedReader lector)
            throws IOException {
              throw new UnsupportedOperationException("TODO(reto): procesarComando");
            }

    private void ejecutarAlta(BufferedReader lector) throws IOException {
      throw new UnsupportedOperationException("TODO(reto): ejecutarAlta");
    }

    private void ejecutarListado() {
      throw new UnsupportedOperationException("TODO(reto): ejecutarListado");
    }

    private void ejecutarEliminacion(String id, BufferedReader lector)
            throws IOException {
              throw new UnsupportedOperationException("TODO(reto): ejecutarEliminacion");
            }

    private ResultadoManejo delegarRegistro(Map<String, String> entradaCruda) {
      throw new UnsupportedOperationException("TODO(reto): delegarRegistro");
    }

    private void mostrarResultado(ResultadoManejo resultado) {
      throw new UnsupportedOperationException("TODO(reto): mostrarResultado");
    }

    private void mostrarProductos(List<Producto> productos) {
      throw new UnsupportedOperationException("TODO(reto): mostrarProductos");
    }

    private void mostrarAyuda() {
      throw new UnsupportedOperationException("TODO(reto): mostrarAyuda");
    }
}

// === ARCHIVO: src/main/resources/application.yml ===
spring:
  application:
    name: inventario
  main:
    # Desactiva el servidor embebido: la aplicación se ejecuta como proceso de consola.
    web-application-type: none

inventario:
  consola:
    # Habilita el flujo interactivo de registro, consulta y eliminación de productos.
    habilitada: true

// === ARCHIVO: src/main/java/com/pragma/inventario/InventarioApplication.java ===
package com.pragma.inventario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la aplicación de inventario.
 *
 * <p>La anotación {@link SpringBootApplication} habilita la configuración
 * automática, el escaneo de componentes y la configuración de Spring Boot. Al
 * encontrarse en el paquete raíz {@code com.pragma.inventario}, permite que los
 * adaptadores y servicios ubicados en sus subpaquetes sean descubiertos sin
 * declarar paquetes de escaneo adicionales.</p>
 *
 * <p>Esta clase se limita a iniciar el contexto de la aplicación. No contiene
 * reglas de negocio, no implementa ninguna de las piezas algorítmicas y no
 * invoca directamente sus operaciones durante el arranque. La interacción con
 * el inventario comienza cuando un adaptador de entrada recibe una solicitud y
 * delega su procesamiento en la capa de aplicación.</p>
 */
@SpringBootApplication
public class InventarioApplication {

    /**
     * Inicia el contexto de Spring y mantiene la aplicación en ejecución hasta
     * que el entorno decida finalizarla.
     *
     * <p>El arreglo de argumentos se entrega sin modificaciones a Spring Boot
     * para conservar el comportamiento estándar de configuración externa. La
     * construcción y conexión de los colaboradores queda bajo la responsabilidad
     * del contenedor de dependencias.</p>
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(InventarioApplication.class, args);
    }
}

// === ARCHIVO: src/test/java/acceptance/f3/AcceptanceTest.java ===
package acceptance.f3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.pragma.inventario.domain.model.Producto;
import com.pragma.inventario.infrastructure.persistence.ProductoRepository;

import org.junit.jupiter.api.Test;

class AcceptanceTest {

    @Test
    void agregaBuscaListaYElimina() {
        ProductoRepository repo = new ProductoRepository();
        repo.agregarProducto(new Producto("1", "Teclado", 10.0, 2, "HOGAR", true, null));

        assertEquals(1, repo.listarProductos().size());
        assertNotNull(repo.buscarProducto("1"));
        assertTrue(repo.existeNombre("Teclado"));

        repo.eliminarProducto("1");
        assertTrue(repo.listarProductos().isEmpty());
    }
}

// === ARCHIVO: src/test/java/acceptance/f4/AcceptanceTest.java ===
package acceptance.f4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.pragma.inventario.application.SistemaProductos;
import com.pragma.inventario.domain.model.DecisionManejo;
import com.pragma.inventario.domain.model.ResultadoManejo;
import com.pragma.inventario.infrastructure.persistence.ProductoRepository;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

class AcceptanceTest {

    private Map<String, String> entrada(String id, String nombre) {
        Map<String, String> m = new HashMap<>();
        m.put("id", id);
        m.put("nombre", nombre);
        m.put("precio", "5.0");
        m.put("stock", "2");
        m.put("categoria", "HOGAR");
        m.put("activo", "true");
        return m;
    }

    @Test
    void registraListaYElimina() {
        SistemaProductos sistema = new SistemaProductos(new ProductoRepository());

        ResultadoManejo r = sistema.registrarProducto(entrada("1", "Lampara"));
        assertEquals(DecisionManejo.ACEPTADO, r.decision());
        assertEquals(1, sistema.listarProductos().size());

        assertEquals(DecisionManejo.RECHAZADO,
                sistema.registrarProducto(entrada("2", "Lampara")).decision());
        assertEquals(DecisionManejo.RECHAZADO,
                sistema.registrarProducto(new HashMap<>()).decision());

        assertEquals(DecisionManejo.ACEPTADO, sistema.eliminarProducto("1").decision());
        assertEquals(DecisionManejo.RECHAZADO, sistema.eliminarProducto("1").decision());
        assertTrue(sistema.listarProductos().isEmpty());
    }
}
```
