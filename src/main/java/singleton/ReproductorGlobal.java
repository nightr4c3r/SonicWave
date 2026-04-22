package singleton;

import model.Usuario;

public class ReproductorGlobal {
    private static ReproductorGlobal instancia;
    private Usuario usuarioActual;

    private ReproductorGlobal() {}

    public static ReproductorGlobal getInstancia() {
        if (instancia == null) {
            instancia = new ReproductorGlobal();
        }
        return instancia;
    }

    public void iniciarSesion(Usuario u) {
        this.usuarioActual = u;
        System.out.println("Sesión iniciada para: " + u.getNombre());
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }
}