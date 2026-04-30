package uce.edu.pa2.ech.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped // se pone aplication por que este no guarda un estado en si
public class ProcesadorVentaServiceTiempo {

    @MedirTiempo
    @Log
    public void procesar(Venta venta) {
        // System.out.println("Entro al metodo con los siguientes valores: " +
        // venta.getCliente());

        // Inicia la venta
        System.out.println("Procesando pedido");
        // Consultando el stock de cada item
        // consultando en la base de datos
        // finalizando la venta
        // voy a simular que el proceso de venta tarda 1 segundo

        try {
            Thread.sleep(100);
        } catch (Exception e) {

        }
        System.out.println("final del proceso del pedido");
    }

    @MedirTiempo
    public void reprocesar(Venta venta) {

        // Inicia la venta
        System.out.println("Reprocesando pedido");
        // Consultando el stock de cada item
        // consultando en la base de datos
        // finalizando la venta
        // voy a simular que el proceso de venta tarda 1 segundo
        System.out.println("final del reproceso del pedido");
        try {
            Thread.sleep(250);
        } catch (Exception e) {

        }
    }
}