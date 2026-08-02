import java.util.Scanner;

public class Ejercicio23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese su edad: ");
        try {
            int edad = Integer.parseInt(sc.nextLine());
            System.out.println("Edad ingresada: " + edad);
        } catch (NumberFormatException e) {
            System.out.println("Error: entrada invalida, debe ser un numero.");
        }
        sc.close();
    }
}
