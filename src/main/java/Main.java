// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Ingrese el nombre del producto: ");
    String nombre = scanner.nextLine();
    System.out.println("Ingrese el precio del producto: ");
    double precio = scanner.nextDouble();
    System.out.println("Ingrese la cantidad de productos: ");
    int cantidad = scanner.nextInt();

    double total = precio * cantidad;
    System.out.println("El subtotal de la compra es: " + total);

    // aca hace el descuento según el total
    double descuento = 0;
    double totalConDescuento = total;

    if(total >= 10000){
      descuento = total * 0.20; 
      totalConDescuento = total - descuento;
      System.out.println("Descuento del 20% aplicado: $" + descuento);
    }else if(total >= 5000 ){
      descuento = total * 0.10; 
      totalConDescuento = total - descuento;
      System.out.println("Descuento del 10% aplicado: $" + descuento);
    }else{
      System.out.println("No hay descuento aplicable");
    }

    System.out.println("Total con descuento: $" + totalConDescuento);

    final double IVA = 0.21;
    double totalConIVA = totalConDescuento + (totalConDescuento * IVA);
    System.out.println("El total final con IVA es: $" + totalConIVA);

    System.out.println("\n=== TICKET DE COMPRA ===");
    System.out.println("Producto: " + nombre);
    System.out.println("Precio unitario: $" + precio);
    System.out.println("Cantidad: " + cantidad);
    System.out.println("Subtotal: $" + total);
    System.out.println("Descuento: $" + descuento);
    System.out.println("Total con descuento: $" + totalConDescuento);
    System.out.println("IVA (21%): $" + (totalConDescuento * IVA));
    System.out.println("TOTAL FINAL: $" + totalConIVA);

  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
}
  }
