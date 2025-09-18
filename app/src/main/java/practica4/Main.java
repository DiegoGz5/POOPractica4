package practica4;

public class Main {
    public static void main(String[] args) {
Pelicula p1 = new Pelicula("El Padrino", "Francis Ford Coppola", 1972, "Crimen / Drama", 175);
Pelicula p2 = new Pelicula("Uno de los Nuestros", "Martin Scorsese", 1990, "Crimen / Drama", 146);
Pelicula p3 = new Pelicula("Scarface", "Brian De Palma", 1983, "Crimen / Drama", 170);

Catalogo catalogo = new Catalogo();
catalogo.agregarPelicula(p1);
catalogo.agregarPelicula(p2);
catalogo.agregarPelicula(p3);

System.out.println("=== Catálogo completo ===");
System.out.println(catalogo.getPeliculas());
        
System.out.println("=== Buscando película 'El Padrino' ===");
System.out.println(catalogo.buscarPeliculaPorTitulo("El Padrino"));

System.out.println("=== Buscando película 'Avatar' ===");
System.out.println(catalogo.buscarPeliculaPorTitulo("Avatar"));

    }
}