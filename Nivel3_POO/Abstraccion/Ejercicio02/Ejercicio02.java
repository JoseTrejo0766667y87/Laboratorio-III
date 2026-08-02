abstract class Figura {
    protected String nombre;

    public Figura(String nombre) { this.nombre = nombre; }

    public abstract double area();
}

public class Ejercicio02 {
    public static void main(String[] args) {
        System.out.println("Metodo abstracto area() agregado a la clase Figura.");
    }
}
