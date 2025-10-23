package parte_5;

import java.util.Scanner;

public class NotasAprobadas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== NOTAS APROBADAS ===");
        System.out.print("¿Cuántas notas deseas ingresar?: ");
        int n = sc.nextInt();

        double[] notas = new double[n];
        int aprobadas = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();

            if (notas[i] >= 3.0) aprobadas++;
        }

        System.out.println("Cantidad de notas aprobadas: " + aprobadas);

        sc.close();
    }
}
