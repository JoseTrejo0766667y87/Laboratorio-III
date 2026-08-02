public class Ejercicio12 {
    public static void main(String[] args) {
        String[] valores = {"10", "abc", "0"};
        for (String v : valores) {
            try {
                int numero = Integer.parseInt(v);
                System.out.println("100 / " + numero + " = " + (100 / numero));
            } catch (NumberFormatException | ArithmeticException e) {
                System.out.println("Error procesando \"" + v + "\": " + e.getMessage());
            }
        }
    }
}
