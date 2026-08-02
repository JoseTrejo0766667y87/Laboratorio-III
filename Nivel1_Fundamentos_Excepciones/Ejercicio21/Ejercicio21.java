public class Ejercicio21 {
    static void validarEmail(String email) {
        if (!email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("El correo \"" + email + "\" no tiene un formato valido.");
        }
        System.out.println("Correo valido: " + email);
    }

    public static void main(String[] args) {
        try {
            validarEmail("correo-invalido");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        validarEmail("usuario@dominio.com");
    }
}
