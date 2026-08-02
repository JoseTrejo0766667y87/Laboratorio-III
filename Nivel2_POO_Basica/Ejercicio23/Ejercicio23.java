class Empleado {
    private String nombre;
    private double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        setSalario(salario);
    }

    public void setSalario(double salario) {
        if (salario <= 0) {
            throw new IllegalArgumentException("El salario debe ser mayor a cero.");
        }
        this.salario = salario;
    }

    public double getSalario() { return salario; }
}

public class Ejercicio23 {
    public static void main(String[] args) {
        try {
            Empleado emp = new Empleado("Mario", -100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        Empleado valido = new Empleado("Mario", 3800.0);
        System.out.println("Salario valido: Q" + valido.getSalario());
    }
}
