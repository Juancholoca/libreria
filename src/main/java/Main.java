
public class Main {
    public static void main(String[] args) {
        // Crear un autor
        Autor autor1 = new Autor("Gabriel García Márquez", "Colombiana");
        
        // Crear un libro asociado a ese autor
        Libro libro1 = new Libro("Cien años de soledad", 1967, autor1);
        
        // Mostrar la información del libro (y su autor)
        libro1.mostrarInfo();
        
        System.out.println("\n" + "=".repeat(40) + "\n");
        
        // Ejemplo adicional con otro autor y libro
        Autor autor2 = new Autor("Isabel Allende", "Chilena");
        Libro libro2 = new Libro("La casa de los espíritus", 1982, autor2);
        
        libro2.mostrarInfo();
    }
}
