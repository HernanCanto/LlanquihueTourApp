package ui;
import data.GestorEntidades;
import model.Vehiculo;
import model.ColaboradorExterno;

import javax.swing.JOptionPane;

public class MenuGUI {
    private GestorEntidades gestor;
    public MenuGUI() {
        gestor = new GestorEntidades();
    }
    public void iniciar() {

        int opcion;

        do {

            String menu = """
                LLANQUIHUE TOUR
                
                1. Agregar vehículo
                2. Agregar colaborador externo
                3. Mostrar entidades
                4. Salir
                """;

            opcion = Integer.parseInt(
                    JOptionPane.showInputDialog(menu)
            );

            switch (opcion) {

                case 1:
                    agregarVehiculo();
                    break;

                case 2:
                    agregarColaborador();
                    break;

                case 3:
                    JOptionPane.showMessageDialog(
                            null,
                            gestor.obtenerResumenEntidades(),
                            "Entidades registradas",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    break;

                case 4:
                    JOptionPane.showMessageDialog(
                            null,
                            "Programa finalizado."
                    );
                    break;

                default:
                    JOptionPane.showMessageDialog(
                            null,
                            "Opción no válida."
                    );
            }

        } while (opcion != 4);
    }
    private void agregarVehiculo() {

        String patente = JOptionPane.showInputDialog(
                "Ingrese la patente:"
        );

        String marca = JOptionPane.showInputDialog(
                "Ingrese la marca:"
        );

        int capacidad = Integer.parseInt(
                JOptionPane.showInputDialog(
                        "Ingrese la capacidad:"
                )
        );

        Vehiculo vehiculo = new Vehiculo(
                patente,
                marca,
                capacidad
        );

        gestor.agregarEntidad(vehiculo);

        JOptionPane.showMessageDialog(
                null,
                "Vehículo agregado correctamente."
        );
    }
    private void agregarColaborador() {

        String nombre = JOptionPane.showInputDialog(
                "Ingrese el nombre:"
        );

        String rut = JOptionPane.showInputDialog(
                "Ingrese el RUT:"
        );

        String servicio = JOptionPane.showInputDialog(
                "Ingrese el servicio:"
        );

        ColaboradorExterno colaborador = new ColaboradorExterno(
                nombre,
                rut,
                servicio
        );

        gestor.agregarEntidad(colaborador);

        JOptionPane.showMessageDialog(
                null,
                "Colaborador externo agregado correctamente."
        );
    }

}


