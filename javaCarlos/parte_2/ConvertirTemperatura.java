import java.util.Scanner;

public class ConvertirTemperatura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CONVERTIDOR DE TEMPERATURA ===");

        System.out.print("Ingresa los grados Celsius: ");
        double celsius = sc.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println(celsius + " °C equivalen a " + fahrenheit + " °F.");

        sc.close();
    }
}
