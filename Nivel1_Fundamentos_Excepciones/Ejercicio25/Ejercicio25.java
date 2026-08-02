import java.util.Scanner;

public class Ejercicio25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--- Menu ---");
        System.out.println("1. Sumar");
        System.out.println("2. Dividir");
        System.out.print("Seleccione una opcion: ");
        try {
            int opcion = Integer.parseInt(sc.nextLine());
            switch (opcion) {
                case 1:
                    System.out.println("Resultado: " + (5 + 3));
                    break;
                case 2:
                    System.out.println("Resultado: " + (10 / 2));
                    break;
                default:
                    throw new IllegalArgumentException("Opcion no valida.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar un numero.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
