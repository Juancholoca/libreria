
public class Libro {
    private String titulo;
    private int anioPublicacion;
    private Autor autor;
    
    // Constructor
    public Libro(String titulo, int anioPublicacion, Autor autor) {
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
        this.autor = autor;
    }
    
    // Método para mostrar información del libro y su autor
    public void mostrarInfo() {
        System.out.println("=== INFORMACIÓN DEL LIBRO ===");
        System.out.println("Título: " + titulo);
        System.out.println("Año de publicación: " + anioPublicacion);
        System.out.println("--- Información del Autor ---");
        autor.mostrarInfo();
    }
    
    // Getters
    public String getTitulo() {
        return titulo;
    }
    
    public int getAnioPublicacion() {
        return anioPublicacion;
    }
    
    public Autor getAutor() {
        return autor;
    }
}
