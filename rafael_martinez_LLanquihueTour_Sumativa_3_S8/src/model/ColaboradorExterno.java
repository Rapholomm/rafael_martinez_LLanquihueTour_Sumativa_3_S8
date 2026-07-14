package model;

public class ColaboradorExterno extends RecursoAgencia implements Registrable {
    private String especialidad;

    public ColaboradorExterno() {
    }

    public ColaboradorExterno(String id, String nombre, String especialidad) {
        super(id, nombre);
        this.especialidad = especialidad;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("[Colaborador] ID:" + id + "| Nombre: " + nombre + "| Especialidad: "+ especialidad);
    }
}
