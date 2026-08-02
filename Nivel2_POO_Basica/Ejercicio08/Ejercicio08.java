class Cuenta {
    private double saldo;

    public Cuenta(double saldo) { this.saldo = saldo; }

    public void retirar(double monto) {
        if (monto > saldo) {
            throw new IllegalArgumentException("Fondos insuficientes.");
        }
        saldo -= monto;
    }

    public double getSaldo() { return saldo; }
}

public class Ejercicio08 {
    public static void main(String[] args) {
        Cuenta c = new Cuenta(300.0);
        try {
            c.retirar(500.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        c.retirar(100.0);
        System.out.println("Saldo tras retiro: Q" + c.getSaldo());
    }
}
