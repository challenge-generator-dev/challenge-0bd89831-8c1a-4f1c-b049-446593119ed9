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