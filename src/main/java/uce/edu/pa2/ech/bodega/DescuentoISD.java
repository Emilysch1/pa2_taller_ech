package uce.edu.pa2.ech.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoISD implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando Descuento ISD");
        double valorADescontar = valor * 0.10;
        return valor - valorADescontar;

    }

}
