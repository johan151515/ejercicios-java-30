package parte_4;

import java.util.Scanner;

public class SumaNumerosNaturales {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== SUMA DE LOS PRIMEROS N NÚMEROS NATURALES ===");

        System.out.print("Ingresa el valor de N: ");
        int N = sc.nextInt();

        int suma = 0;
        for (int i = 1; i <= N; i++) {
            suma += i;
        }

        System.out.println("La suma de los primeros " + N + " números naturales es: " + suma);

        sc.close();
    }
}
