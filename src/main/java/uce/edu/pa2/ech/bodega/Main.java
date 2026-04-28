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
       private ProcesadorVentaServiceTiempo procesadorVentaServiceTiempo;

       @Inject
       private ProcesadorInventarioService procesadorInventarioService;

        @Override
        public int run(String... arg) {
            System.out.println("---Procesador Venta Service---");
            Venta v1 = new Venta("Emily Chango", 70);
            this.procesadorVentaServiceTiempo.procesar(v1);
            System.out.println("---Reprocesar Venta Service 250 ---"    );
            this.procesadorVentaServiceTiempo.reprocesar(v1);
            System.out.println("---Procesador Inventario Service 500 ---"    );
            this.procesadorInventarioService.procesar(v1);

            return 0;
        }
    }
}