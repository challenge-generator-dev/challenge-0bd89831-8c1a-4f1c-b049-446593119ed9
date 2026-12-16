package com.pragma.inventario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la aplicación de inventario.
 *
 * <p>La anotación {@link SpringBootApplication} habilita la configuración
 * automática, el escaneo de componentes y la configuración de Spring Boot. Al
 * encontrarse en el paquete raíz {@code com.pragma.inventario}, permite que los
 * adaptadores y servicios ubicados en sus subpaquetes sean descubiertos sin
 * declarar paquetes de escaneo adicionales.</p>
 *
 * <p>Esta clase se limita a iniciar el contexto de la aplicación. No contiene
 * reglas de negocio, no implementa ninguna de las piezas algorítmicas y no
 * invoca directamente sus operaciones durante el arranque. La interacción con
 * el inventario comienza cuando un adaptador de entrada recibe una solicitud y
 * delega su procesamiento en la capa de aplicación.</p>
 */
@SpringBootApplication
public class InventarioApplication {

    /**
     * Inicia el contexto de Spring y mantiene la aplicación en ejecución hasta
     * que el entorno decida finalizarla.
     *
     * <p>El arreglo de argumentos se entrega sin modificaciones a Spring Boot
     * para conservar el comportamiento estándar de configuración externa. La
     * construcción y conexión de los colaboradores queda bajo la responsabilidad
     * del contenedor de dependencias.</p>
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(InventarioApplication.class, args);
    }
}