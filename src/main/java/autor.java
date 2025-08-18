
public class Autor {
    private String nombre;
    private String nacionalidad;
    
    // Constructor
    public Autor(String nombre, String nacionalidad) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }
    
    // Método para mostrar información del autor
    public void mostrarInfo() {
        System.out.println("Autor: " + nombre);
        System.out.println("Nacionalidad: " + nacionalidad);
    }
    
    // Getters
    public String getNombre() {
        return nombre;
    }
    
    public String getNacionalidad() {
        return nacionalidad;
    }
}
