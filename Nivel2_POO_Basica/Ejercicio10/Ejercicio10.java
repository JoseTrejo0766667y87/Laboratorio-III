class Cuenta {
    private double saldo;

    public Cuenta(double saldo) { this.saldo = saldo; }

    public void mostrarSaldo() {
        System.out.println("Saldo disponible: Q" + saldo);
    }
}

public class Ejercicio10 {
    public static void main(String[] args) {
        Cuenta c = new Cuenta(750.0);
        c.mostrarSaldo();
    }
}
