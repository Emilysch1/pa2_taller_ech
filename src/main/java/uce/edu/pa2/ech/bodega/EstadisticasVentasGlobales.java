package uce.edu.pa2.ech.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EstadisticasVentasGlobales {

    private int totalVentas = 0;
    private double montoTotalVendido = 0;

    public void registrarVenta(double totalVentaIndividual) {
        totalVentas++;
        montoTotalVendido += totalVentaIndividual;
    }

    public void mostrarEstadisticasGlobales() {
        System.out.println("ESTADISTICAS GLOBALES");
        System.out.println("Cantidad de Ventas: " + this.totalVentas);
        System.out.println("Valor Total Vendido: " + this.montoTotalVendido);
    }

}
