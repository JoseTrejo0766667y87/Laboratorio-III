class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
}

public class Ejercicio12 {
    public static void main(String[] args) {
        Producto p = new Producto("Mouse", 80.0);
        p.setPrecio(95.0);
        System.out.println("Nuevo precio: Q" + p.getPrecio());
    }
}
