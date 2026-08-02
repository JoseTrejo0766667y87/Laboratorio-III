import java.util.ArrayList;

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

public class Ejercicio25 {
    public static void main(String[] args) {
        ArrayList<Empleado> empleados = new ArrayList<>();
        empleados.add(new Empleado("Ana", 4000.0));
        empleados.add(new Empleado("Luis", 4500.0));
        empleados.add(new Empleado("Carla", 5200.0));
        for (Empleado emp : empleados) {
            emp.mostrarDatos();
        }
    }
}
