package parte_3;

import java.util.Scanner;

public class CategoriaNota {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CATEGORÍA DE NOTA ===");

        System.out.print("Ingresa la nota final (1-5): ");
        int nota = sc.nextInt();

        switch (nota) {
            case 5:
            System.out.println("Excelente");
            break;
            case 4:
            System.out.println("Bueno");
            break;
            case 3:
            System.out.println("Insuficiente");
            break;
            case 2:
            case 1:
            System.out.println("Muy deficiente");
            break;
            default:
            System.out.println("Nota no válida");
        }

        sc.close();
    }
}
