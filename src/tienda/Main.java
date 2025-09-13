package tienda;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> carrito = new ArrayList<>();
        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion(sc);

            switch (opcion) {
                case 1:
                    System.out.println("Ingrese el precio del producto:");
                    double precio = sc.nextDouble();
                    agregarProducto(carrito, precio);
                    break;
                case 3:
                    pagar(carrito, sc);
                    break;
                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida, intente de nuevo.");
            }
        } while (opcion != 4);

        sc.close();
    }

    static void mostrarMenu() {
        System.out.println("\n===== MENÚ TIENDA =====");
        System.out.println("1. Agregar producto");
        System.out.println("3. Pagar");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    static int leerOpcion(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Debe ingresar un número válido.");
            sc.next();
        }
        return sc.nextInt();
    }

    static void agregarProducto(List<Double> carrito, double precio) {
        carrito.add(precio);
        System.out.println("Producto de $" + precio + " agregado al carrito.");
    }

    static double total(double base, double imp) {
        return base + (base * imp);
    }

    static void confirmarCompra(String correo, double total) {
        if (correo.contains("@") && correo.contains(".")) {
            System.out.println("\n=== REPORTE DE COMPRA ===");
            System.out.println("Correo: " + correo);
            System.out.println("Total a pagar: $" + total);
            System.out.println("Compra confirmada. ¡Gracias por su compra!");
        } else {
            System.out.println("Correo inválido. No se pudo confirmar la compra.");
        }
    }

    static void pagar(List<Double> carrito, Scanner sc) {
        if (carrito.isEmpty()) {
            System.out.println("El carrito está vacío. Agregue productos antes de pagar.");
            return;
        }

        double suma = 0;
        for (double p : carrito) {
            suma += p;
        }
        double totalFinal = total(suma, 0.12);

        System.out.println("Ingrese su correo para confirmar la compra:");
        String correo = sc.next();

        confirmarCompra(correo, totalFinal);
        carrito.clear();
    }
}
