package uce.edu.pa2.ech.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class Descuento3raEDAD implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando Descuento 3ra Edad");
        double valorADescontar = valor * 0.30;
        return valor - valorADescontar;

    }

}
