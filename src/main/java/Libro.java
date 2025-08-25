public class Libro {
    private String titulo;
    private int anioPublicacion;
    private Autor autor;
    
    public Libro(String titulo, int anioPublicacion, Autor autor) {
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
        this.autor = autor;
    }
    
    public void mostrarInfo() {
        System.out.println("=== INFORMACIÓN DEL LIBRO ===");
        System.out.println("Título: " + titulo);
        System.out.println("Año de publicación: " + anioPublicacion);
        System.out.println("--- Información del Autor ---");
        autor.mostrarInfo();
    }
    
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
