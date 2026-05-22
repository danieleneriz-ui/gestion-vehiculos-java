public class Motocicleta extends Vehiculo {
    private boolean tieneMaletero;

    public Motocicleta(String marca, String modelo, int anio, double precioDia, boolean tieneMaletero) {
        super(marca, modelo, anio, precioDia);
        this.tieneMaletero = tieneMaletero;
    }

    public boolean isTieneMaletero() { return tieneMaletero; }
    public void setTieneMaletero(boolean tieneMaletero) { this.tieneMaletero = tieneMaletero; }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        if (tieneMaletero) {
            System.out.println("Maletero: Si");
        } else {
            System.out.println("Maletero: No");
        }
    }
}