package model;

public abstract class RecursoAgencia {
    protected String id;
    protected String nombre;

    //creo los constructores

    // constructor vacío
    public RecursoAgencia() {
    }
    // constructor con los datos o atributos
    public RecursoAgencia(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    //porque no genere los getter and setter? Por que de ella solo quiero que se herede los atributos

}
