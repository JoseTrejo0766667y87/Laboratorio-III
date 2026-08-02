class Estudiante {
    private String nombre;
    private double[] notas;

    public Estudiante(String nombre, double[] notas) {
        this.nombre = nombre;
        for (double n : notas) {
            if (n < 0 || n > 100) {
                throw new IllegalArgumentException("Las notas deben estar entre 0 y 100.");
            }
        }
        this.notas = notas;
    }
}

public class Ejercicio20 {
    public static void main(String[] args) {
        try {
            Estudiante e = new Estudiante("Fernanda", new double[]{80, 120, 50});
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        Estudiante valido = new Estudiante("Fernanda", new double[]{80, 90, 50});
        System.out.println("Estudiante creado correctamente con notas validas.");
    }
}
