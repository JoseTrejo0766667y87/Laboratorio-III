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

public class Ejercicio05 {
    static void hacerSonar(Animal a) {
        a.sonido();
    }

    public static void main(String[] args) {
        hacerSonar(new Perro("Toby"));
        hacerSonar(new Gato("Michi"));
        hacerSonar(new Animal("Desconocido"));
    }
}
