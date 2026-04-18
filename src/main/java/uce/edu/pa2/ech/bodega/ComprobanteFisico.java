package uce.edu.pa2.ech.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ComprobanteFisico implements Comprobante {

    @Override
    public void generar(String destino) {
        System.out.println("Generando comprobante fisico para: " );
    }

}
