package uce.edu.pa2.ech.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
@ApplicationScoped
public class ComprobanteSelector {

    @Inject
    private ComprobantePdf pdf;

    @Inject
    private ComprobanteFisico fisico;

    public Comprobante seleccionar(double total) {
        if (total > 100) {
            return pdf;
        } else {
            return fisico;
        }
    }
}

