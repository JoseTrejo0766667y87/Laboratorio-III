class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public void mostrarProducto() {
        System.out.println("Producto: " + nombre + " | Precio: Q" + precio);
    }
}

public class Ejercicio14 {
    public static void main(String[] args) {
        Producto p = new Producto("Audifonos", 120.0);
        p.mostrarProducto();
    }
}
