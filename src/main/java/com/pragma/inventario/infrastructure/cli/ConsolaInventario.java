// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.pragma.inventario.infrastructure.cli;

import com.pragma.inventario.application.SistemaProductos;
import com.pragma.inventario.domain.model.Producto;
import com.pragma.inventario.domain.model.ResultadoManejo;
import com.pragma.inventario.domain.service.PresentadorProducto;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * Adaptador de entrada que expone el inventario mediante una consola
 * interactiva. Solo se registra cuando la propiedad
 * {@code inventario.consola.habilitada} tiene el valor {@code true}.
 */
@Component
@ConditionalOnProperty(
        prefix = "inventario.consola",
        name = "habilitada",
        havingValue = "true",
        matchIfMissing = false)
public class ConsolaInventario implements CommandLineRunner {

    private final SistemaProductos sistemaProductos;
    private final PresentadorProducto presentadorProducto;

    public ConsolaInventario(
            SistemaProductos sistemaProductos,
            PresentadorProducto presentadorProducto) {
        this.sistemaProductos = sistemaProductos;
        this.presentadorProducto = presentadorProducto;
    }

    @Override
    public void run(String... args) {
      throw new UnsupportedOperationException("TODO(reto): run");
    }

    private boolean procesarComando(String linea, BufferedReader lector)
            throws IOException {
              throw new UnsupportedOperationException("TODO(reto): procesarComando");
            }

    private void ejecutarAlta(BufferedReader lector) throws IOException {
      throw new UnsupportedOperationException("TODO(reto): ejecutarAlta");
    }

    private void ejecutarListado() {
      throw new UnsupportedOperationException("TODO(reto): ejecutarListado");
    }

    private void ejecutarEliminacion(String id, BufferedReader lector)
            throws IOException {
              throw new UnsupportedOperationException("TODO(reto): ejecutarEliminacion");
            }

    private ResultadoManejo delegarRegistro(Map<String, String> entradaCruda) {
      throw new UnsupportedOperationException("TODO(reto): delegarRegistro");
    }

    private void mostrarResultado(ResultadoManejo resultado) {
      throw new UnsupportedOperationException("TODO(reto): mostrarResultado");
    }

    private void mostrarProductos(List<Producto> productos) {
      throw new UnsupportedOperationException("TODO(reto): mostrarProductos");
    }

    private void mostrarAyuda() {
      throw new UnsupportedOperationException("TODO(reto): mostrarAyuda");
    }
}