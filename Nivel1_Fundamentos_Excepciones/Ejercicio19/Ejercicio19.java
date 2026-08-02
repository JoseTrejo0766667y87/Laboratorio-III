public class Ejercicio19 {
    static void validarMayorA100(int numero) {
        if (numero <= 100) {
            throw new IllegalArgumentException("El numero debe ser mayor a 100.");
        }
        System.out.println("Numero valido: " + numero);
    }

    public static void main(String[] args) {
        try {
            validarMayorA100(50);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        validarMayorA100(150);
    }
}
