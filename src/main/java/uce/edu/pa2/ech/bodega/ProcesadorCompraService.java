package uce.edu.pa2.ech.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorCompraService {

    @Inject
    private Instance<Descuento> descuentos; // Inyección de la interfaz

    public void procesar(Compra compra) {
        double total = compra.getSubtotal();
        for (Descuento des : descuentos) {
            total = des.aplicar(total);
        
        }
          compra.setTotal(total);

        System.out.println("Valor a Pagar: " + compra.getTotal());

    }
}
