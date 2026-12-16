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