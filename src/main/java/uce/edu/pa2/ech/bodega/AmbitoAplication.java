package uce.edu.pa2.ech.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AmbitoAplication {

    private int contador = 0;

    public int incrementar(){
        return ++contador;
    }

}
