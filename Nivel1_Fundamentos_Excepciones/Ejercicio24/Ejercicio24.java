import java.util.Scanner;

public class Ejercicio24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero = 0;
        boolean valido = false;
        int intentos = 0;
        while (!valido && intentos < 3) {
            System.out.print("Ingrese un numero entero: ");
            try {
                numero = Integer.parseInt(sc.nextLine());
                valido = true;
            } catch (NumberFormatException e) {
                intentos++;
                System.out.println("Entrada invalida. Intento " + intentos + " de 3.");
            }
        }
        if (valido) {
            System.out.println("Numero ingresado correctamente: " + numero);
        } else {
            System.out.println("Se agotaron los intentos.");
        }
        sc.close();
    }
}
