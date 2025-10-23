package parte_5;

import java.util.Scanner;

public class ContarPositivosYNegativos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CONTAR POSITIVOS Y NEGATIVOS ===");
        System.out.print("¿Cuántos números deseas ingresar?: ");
        int n = sc.nextInt();

        double[] numeros = new double[n];
        int positivos = 0, negativos = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextDouble();

            if (numeros[i] > 0) positivos++;
            else if (numeros[i] < 0) negativos++;
        }

        System.out.println("Números positivos: " + positivos);
        System.out.println("Números negativos: " + negativos);

        sc.close();
    }
}

