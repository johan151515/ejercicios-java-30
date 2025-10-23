package parte_6;

public class Producto {
    private String Nombre;
    private double precio;
    private int cantidad;

    // Constructor
    public Producto(String Nombre, double precio, int cantidad) {
        this.Nombre = Nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Métodos
    public double calcularTotal() {
        return precio * cantidad;
    }

    public double aplicarDescuento(double porcentaje) {
        double total = calcularTotal();
        double descuento = total * (porcentaje / 100);
        return total - descuento;
    }

    // Método main de prueba
    public static void main(String[] args) {
        Producto p = new Producto("Teclado", 80000, 2);
        System.out.println("Total sin descuento: $" + p.calcularTotal());
        System.out.println("Total con 10% de descuento: $" + p.aplicarDescuento(10));
    }
}

