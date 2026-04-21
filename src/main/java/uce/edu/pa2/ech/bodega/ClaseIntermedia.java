package uce.edu.pa2.ech.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ClaseIntermedia {
    @Inject
    private AmbitoAplication ambitoAplication;

    @Inject
    private AmbitoInject ambitoInject;

    @Inject
    private AmbitoSingleton ambitoSingleton;

    public void imprimirObjetoValor() {
        System.out.println(this.ambitoAplication);
        System.out.println(this.ambitoAplication.incrementar());

    }

    public void imprimirObjetoValorInject() {
        System.out.println(this.ambitoInject);
        System.out.println(this.ambitoInject.incrementar());
    }

    public void imprimirObjetoValorSingleton() {
        System.out.println(this.ambitoSingleton);
        System.out.println(this.ambitoSingleton.incrementar());
    }

}
