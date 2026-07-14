package model;

public class ColaboradorExterno extends RecursoAgencia implements Registrable{
    private String nombre;
    private String rut;
    private String servicio;

    public ColaboradorExterno (String nombre, String rut, String servicio){
        this.nombre = nombre;
        this.rut = rut;
        this.servicio = servicio;
    }

    @Override
    public void mostrarResumen (){
        System.out.println("Colaborador externo: " + nombre
        + " | RUT: " + rut
        + " | Servicio: " + servicio);
    }
    @Override
    public String toString() {
        return "Colaborador externo: " + nombre
                + " | RUT: " + rut
                + " | Servicio: " + servicio;
    }


}
