package uce.edu.pa2.ech.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProcesadorInventarioService {

    @MedirTiempo
    public void procesar(Venta venta) {

        // Inicia la venta
        System.out.println("Procesando pedido");
        // Consultando el stock de cada item
        // consultando en la base de datos
        // finalizando la venta
        // voy a simular que el proceso de venta tarda 1 segundo
        try {
            Thread.sleep(500);
        } catch (Exception e) {

        }
    }
}