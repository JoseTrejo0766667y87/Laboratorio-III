interface Vehiculo {
    void mover();
}

class Carro implements Vehiculo {
    @Override
    public void mover() {
        System.out.println("El carro avanza por la carretera.");
    }
}

class Moto implements Vehiculo {
    @Override
    public void mover() {
        System.out.println("La moto avanza esquivando el trafico.");
    }
}

public class Ejercicio05 {
    public static void main(String[] args) {
        Vehiculo[] vehiculos = { new Carro(), new Moto() };
        for (Vehiculo v : vehiculos) {
            v.mover();
        }
    }
}
