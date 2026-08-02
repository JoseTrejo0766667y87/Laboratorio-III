public class Ejercicio08 {
    static int dividir(int a, int b) {
        return a / b;
    }

    public static void main(String[] args) {
        try {
            System.out.println("10 / 2 = " + dividir(10, 2));
            System.out.println("10 / 0 = " + dividir(10, 0));
        } catch (ArithmeticException e) {
            System.out.println("Error en el metodo dividir: " + e.getMessage());
        }
    }
}
