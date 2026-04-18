package uce.edu.pa2.ech.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;


@ApplicationScoped
public class PedidoService {

    @Inject
    private NotificadorSelector selector;

    @Inject
    private ComprobanteSelector comprobanteSelector;

    public void registrar(Pedido pedido, PagoEstrategia pago) {

        System.out.println("Registrando pedido");
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Total: " + pedido.getTotal());

        // Pago
        pago.realizar(pedido.getTotal());

        // 🔥 Selección de comprobante
        Comprobante comprobante = comprobanteSelector.seleccionar(pedido.getTotal());
        comprobante.generar(pedido.getDestino());

        // 🔥 Validar destino (correo)
        if (pedido.getDestino() != null && pedido.getDestino().contains("@")) {
            Notificador notificador = selector.seleccionar(pedido.getTotal());
            notificador.enviar(pedido.getDestino(), "Pedido registrado");
        } else {
            System.out.println("Destino inválido → no se envía correo");
        }
    }
}