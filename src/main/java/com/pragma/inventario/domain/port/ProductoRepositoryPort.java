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