package model;

public class Vehiculo  extends RecursoAgencia implements Registrable{

    private String estado;

    public Vehiculo(String estado) {
        this.estado = estado;
    }

    public Vehiculo(String id, String nombre, String estado) {
        super(id, nombre);
        this.estado = estado;
    }

    //hacemos el overrride del metodo

    @Override
    public void mostrarDetalles() {
        System.out.println("[Vehiculo] PATENTE:" + id + "| Tipo: " + nombre + "| Estado Vehiculo: "+ estado);
    }
}
