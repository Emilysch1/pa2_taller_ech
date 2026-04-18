package uce.edu.pa2.ech.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ComprobantePdf implements Comprobante {

    @Override
    public void generar(String destino) {
        System.out.println("Generando comprobante PDF para: " + destino);
        
    }

}
