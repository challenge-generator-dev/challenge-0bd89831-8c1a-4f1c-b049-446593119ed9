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