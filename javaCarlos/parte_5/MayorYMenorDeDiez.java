package parte_5;

import java.util.Scanner;

public class MayorYMenorDeDiez {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== MAYOR Y MENOR DE 10 ELEMENTOS ===");
        double[] numeros = new double[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextDouble();
        }

        double mayor = numeros[0];
        double menor = numeros[0];

        for (double n : numeros) {
            if (n > mayor) mayor = n;
            if (n < menor) menor = n;
        }

        System.out.println("El número mayor es: " + mayor);
        System.out.println("El número menor es: " + menor);

        sc.close();
    }
}

