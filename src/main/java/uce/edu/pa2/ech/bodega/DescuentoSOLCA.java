package uce.edu.pa2.ech.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoSOLCA implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando Descuento SOLCA");
        double valorADescontar = valor * 0.20;
        return valor - valorADescontar;

    }

}
