package composite;

import java.util.ArrayList;
import java.util.List;

public class Playlist implements ComponentePlaylist {
    private String nombre;
    private List<ComponentePlaylist> hijos = new ArrayList<>();

    public Playlist(String nombre) { this.nombre = nombre; }
    public void agregar(ComponentePlaylist c) { hijos.add(c); }

    @Override
    public int duracionTotal() {
        int total = 0;
        for (ComponentePlaylist c : hijos) total += c.duracionTotal();
        return total;
    }

    @Override
    public void mostrar(String indent) {
        System.out.println(indent + "📂 composite.Playlist: " + nombre);
        for (ComponentePlaylist c : hijos) c.mostrar(indent + "  ");
    }
}
