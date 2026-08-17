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

    public String getAnio() {
        return "hola soy el anio";
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getMarca() {
        return "hola soy marca";
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return "hola soy modelo";
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return "hola soy placa";
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getPrecioBase() {
        return "hola soy precioBase";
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
