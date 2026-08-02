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

    public void mostrarResultado() {
        double promedio = calcularPromedio();
        String estado = promedio >= 60 ? "Aprobado" : "Reprobado";
        System.out.println(nombre + " -> Promedio: " + promedio + " (" + estado + ")");
    }
}

public class Ejercicio19 {
    public static void main(String[] args) {
        Estudiante e = new Estudiante("Diego", new double[]{55, 60, 50});
        e.mostrarResultado();
    }
}
