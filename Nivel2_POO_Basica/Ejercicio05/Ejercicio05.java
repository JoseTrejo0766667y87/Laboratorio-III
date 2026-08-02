class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void mostrarDatos() {
        System.out.println("Persona -> Nombre: " + nombre + ", Edad: " + edad);
    }
}

public class Ejercicio05 {
    public static void main(String[] args) {
        Persona p = new Persona("Luis", 35);
        p.mostrarDatos();
    }
}
