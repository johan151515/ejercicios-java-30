package parte_3;

import java.util.Scanner;

public class ParOImpar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== DETERMINAR SI UN NÚMERO ES PAR O IMPAR ===");

        System.out.print("Ingresa un número: ");
        int numero = sc.nextInt();

        if (numero % 2 == 0) {
            System.out.println("El número es PAR.");
        } else {
            System.out.println("El número es IMPAR.");
        }

        sc.close();
    }
}
