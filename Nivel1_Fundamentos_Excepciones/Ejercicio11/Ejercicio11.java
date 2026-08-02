public class Ejercicio11 {
    public static void main(String[] args) {
        int[] numeros = {10, 20, 30};
        try {
            System.out.println("Elemento: " + numeros[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: indice fuera de rango del arreglo.");
        }
    }
}
