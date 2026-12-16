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