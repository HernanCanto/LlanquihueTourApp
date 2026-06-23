package util;

import model.Direccion;
import model.GuiaTuristico;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class LectorArchivo {

    public ArrayList<GuiaTuristico> leerGuias(String ruta) {

        ArrayList<GuiaTuristico> guias =
                new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(ruta));

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos =
                        linea.split(",");

                Direccion direccion =
                        new Direccion(
                                datos[2],
                                datos[3]);

                GuiaTuristico guia =
                        new GuiaTuristico(
                                datos[0],
                                datos[1],
                                direccion,
                                datos[4]);

                guias.add(guia);
            }

            br.close();

        } catch (Exception e) {

            System.out.println(
                    "Error al leer archivo");
        }

        return guias;
    }
}