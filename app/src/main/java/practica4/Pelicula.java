package practica4;

/**
 * Write a description of class Pelicula here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Pelicula
{
    // instance variables - replace the example below with your own
    private String titulo;
    private String director;
    private int añoEstreno;
    private String genero;
    private int duracion;
    
    

    /**
     * Constructor 
     */
    public Pelicula(String titulo, String director, int añoEstreno, String genero, int duracion){
        this.titulo=titulo;
        this.director=director;
        this.añoEstreno=añoEstreno;
        this.genero=genero;
        this.duracion=duracion;
    }

    /**
     * Metodos
     */
   public String getInformacion() {
    return "Título: " + titulo + ", Director: " + director + ", Año: " + añoEstreno +
           ", Género: " + genero + ", Duración: " + duracion + " min";
}

    public Boolean esClasica() {
        int añoActual=2025;
        int antiguedad = añoActual - añoEstreno;
        return antiguedad > 25;
    }
    
    public String toString () {
        return "Título: " + titulo + ", Director: " + director + ", Año: " + añoEstreno + ", Género: " + genero + ", Duración: " + duracion + " min";
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public String getDirector() {
        return director;
    }
    public int getAñoEstreno() {
        return añoEstreno;
    }
    public String getGenero() { 
        return genero;
    }
    public int getDuracion() {
        return duracion;
    }
    
}
