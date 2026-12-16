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