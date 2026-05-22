public class Coche extends Vehiculo {
    private int numeroPuertas;

    public Coche(String marca, String modelo, int anio, double precioDia, int numeroPuertas) {
        super(marca, modelo, anio, precioDia);
        this.numeroPuertas = numeroPuertas;
    }

    public int getNumeroPuertas() { return numeroPuertas; }
    public void setNumeroPuertas(int numeroPuertas) { this.numeroPuertas = numeroPuertas; }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Puertas: " + numeroPuertas);
    }
}