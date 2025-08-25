
public class Main {
    public static void main(String[] args) {
        Autor autor1 = new Autor("Gabriel García Márquez", "Colombiana");
        
        Libro libro1 = new Libro("Cien años de soledad", 1967, autor1);
        libro1.mostrarInfo();
        
        System.out.println("\n" + "=".repeat(40) + "\n");
        
        Autor autor2 = new Autor("Isabel Allende", "Chilena");
        Libro libro2 = new Libro("La casa de los espítirus", 1982, autor2);
        
        libro2.mostrarInfo();
    }
}
