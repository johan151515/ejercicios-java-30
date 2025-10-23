package parte_5;

import java.util.Scanner;

public class InvertirArreglo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== INVERTIR ARREGLO ===");
        System.out.print("¿Cuántos elementos tendrá el arreglo?: ");
        int n = sc.nextInt();

        double[] arreglo = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Elemento " + (i + 1) + ": ");
            arreglo[i] = sc.nextDouble();
        }

        System.out.println("Arreglo invertido:");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(arreglo[i] + " ");
        }

        sc.close();
    }
}
