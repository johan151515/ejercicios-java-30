import java.util.Scanner;

public class PrecioConIVA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CÁLCULO DE IVA ===");

        System.out.print("Ingresa el precio del producto: ");
        double precio = sc.nextDouble();

        double precioIVA = precio * 1.19;

        System.out.println("Precio con IVA (19%): " + precioIVA);

        sc.close();
    }
}
