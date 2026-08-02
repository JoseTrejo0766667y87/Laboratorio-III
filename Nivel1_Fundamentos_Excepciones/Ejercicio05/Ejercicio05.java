public class Ejercicio05 {
    public static void main(String[] args) {
        try {
            int resultado = 20 / 4;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error aritmetico.");
        } finally {
            System.out.println("Proceso finalizado (bloque finally).");
        }
    }
}
