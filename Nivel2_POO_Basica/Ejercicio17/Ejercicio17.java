class Estudiante {
    private String nombre;
    private double[] notas;

    public Estudiante(String nombre, double[] notas) {
        this.nombre = nombre;
        this.notas = notas;
    }

    public double[] getNotas() { return notas; }
}

public class Ejercicio17 {
    public static void main(String[] args) {
        Estudiante e = new Estudiante("Pedro", new double[]{80, 90, 75});
        System.out.print("Notas: ");
        for (double n : e.getNotas()) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
}
