public class Ejercicio22 {
    static void validarLongitud(String texto, int maxLongitud) {
        if (texto.length() > maxLongitud) {
            throw new IllegalArgumentException("El texto excede la longitud maxima de " + maxLongitud + " caracteres.");
        }
        System.out.println("Texto valido: " + texto);
    }

    public static void main(String[] args) {
        try {
            validarLongitud("Este texto es demasiado largo", 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
