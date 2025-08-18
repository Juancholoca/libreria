// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;

import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    
    System.out.println("Ingrese su edad: ");
    int edad = scanner.nextInt();

    System.out.println("Ingrese el nombre del producto: ");
      String nombre = scanner.next();
    
    System.out.println("Ingrese el precio unitario del producto: ");
    double precio = scanner.nextDouble();
    
    System.out.println("Ingrese la cantidad de productos: ");
    int cantidad = scanner.nextInt();

    double total = precio * cantidad;
    System.out.println("El total de la compra es: $" + total);

    // Verificar condiciones para la promoción
    // El cliente puede acceder si es mayor de 18 años Y (compró al menos 3 unidades O gastó más de $5000)
    boolean esMayorDeEdad = edad > 18;
    boolean comproAlMenos3Unidades = cantidad >= 3;
    boolean gastoMasDe5000 = total > 5000;
    
    boolean accedeAPromocion = esMayorDeEdad && (comproAlMenos3Unidades || gastoMasDe5000);

    // Mostrar resultado
    System.out.println("\n=== VERIFICACIÓN DE PROMOCIÓN ===");
    System.out.println("Edad: " + edad + " años");
    System.out.println("Producto: " + nombre);
    System.out.println("Cantidad comprada: " + cantidad + " unidades");
    System.out.println("Total de la compra: $" + total);
    
    if (accedeAPromocion) {
      System.out.println("¡FELICITACIONES! Usted accede a la promoción.");
      if (esMayorDeEdad && comproAlMenos3Unidades && gastoMasDe5000) {
        System.out.println("Cumple ambas condiciones: es mayor de edad, compró 3+ unidades y gastó más de $5000");
      } else if (esMayorDeEdad && comproAlMenos3Unidades) {
        System.out.println("Cumple por ser mayor de edad y comprar al menos 3 unidades");
      } else if (esMayorDeEdad && gastoMasDe5000) {
        System.out.println("Cumple por ser mayor de edad y gastar más de $5000");
      }
    } else {
      System.out.println("Lo sentimos, no accede a la promoción.");
      if (!esMayorDeEdad) {
        System.out.println("Motivo: Debe ser mayor de 18 años");
      } else {
        System.out.println("Motivo: Debe comprar al menos 3 unidades O gastar más de $5000");
      }
    }

  }
}
