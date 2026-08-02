class Animal {
    protected String nombre;

    public Animal(String nombre) { this.nombre = nombre; }

    public void sonido() {
        System.out.println(nombre + " hace un sonido generico.");
    }
}

class Gato extends Animal {
    public Gato(String nombre) { super(nombre); }

    @Override
    public void sonido() {
        System.out.println(nombre + " maulla: Miau!");
    }
}

public class Ejercicio02 {
    public static void main(String[] args) {
        Gato g = new Gato("Whiskers");
        g.sonido();
    }
}
