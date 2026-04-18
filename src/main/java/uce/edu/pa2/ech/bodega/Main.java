package uce.edu.pa2.ech.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {
    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private PedidoService pedidoService;

        @Inject
        private PagoTarjetaCredito pagoTc;

        @Inject
        private PagoEfectivo pagoEf;

        @Override
        public int run(String... args) {

            // Caso 1 → PDF + correo
            Pedido pedido1 = new Pedido("Emily", "Sprite", 1200, "correo@uce.edu.ec");
            pedidoService.registrar(pedido1, pagoEf);

            System.out.println("------------------");

            // Caso 2 → Físico + sin correo
            Pedido pedido2 = new Pedido("Emily", "Coca", 80, "sinCorreo");
            pedidoService.registrar(pedido2, pagoTc);

            return 0;
        }
    }
}