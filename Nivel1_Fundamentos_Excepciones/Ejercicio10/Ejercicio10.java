public class Ejercicio10 {
    static void validarContrasena(String pass) {
        if (pass.length() < 8) {
            throw new IllegalArgumentException("La contrasena debe tener al menos 8 caracteres.");
        }
        System.out.println("Contrasena valida.");
    }

    public static void main(String[] args) {
        try {
            validarContrasena("abc123");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        validarContrasena("miClave123");
    }
}
