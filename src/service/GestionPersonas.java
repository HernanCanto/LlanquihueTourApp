package service;

import model.GuiaTuristico;
import util.LectorArchivo;

import java.util.ArrayList;

public class GestionPersonas {

    private ArrayList<GuiaTuristico> guias;

    public GestionPersonas() {
        guias = new ArrayList<>();
    }

    public void cargarGuias() {

        LectorArchivo lector =
                new LectorArchivo();

        guias =
                lector.leerGuias("guias.csv");
    }

    public void mostrarGuias() {

        for (GuiaTuristico guia : guias) {

            System.out.println(guia);
        }
    }

    public void buscarGuia(String nombre) {

        for (GuiaTuristico guia : guias) {

            if (guia.getNombre()
                    .equalsIgnoreCase(nombre)) {

                System.out.println(
                        "Guia encontrado:");

                System.out.println(guia);
            }
        }
    }
}