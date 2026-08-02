import java.util.Scanner;

public class Ejercicio02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un numero entero: ");
        try {
            int numero = Integer.parseInt(sc.nextLine());
            System.out.println("Numero valido: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar un numero entero valido.");
        }
        sc.close();
    }
}
