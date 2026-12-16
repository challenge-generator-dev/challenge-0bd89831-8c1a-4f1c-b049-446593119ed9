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