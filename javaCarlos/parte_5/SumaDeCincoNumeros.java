package parte_5;

import java.util.Scanner;

public class SumaDeCincoNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== SUMA DE 5 NÚMEROS ===");
        double[] numeros = new double[5];
        double suma = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextDouble();
            suma += numeros[i];
        }

        System.out.println("La suma total es: " + suma);

        sc.close();
    }
}
