package app;

import service.GestionPersonas;

public class Main {

    public static void main(String[] args) {

        GestionPersonas gestion =
                new GestionPersonas();

        gestion.cargarGuias();

        System.out.println(
                "LISTA DE GUIAS");

        gestion.mostrarGuias();

        System.out.println();

        gestion.buscarGuia(
                "Ana Ruiz");
    }
}