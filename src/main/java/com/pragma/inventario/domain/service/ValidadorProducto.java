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