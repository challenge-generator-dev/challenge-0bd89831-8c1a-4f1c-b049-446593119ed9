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