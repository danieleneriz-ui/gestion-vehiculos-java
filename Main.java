import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Vehiculo> lista = new ArrayList<>();

        Coche coche1 = new Coche("Toyota", "Corolla", 2022, 45.0, 5);
        Coche coche2 = new Coche("Ford", "Focus", 2020, 40.0, 5);
        
        Motocicleta moto1 = new Motocicleta("Yamaha", "MT-07", 2021, 30.0, true);
        Motocicleta moto2 = new Motocicleta("Honda", "CB500F", 2023, 35.0, false);

        lista.add(coche1);
        lista.add(coche2);
        lista.add(moto1);
        lista.add(moto2);

        for (Vehiculo v : lista) {
            v.mostrarInformacion();
            System.out.println("\n-------------------\n"); // Salto de linea limpio entre bloques
        }
    }
}