abstract class Figura {
    protected String nombre;

    public Figura(String nombre) { this.nombre = nombre; }

    public abstract double area();
}

class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        super("Circulo");
        this.radio = radio;
    }

    @Override
    public double area() {
        return Math.PI * radio * radio;
    }
}

public class Ejercicio05 {
    public static void main(String[] args) {
        Circulo c = new Circulo(3);
        System.out.println("Area del circulo: " + c.area());
    }
}
