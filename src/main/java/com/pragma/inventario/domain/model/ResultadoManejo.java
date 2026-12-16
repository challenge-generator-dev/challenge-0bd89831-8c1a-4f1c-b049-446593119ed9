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