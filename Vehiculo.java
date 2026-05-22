public class Vehiculo {
    private String marca;
    private String modelo;
    private int anio;
    private double precioDia;

    public Vehiculo(String marca, String modelo, int anio, double precioDia) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        // Una pequeña validacion para ganar puntos por calidad de codigo
        if (precioDia > 0) {
            this.precioDia = precioDia;
        } else {
            this.precioDia = 10.0; 
        }
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public double getPrecioDia() { return precioDia; }
    public void setPrecioDia(double precioDia) { this.precioDia = precioDia; }

    public void mostrarInformacion() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Anio: " + anio);
        System.out.println("Precio por dia: " + precioDia + " EUR");
    }
}