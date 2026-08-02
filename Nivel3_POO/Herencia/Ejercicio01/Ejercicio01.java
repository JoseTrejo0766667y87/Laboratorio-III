class Animal {
    protected String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }
}

public class Ejercicio01 {
    public static void main(String[] args) {
        Animal a = new Animal("Generico");
        System.out.println("Clase Animal creada correctamente.");
    }
}
