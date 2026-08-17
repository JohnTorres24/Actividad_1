//clase motocicleta:

public class Motocicleta extends Vehiculo {
    private int cilindraje;

    public Motocicleta() {
    }

    public Motocicleta(int cilindraje) {
        this.cilindraje = cilindraje;
    }

    public Motocicleta(String placa, int anio, String marca, String modelo, double precioBase, int cilindraje) {
        super(placa, anio, marca, modelo, precioBase);
        this.cilindraje = cilindraje;
    }

    public String getCilindraje() {
        return "hola soy cilindraje";
    }

    public void setCilindraje(int cilindraje) {
        this.cilindraje = cilindraje;
    }

    @Override
    public String toString() {
        return "Motocicleta{" +
                "cilindraje=" + cilindraje +
                '}';
    }
}