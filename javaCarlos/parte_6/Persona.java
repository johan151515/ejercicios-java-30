package parte_6;

public class Persona {
    private String nombre;
    private int edad;

    // Constructor
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Método para mostrar si es mayor de edad
    public void mostrarMayorEdad() {
        if (edad >= 18)
            System.out.println(nombre + " es mayor de edad.");
        else
            System.out.println(nombre + " es menor de edad.");
    }

    // Método main de prueba
    public static void main(String[] args) {
        Persona p1 = new Persona("Ana", 20);
        Persona p2 = new Persona("Luis", 15);

        p1.mostrarMayorEdad();
        p2.mostrarMayorEdad();
    }
}
