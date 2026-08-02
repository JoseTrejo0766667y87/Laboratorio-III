class Estudiante {
    private String nombre;

    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
}

public class Ejercicio16 {
    public static void main(String[] args) {
        Estudiante e = new Estudiante("Sofia");
        System.out.println("Estudiante creado: " + e.getNombre());
    }
}
