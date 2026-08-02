class Animal {
    protected String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }
}

class Perro extends Animal {
    public Perro(String nombre) {
        super(nombre);
    }
}

public class Ejercicio02 {
    public static void main(String[] args) {
        Perro p = new Perro("Firulais");
        System.out.println("Perro (" + p.nombre + ") hereda de Animal correctamente.");
    }
}
