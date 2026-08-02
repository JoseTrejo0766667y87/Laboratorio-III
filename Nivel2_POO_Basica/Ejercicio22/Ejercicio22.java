class Empleado {
    private String nombre;
    private double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }
}

public class Ejercicio22 {
    public static void main(String[] args) {
        Empleado emp = new Empleado("Karla", 4500.0);
        emp.setSalario(5000.0);
        System.out.println("Salario actualizado: Q" + emp.getSalario());
    }
}
