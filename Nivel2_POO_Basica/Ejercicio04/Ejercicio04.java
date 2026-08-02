class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
}

public class Ejercicio04 {
    public static void main(String[] args) {
        Persona p = new Persona("Maria", 22);
        System.out.println("Nombre: " + p.getNombre() + ", Edad: " + p.getEdad());
    }
}
