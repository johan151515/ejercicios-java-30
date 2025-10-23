package parte_6;

public class CuentaBancaria {
    private String titular;
    private double saldo;

    // Constructor
    public CuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // Métodos
    public void depositar(double monto) {
        saldo += monto;
        System.out.println("Depósito de $" + monto + " realizado.");
    }

    public void retirar(double monto) {
        if (monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro de $" + monto + " realizado.");
        } else {
            System.out.println("Fondos insuficientes.");
        }
    }

    public void mostrarSaldo() {
        System.out.println("Saldo actual de " + titular + ": $" + saldo);
    }

    // Método main de prueba
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("Carlos", 500000);
        cuenta.mostrarSaldo();
        cuenta.depositar(200000);
        cuenta.retirar(100000);
        cuenta.mostrarSaldo();
    }
}
