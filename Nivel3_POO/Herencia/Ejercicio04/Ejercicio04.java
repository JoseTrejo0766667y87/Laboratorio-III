class Animal {
    protected String nombre;

    public Animal(String nombre) { this.nombre = nombre; }

    public void sonido() {
        System.out.println(nombre + " hace un sonido generico.");
    }
}

class Perro extends Animal {
    public Perro(String nombre) { super(nombre); }

    @Override
    public void sonido() {
        System.out.println(nombre + " ladra: Guau guau!");
    }
}

public class Ejercicio04 {
    public static void main(String[] args) {
        Perro p = new Perro("Toby");
        p.sonido();
    }
}
