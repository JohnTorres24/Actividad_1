import java.time.Year;
public abstract class   Vehiculo {
private  String placa;
private  String marca;
private String modelo;
private int anio;
private double precioBase;

    public Vehiculo() {
    }

    public Vehiculo(String placa, int anio, String marca, String modelo, double precioBase) {
        this.placa = placa;
        this.anio = anio;
        this.marca = marca;
        this.modelo = modelo;
        this.precioBase = precioBase;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "anio=" + anio +
                ", placa='" + placa + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", precioBase=" + precioBase +
                '}';
    }

}
