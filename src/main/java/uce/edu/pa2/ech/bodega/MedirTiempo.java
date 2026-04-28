package uce.edu.pa2.ech.bodega;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InterceptorBinding;

@InterceptorBinding //para q sea considera interceptor
//metod, contruccion, cmapo y nivel clase se usa el type
@Target({ElementType.METHOD, ElementType.TYPE}) //objetivo q quiero q se va a usar en los metodos
@Retention(RetentionPolicy.RUNTIME) // se va a mantener en tiempo de ejecucion
public @interface MedirTiempo {

}
