abstract class Figura {
    protected String nombre;

    public Figura(String nombre) { this.nombre = nombre; }

    public abstract double area();
}

class Cuadrado extends Figura {
    private double lado;

    public Cuadrado(double lado) {
        super("Cuadrado");
        this.lado = lado;
    }

    @Override
    public double area() {
        return 0;
    }
}

public class Ejercicio03 {
    public static void main(String[] args) {
        Cuadrado c = new Cuadrado(5);
        System.out.println("Clase Cuadrado creada, hereda de Figura.");
    }
}
