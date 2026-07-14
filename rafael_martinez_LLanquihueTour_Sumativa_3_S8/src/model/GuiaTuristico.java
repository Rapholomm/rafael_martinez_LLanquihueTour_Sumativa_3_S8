package model;

// heredo de la clase base los atributos e impleento la interfaz registrable y con ello el metodo
public class GuiaTuristico extends RecursoAgencia implements Registrable {
    private String idioma;

    public GuiaTuristico(String idioma) {
        this.idioma = idioma;
    }

    public GuiaTuristico(String id, String nombre, String idioma) {
        super(id, nombre);
        this.idioma = idioma;
    }


    @Override
    public void mostrarDetalles() {
        System.out.println("[Guía] ID:" + id + "| Nombre: " + nombre + "| Idioma: "+ idioma);
    }
}
