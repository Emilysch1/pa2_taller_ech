package uce.edu.pa2.ech.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoIVA implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando Descuento IVA");
        double valorADescontar = valor * 0.15;
        return valor - valorADescontar;
        // return valor * 0.15;
    }

}
