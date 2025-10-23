package parte_4;

import java.util.Scanner;

public class PromedioDeNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== PROMEDIO DE N NOTAS ===");

        System.out.print("¿Cuántas notas vas a ingresar?: ");
        int cantidad = sc.nextInt();

        double sumaNotas = 0;

        for (int i = 1; i <= cantidad; i++) {
            System.out.print("Nota " + i + ": ");
            sumaNotas += sc.nextDouble();
        }

        double promedio = sumaNotas / cantidad;
        System.out.println("Promedio general: " + promedio);

        sc.close();
    }
}
