package uce.edu.pa2.ech.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PagoTarjetaCredito implements PagoEstrategia {

    @Override
    public void realizar(double valor) {
     System.out.println("Presenta una pantalla donde pide datos de la tarjeta");
        System.out.println("Realizando cobro");
    }

}
