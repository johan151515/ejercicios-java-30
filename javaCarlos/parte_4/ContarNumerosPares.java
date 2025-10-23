package parte_4;

public class ContarNumerosPares {
    public static void main(String[] args) {
        System.out.println("=== CONTAR NÚMEROS PARES ENTRE 1 Y 50 ===");

        int conteoPares = 0;

        for (int i = 1; i <= 50; i++) {
            if (i % 2 == 0) {
                conteoPares++;
            }
        }

        System.out.println("Cantidad de números pares entre 1 y 50: " + conteoPares);
    }
}
