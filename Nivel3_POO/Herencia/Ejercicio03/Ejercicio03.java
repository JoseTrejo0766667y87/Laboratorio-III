class Animal {
    protected String nombre;

    public Animal(String nombre) { this.nombre = nombre; }

    public void sonido() {
        System.out.println(nombre + " hace un sonido generico.");
    }
}

class Perro extends Animal {
    public Perro(String nombre) { super(nombre); }
}

public class Ejercicio03 {
    public static void main(String[] args) {
        Perro p = new Perro("Rocky");
        p.sonido();
    }
}
