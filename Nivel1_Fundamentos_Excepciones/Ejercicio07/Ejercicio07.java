public class Ejercicio07 {
    static void validarPositivo(int numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("El numero " + numero + " es negativo.");
        }
        System.out.println("Numero valido: " + numero);
    }

    public static void main(String[] args) {
        validarPositivo(15);
        try {
            validarPositivo(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
