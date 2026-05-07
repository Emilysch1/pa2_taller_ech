package uce.edu.pa2.ech.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(4)
public class DescuentoISD implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando Descuento ISD");
        double valorADescontar = valor * 0.10;
        return valor - valorADescontar;

    }

}
