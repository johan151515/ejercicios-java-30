import java.util.Scanner;

public class PromedioNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== PROMEDIO DE TRES NOTAS ===");

        System.out.print("Ingresa la primera nota: ");
        double nota1 = sc.nextDouble();
        System.out.print("Ingresa la segunda nota: ");
        double nota2 = sc.nextDouble();
        System.out.print("Ingresa la tercera nota: ");
        double nota3 = sc.nextDouble();

        double promedio = (nota1 + nota2 + nota3) / 3;

        System.out.printf("Promedio final: %.2f%n", promedio);

        sc.close();
    }
}
