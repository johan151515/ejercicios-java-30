package parte_3;

import java.util.Scanner;

public class DescuentoCompra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CÁLCULO DE DESCUENTO ===");

        System.out.print("Ingresa el valor de la compra: ");
        double compra = sc.nextDouble();

        double total;
        if (compra > 100000) {
            total = compra * 0.9; // 10% de descuento
            System.out.println("Se aplicó un descuento del 10%.");
        } else {
            total = compra;
            System.out.println("No se aplica descuento.");
        }

        System.out.println("Total a pagar: " + total);

        sc.close();
    }
}

