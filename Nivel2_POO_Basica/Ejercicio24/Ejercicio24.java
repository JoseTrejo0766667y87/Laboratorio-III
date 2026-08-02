class Empleado {
    private String nombre;
    private double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public void mostrarDatos() {
        System.out.println("Empleado: " + nombre + " | Salario: Q" + salario);
    }
}

public class Ejercicio24 {
    public static void main(String[] args) {
        Empleado emp = new Empleado("Valeria", 6200.0);
        emp.mostrarDatos();
    }
}
