public class Ejercicio01 {
    public static void main(String[] args) {
        int a = 10, b = 0;
        try {
            int resultado = a / b;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: no se puede dividir entre cero. (" + e.getMessage() + ")");
        }
    }
}
