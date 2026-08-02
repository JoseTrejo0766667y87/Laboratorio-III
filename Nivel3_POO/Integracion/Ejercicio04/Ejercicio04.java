interface Vehiculo {
    void mover();
}

class Carro implements Vehiculo {
    @Override
    public void mover() {
        System.out.println("El carro avanza por la carretera.");
    }
}

public class Ejercicio04 {
    public static void main(String[] args) {
        Carro c = new Carro();
        c.mover();
    }
}
