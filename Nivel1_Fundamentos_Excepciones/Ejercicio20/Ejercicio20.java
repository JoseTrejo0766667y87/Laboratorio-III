public class Ejercicio20 {
    public static void main(String[] args) {
        try {
            System.out.println("Iniciando proceso...");
            throw new RuntimeException("Error simulado de forma controlada.");
        } catch (RuntimeException e) {
            System.out.println("Excepcion capturada: " + e.getMessage());
        }
    }
}
