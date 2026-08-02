class Persona {
    private String nombre;
    private int edad;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        this.edad = edad;
    }
}

public class Ejercicio03 {
    public static void main(String[] args) {
        Persona p = new Persona();
        p.setNombre("Carlos");
        try {
            p.setEdad(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        p.setEdad(28);
        System.out.println("Nombre: " + p.getNombre() + ", Edad: " + p.getEdad());
    }
}
