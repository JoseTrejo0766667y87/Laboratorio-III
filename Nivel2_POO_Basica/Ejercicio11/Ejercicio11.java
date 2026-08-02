class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
}

public class Ejercicio11 {
    public static void main(String[] args) {
        Producto p = new Producto("Teclado", 150.0);
        System.out.println(p.getNombre() + " - Q" + p.getPrecio());
    }
}
