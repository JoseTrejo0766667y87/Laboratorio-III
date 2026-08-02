public class Ejercicio18 {
    static double dividirSeguro(double a, double b) {
        try {
            if (b == 0) {
                throw new ArithmeticException("No se puede dividir entre cero.");
            }
            return a / b;
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
            return 0;
        }
    }

    public static void main(String[] args) {
        System.out.println("10 / 2 = " + dividirSeguro(10, 2));
        System.out.println("10 / 0 = " + dividirSeguro(10, 0));
    }
}
