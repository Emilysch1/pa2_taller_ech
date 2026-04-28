package uce.edu.pa2.ech.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;

@ApplicationScoped // Se va acumular el tiempo de todas las ventas
//@Dependent // Se va a crear un nuevo objeto cada vez que se inyecte
public class TrakingVenta {

    private long tiempoInicio = 0;
    private long tiempoFinal = 0;
    private long tiempoTotalAcumulado = 0;
    private int numeroOperaciones = 0;

    public void iniciar() {
        this.tiempoInicio = System.currentTimeMillis();
    }

    /*public void reiniciar() {
        this.tiempoInicio = 0;
        this.tiempoFinal = 0;
        this.tiempoTotalAcumulado = 0;
        this.numeroOperaciones = 0;
    }*/

    public void finalizar() {
        this.tiempoFinal = System.currentTimeMillis();
        long tiempoEjecucion = tiempoFinal - tiempoInicio;

        this.tiempoTotalAcumulado += tiempoEjecucion;
        this.numeroOperaciones++;
        System.out.println("Tiempo ejecucion: " + tiempoEjecucion + " ms");
        System.out.println("Tiempo acumulado: " + this.tiempoTotalAcumulado + " ms");
        System.out.println("Número de operaciones: " + numeroOperaciones);

    }

}
