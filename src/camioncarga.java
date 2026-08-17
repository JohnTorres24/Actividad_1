public class camioncarga extends Vehiculo{
    private double capacidadToneladas;

    public camioncarga() {
    }

    public camioncarga(double capacidadToneladas) {
        this.capacidadToneladas = capacidadToneladas;
    }

    public camioncarga(String placa, int anio, String marca, String modelo, double precioBase, double capacidadToneladas) {
        super(placa, anio, marca, modelo, precioBase);
        this.capacidadToneladas = capacidadToneladas;
    }

    public String getCapacidadToneladas() {
        return "hola soy capacidad toneladas";
    }

    public void setCapacidadToneladas(double capacidadToneladas) {
        this.capacidadToneladas = capacidadToneladas;
    }

    @Override
    public String toString() {
        return "camioncarga{" +
                "capacidadToneladas=" + capacidadToneladas +
                '}';
    }
}
