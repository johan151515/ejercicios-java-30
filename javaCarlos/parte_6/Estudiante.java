package parte_6;

public class Estudiante {
    private String nombre;
    private double[] notas;

    // Constructor
    public Estudiante(String nombre, double[] notas) {
        this.nombre = nombre;
        this.notas = notas;
    }

    // Métodos
    public double calcularPromedio() {
        double suma = 0;
        for (double n : notas) {
            suma += n;
        }
        return suma / notas.length;
    }

    public void determinarSiAprueba() {
        double promedio = calcularPromedio();
        if (promedio >= 3.0)
            System.out.println(nombre + " aprueba con promedio de " + promedio);
        else
            System.out.println(nombre + " no aprueba. Promedio: " + promedio);
    }

    // Método main de prueba
    public static void main(String[] args) {
        double[] notas1 = {3.5, 4.0, 2.8};
        Estudiante e1 = new Estudiante("María", notas1);
        e1.determinarSiAprueba();
    }
}
