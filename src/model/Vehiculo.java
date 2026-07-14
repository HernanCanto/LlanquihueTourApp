package model;

public class Vehiculo extends RecursoAgencia implements Registrable {

    private String patente;
    private String marca;
    private int capacidad;

    public Vehiculo (String patente, String marca, int capacidad){
    this.patente = patente;
    this.marca = marca;
    this.capacidad = capacidad;


    }
    @Override
    public void mostrarResumen() {
        System.out.println("Vehiculo: " + marca
        + " | Patente: " + patente
        + " | Capacidad: " + capacidad);
    }
    @Override
    public String toString() {
        return "Vehículo: " + marca
                + " | Patente: " + patente
                + " | Capacidad: " + capacidad;
    }
}
