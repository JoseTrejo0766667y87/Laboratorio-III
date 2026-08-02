public class Ejercicio03 {
    public static void main(String[] args) {
        String texto = "abc123";
        try {
            int numero = Integer.parseInt(texto);
            System.out.println("Convertido: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("No se pudo convertir \"" + texto + "\" a numero.");
        }
    }
}
