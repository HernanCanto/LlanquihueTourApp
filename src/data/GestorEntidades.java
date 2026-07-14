package data;

import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Registrable;
import model.Vehiculo;

import java.util.ArrayList;

public class GestorEntidades {
    private ArrayList<Registrable> entidades;
    public GestorEntidades() {
        entidades = new ArrayList<>();
    }
    public void agregarEntidad (Registrable entidad) {
        entidades.add(entidad);
    }
    public void mostrarEntidades() {
        for (Registrable entidad : entidades) {
            if (entidad instanceof GuiaTuristico){
                System.out.println("Tipo detectado: Guia turistico");
            }
            if (entidad instanceof Vehiculo) {
                System.out.println("Tipo detectado: Vehiculo");
            }
            if (entidad instanceof ColaboradorExterno) {
                System.out.println("Tipo detectado: Colaborador externo");
            }
            entidad.mostrarResumen();
            System.out.println("-----------------------------------");
        }
    }
    public String obtenerResumenEntidades() {

        String resumen = "";

        for (Registrable entidad : entidades) {

            if (entidad instanceof GuiaTuristico) {
                resumen += "Tipo: Guía turístico\n";

            } else if (entidad instanceof Vehiculo) {
                resumen += "Tipo: Vehículo\n";

            } else if (entidad instanceof ColaboradorExterno) {
                resumen += "Tipo: Colaborador externo\n";
            }

            resumen += entidad.toString() + "\n";
            resumen += "------------------------------\n";
        }

        return resumen;
    }
}
