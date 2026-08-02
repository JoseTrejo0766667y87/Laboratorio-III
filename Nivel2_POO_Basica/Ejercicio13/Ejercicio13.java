class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        setPrecio(precio);
    }

    public void setPrecio(double precio) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a cero.");
        }
        this.precio = precio;
    }

    public double getPrecio() { return precio; }
}

public class Ejercicio13 {
    public static void main(String[] args) {
        try {
            Producto p = new Producto("Monitor", -50.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        Producto valido = new Producto("Monitor", 899.0);
        System.out.println("Precio valido: Q" + valido.getPrecio());
    }
}
