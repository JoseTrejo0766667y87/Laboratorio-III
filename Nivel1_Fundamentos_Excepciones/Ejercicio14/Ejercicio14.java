class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}

public class Ejercicio14 {
    public static void main(String[] args) {
        System.out.println("Clase de excepcion personalizada 'SaldoInsuficienteException' creada correctamente.");
    }
}
