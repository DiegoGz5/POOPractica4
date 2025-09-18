package practica4;
import java.util.ArrayList;

public class Catalogo {
    private ArrayList<Pelicula> peliculas;

    public Catalogo() {
        peliculas = new ArrayList<>();
    }

    public void agregarPelicula(Pelicula pelicula) {
        peliculas.add(pelicula);
    }

    public int getNumeroPeliculas() {
        return peliculas.size();
    }

    public String getPeliculas() {
    if (peliculas.isEmpty()) {
        return "El catálogo está vacío";
    }

    String info = "";
    for (Pelicula p : peliculas) {
        info += p.toString() + "\n";
    }

    return info;
}

    public String buscarPeliculaPorTitulo(String titulo) {
        for (Pelicula p : peliculas) {
            if (p.getTitulo().equalsIgnoreCase(titulo)) {
                return p.toString();
            }
        }
        return "No se encontró la película con título: " + titulo;
    }
}


