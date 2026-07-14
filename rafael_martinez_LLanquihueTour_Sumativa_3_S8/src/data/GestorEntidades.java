package data;

import model.ColaboradorExterno;
import model.Registrable;
import model.GuiaTuristico;
import model.Vehiculo;


import java.util.ArrayList;

public class GestorEntidades {
    // lista poliformica, los objetos de ella van a estar afetados por la interfaz Registrable
    private ArrayList <Registrable> todosRecursos = new ArrayList<>();

    //metodo para registrar el recurso en la lista, Registrable de tipo recurso
    public void registrarRecurso (Registrable recurso) {
        todosRecursos.add(recurso);
    }

    //metodo para generar reporte
    public void generarRepo () {
        // un recurso registrable que haya en la lista
        for (Registrable r : todosRecursos) {
            // validacion
            if (r instanceof GuiaTuristico || r instanceof ColaboradorExterno) {
                System.out.print("Personal: ");
            } else if (r instanceof Vehiculo) {
                System.out.print("Activo fijo: ");
            }
            r.mostrarDetalles(); //llamada polimorfica;
        }
    }
    // metodo para llamar a todos los recursos o mostrar la lista
    public ArrayList<Registrable> getTodosRecursos() {
        return todosRecursos;
    }
}
