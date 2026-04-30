package uce.edu.pa2.ech.bodega;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo // se pone la anotacion para que se ejecute el interceptor
@Interceptor
@Priority(2)
public class MedirTiempoInterceptor {
    @AroundInvoke // metodo se ejecutara alrededor de la ejecucion de un metodo de negocio
    public Object medir(InvocationContext context) throws Exception {
        System.out.println("Ejecutando interceptor para medir tiempo");
        System.out.println("Metodo interceptado: " + context.getMethod().getName()); 
        long inicio = System.currentTimeMillis();

        // Inicia ejecucion del metodo
        // Si no se llama al proceed el metodo de negocio no se ejecuta
        Object resultado = context.proceed();
        // Pasa a la linea 17, una vez que se termine de ejecutar el metodo de negocio

        long fin = System.currentTimeMillis();

        long tiempoTranscurrido = fin - inicio;
        System.out.println("Tiempo transcurrido: " + tiempoTranscurrido + " ms");

        return resultado;
    }

}
