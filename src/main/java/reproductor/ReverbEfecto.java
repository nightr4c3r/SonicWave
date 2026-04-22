package reproductor;

import model.Contenido;

public class ReverbEfecto extends EfectoDecorator {
    public ReverbEfecto(IReproductor envuelto) {
        super(envuelto);
    }
    
    @Override
    public void reproducir(Contenido c) {
        super.reproducir(c);
        System.out.println("  [Reverb]: Efecto de sala añadido.");
    }
}
