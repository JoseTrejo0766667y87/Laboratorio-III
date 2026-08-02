import java.util.Scanner;

public class Ejercicio06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un numero positivo: ");
        int numero = sc.nextInt();
        try {
            if (numero < 0) {
                throw new IllegalArgumentException("El numero no puede ser negativo.");
            }
            System.out.println("Numero valido: " + numero);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
