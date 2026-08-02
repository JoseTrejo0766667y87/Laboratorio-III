public class Ejercicio09 {
    static void validarEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        System.out.println("Edad valida: " + edad);
    }

    public static void main(String[] args) {
        try {
            validarEdad(25);
            validarEdad(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
