class Cuenta {
    private double saldo;

    public Cuenta(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() { return saldo; }
}

public class Ejercicio06 {
    public static void main(String[] args) {
        Cuenta c = new Cuenta(1000.0);
        System.out.println("Saldo inicial: Q" + c.getSaldo());
    }
}
