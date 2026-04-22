import composite.*;
import factory.*;
import model.*;
import reproductor.*;
import singleton.*;

public class Main {
    public static void main(String[] args) {
        // 1. SINGLETON: Obtener la instancia única del reproductor global [cite: 890]
        ReproductorGlobal global = ReproductorGlobal.getInstancia();

        // 2. Definir Usuarios [cite: 891]
        Usuario carolina = new Usuario("U001", "Carolina", Usuario.TipoSuscripcion.PREMIUM);
        Usuario juan = new Usuario("U002", "Juan", Usuario.TipoSuscripcion.FREE);

        global.iniciarSesion(carolina);

        // 3. FACTORY METHOD: Crear diferentes tipos de contenido [cite: 892, 893]
        ContenidoFactory cancionF = new CancionFactory();
        ContenidoFactory podcastF = new PodcastFactory();
        ContenidoFactory audiolibroF = new AudiolibroFactory();

        Contenido c1 = cancionF.crearContenido("C01", "Feeling Good", 230, "Nina Simone", "I Put a Spell");
        Contenido c3 = podcastF.crearContenido("P01", "El Método Lenny", 1800, "Lenny", "45");
        Contenido c4 = audiolibroF.crearContenido("A01", "Cien Años de Soledad", 75000, "García Márquez", "J. Serrat");

        // 4. COMPOSITE: Organizar contenidos en Playlists jerárquicas [cite: 897, 898]
        Playlist favoritas = new Playlist("Favoritas");
        favoritas.agregar(new ElementoContenido(c1));

        Playlist aprender = new Playlist("Aprendizaje");
        aprender.agregar(new ElementoContenido(c3));
        aprender.agregar(new ElementoContenido(c4));

        Playlist miSemana = new Playlist("Mi semana");
        miSemana.agregar(favoritas);  // Playlist anidada
        miSemana.agregar(aprender);   // Playlist anidada

        // Mostrar estructura y duración total [cite: 899]
        miSemana.mostrar("");
        System.out.println("Duración total de la playlist: " + miSemana.duracionTotal() + " segundos");

        // 5. DECORATOR + PROXY: Construir reproductor con efectos y control de acceso [cite: 900, 901]
        System.out.println("\n--- Prueba de Reproducción ---");

        // Caso Carolina (Premium): Puede escuchar audiolibros con efectos
        IReproductor paraCarolina = construirReproductor(carolina, true, true, false);
        System.out.println("Carolina intenta un audiolibro:");
        paraCarolina.reproducir(c4);

        // Caso Juan (Free): El proxy bloqueará el audiolibro e insertará anuncios en canciones [cite: 903]
        IReproductor paraJuan = construirReproductor(juan, true, false, true);
        System.out.println("\nJuan intenta un audiolibro:");
        paraJuan.reproducir(c4);

        System.out.println("\nJuan escucha una canción:");
        paraJuan.reproducir(c1);
    }

    /**
     * Método auxiliar para ensamblar la cadena de efectos y seguridad [cite: 904, 907]
     */
    static IReproductor construirReproductor(Usuario u, boolean eq, boolean reverb, boolean d8) {
        IReproductor r = new ReproductorBase(); // Base [cite: 904]

        // Aplicar decoradores dinámicamente [cite: 905, 906]
        if (eq) r = new EqEfecto(r);
        if (reverb) r = new ReverbEfecto(r);
        if (d8) r = new Efecto8D(r);

        // El Proxy siempre envuelve al final para controlar el acceso [cite: 906]
        return new ProxyReproductor(r, u);
    }
}