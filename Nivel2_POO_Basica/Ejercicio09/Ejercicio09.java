class Cuenta {
    private double saldo;

    public Cuenta(double saldo) {
        if (saldo < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo.");
        }
        this.saldo = saldo;
    }

    public void retirar(double monto) {
        if (monto > saldo) {
            throw new IllegalArgumentException("La operacion dejaria el saldo negativo.");
        }
        saldo -= monto;
    }

    public double getSaldo() { return saldo; }
}

public class Ejercicio09 {
    public static void main(String[] args) {
        Cuenta c = new Cuenta(200.0);
        try {
            c.retirar(300.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Saldo actual: Q" + c.getSaldo());
    }
}
