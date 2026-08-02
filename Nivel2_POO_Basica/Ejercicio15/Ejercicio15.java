import java.util.ArrayList;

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

public class Ejercicio15 {
    public static void main(String[] args) {
        ArrayList<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Laptop", 4500.0));
        productos.add(new Producto("Mouse", 80.0));
        productos.add(new Producto("Teclado", 150.0));
        for (Producto p : productos) {
            p.mostrarProducto();
        }
    }
}
