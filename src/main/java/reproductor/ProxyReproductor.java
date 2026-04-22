package reproductor;

import model.Audiolibro;
import model.Contenido;
import model.Usuario;

public class ProxyReproductor implements IReproductor {
    private IReproductor reproductorReal;
    private Usuario usuario;

    public ProxyReproductor(IReproductor reproductorReal, Usuario usuario) {
        this.reproductorReal = reproductorReal;
        this.usuario = usuario;
    }

    @Override
    public void reproducir(Contenido c) {
        if (!usuario.esPremium() && (c instanceof Audiolibro)) {
            System.out.println("🔒 Error: " + usuario.getNombre() + ", los audiolibros son exclusivos para Premium.");
        } else {
            reproductorReal.reproducir(c);
        }
    }
}
