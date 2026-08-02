class Estudiante {
    private String nombre;
    private double[] notas;

    public Estudiante(String nombre, double[] notas) {
        this.nombre = nombre;
        this.notas = notas;
    }

    public double calcularPromedio() {
        double suma = 0;
        for (double n : notas) suma += n;
        return suma / notas.length;
    }
}

public class Ejercicio18 {
    public static void main(String[] args) {
        Estudiante e = new Estudiante("Elena", new double[]{70, 85, 95});
        System.out.println("Promedio: " + e.calcularPromedio());
    }
}
