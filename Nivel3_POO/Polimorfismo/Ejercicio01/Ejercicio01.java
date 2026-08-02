class Animal {
    protected String nombre;

    public Animal(String nombre) { this.nombre = nombre; }

    public void sonido() {
        System.out.println(nombre + " hace un sonido generico.");
    }
}

class Gato extends Animal {
    public Gato(String nombre) { super(nombre); }
}

public class Ejercicio01 {
    public static void main(String[] args) {
        Gato g = new Gato("Michi");
        System.out.println("Clase Gato creada, hereda de Animal.");
    }
}
