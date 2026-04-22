package reproductor;

import model.Contenido;

public class Efecto8D extends EfectoDecorator {
    public Efecto8D(IReproductor envuelto) {
        super(envuelto);
    }
    
    @Override
    public void reproducir(Contenido c) {
        super.reproducir(c);
        System.out.println("  [8D]: Sonido envolvente activado.");
    }
}
