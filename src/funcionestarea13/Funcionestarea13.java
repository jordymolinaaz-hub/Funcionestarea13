
package funcionestarea13;
import java.util.*;
/**
 *
 * @author Jordy Molina
 */
public class Funcionestarea13 {
// Muestra el menú
    static void mostrarMenu() {
        System.out.println("\n=== TIENDA EXPRESS ===");
        System.out.println("1. Agregar producto");
        System.out.println("2. Pagar");
        System.out.println("3. Salir");
        System.out.print("Elija una opcion: ");
    }

    // Agregar producto al carrito
    static void agregarProducto(List<Double> carrito, double precio) {
        carrito.add(precio);
        System.out.println("Producto agregado: $" + precio);
    }

    // Calcular total con IVA (15%)
    static double calcularTotal(List<Double> carrito) {
        double suma = 0;
        for (double p : carrito) {
            suma += p;
        }
        return suma * 1.15; 
    }

    // Confirmar compra
    static void confirmarCompra(String correo, double total) {
        System.out.println("\n--- REPORTE ---");
        System.out.println("Correo: " + correo);
        System.out.println("Total pagado: $" + total);
        System.out.println("¡Gracias por su compra!");
    }

    // Proceso de pago
    static void pagar(List<Double> carrito, Scanner sc) {
        if (carrito.isEmpty()) {
            System.out.println("Carrito vacío, no se puede pagar.");
            return;
        }

        double total = calcularTotal(carrito);
        System.out.println("Total a pagar (IVA incluido): $" + total);

        System.out.print("Ingrese su correo: ");
        String correo = sc.next(); 
        confirmarCompra(correo, total);

        carrito.clear(); 
    }

    // Método principal
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> carrito = new ArrayList<>();
        int opcion;

        do {
            mostrarMenu();
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Precio del producto: ");
                    double precio = sc.nextDouble(); 
                    agregarProducto(carrito, precio);
                    break;

                case 2:
                    pagar(carrito, sc);
                    break;

                case 3:
                    System.out.println("Gracias por usar Tienda Express.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 3);

        sc.close();
  
    }
}
    

