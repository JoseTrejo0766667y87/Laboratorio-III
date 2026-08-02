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
        return lado * lado;
    }
}

public class Ejercicio04 {
    public static void main(String[] args) {
        Cuadrado c = new Cuadrado(4);
        System.out.println("Area del cuadrado: " + c.area());
    }
}
