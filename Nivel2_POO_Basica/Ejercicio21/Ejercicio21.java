class Empleado {
    private String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
}

public class Ejercicio21 {
    public static void main(String[] args) {
        Empleado emp = new Empleado("Roberto");
        System.out.println("Empleado creado: " + emp.getNombre());
    }
}
