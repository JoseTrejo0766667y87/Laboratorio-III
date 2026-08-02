public class Ejercicio17 {
    public static void main(String[] args) {
        String palabra = "Java";
        try {
            System.out.println("Caracter: " + palabra.charAt(10));
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Error: posicion fuera de rango en el texto.");
        }
    }
}
