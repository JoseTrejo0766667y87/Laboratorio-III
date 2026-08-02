public class Ejercicio04 {
    public static void main(String[] args) {
        int[] datos = {1, 2, 3};
        try {
            System.out.println(datos[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Mensaje personalizado: el indice solicitado no existe en el arreglo.");
        }
    }
}
