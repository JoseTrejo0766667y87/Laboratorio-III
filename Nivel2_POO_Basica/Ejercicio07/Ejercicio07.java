class Cuenta {
    private double saldo;

    public Cuenta(double saldo) { this.saldo = saldo; }

    public void depositar(double monto) {
        saldo += monto;
    }

    public double getSaldo() { return saldo; }
}

public class Ejercicio07 {
    public static void main(String[] args) {
        Cuenta c = new Cuenta(500.0);
        c.depositar(250.0);
        System.out.println("Saldo tras deposito: Q" + c.getSaldo());
    }
}
