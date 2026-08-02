public class Ejercicio13 {
    public static void main(String[] args) {
        int nota = -5;
        try {
            if (nota < 0 || nota > 100) {
                throw new IllegalArgumentException("La nota debe estar entre 0 y 100.");
            }
            System.out.println("Nota valida: " + nota);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
