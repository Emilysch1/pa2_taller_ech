package uce.edu.pa2.ech.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(2)
public class DescuentoIVA implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando Descuento IVA");
        double valorADescontar = valor * 0.15;
        return valor - valorADescontar;
        // return valor * 0.15;
    }

}
