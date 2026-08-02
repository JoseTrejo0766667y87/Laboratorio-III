import java.util.ArrayList;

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
    public void sonido() { System.out.println(nombre + " ladra: Guau!"); }
}

class Gato extends Animal {
    public Gato(String nombre) { super(nombre); }

    @Override
    public void sonido() { System.out.println(nombre + " maulla: Miau!"); }
}

public class Ejercicio03 {
    public static void main(String[] args) {
        ArrayList<Animal> animales = new ArrayList<>();
        animales.add(new Perro("Rex"));
        animales.add(new Gato("Nube"));
        System.out.println("Lista de animales creada con " + animales.size() + " elementos.");
    }
}
