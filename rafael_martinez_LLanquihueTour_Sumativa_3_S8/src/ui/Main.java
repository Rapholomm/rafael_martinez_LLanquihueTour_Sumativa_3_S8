package ui;

import data.GestorEntidades;
import model.*;
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        GestorEntidades gerenteEm = new GestorEntidades();
        String menu = "1 - Registrar Guia\n2 - Registrar Vehiculo\n3 - Registrar Colaborador Externo\n4 - Ver reporte\n5 - Salir";

        while (true) {

            String op = JOptionPane.showInputDialog(menu);
            if (op == null || op.equals("5")) break;

            switch (op) {

                case "1":

                    String idG = JOptionPane.showInputDialog("Id Guía: ");
                    String nomI = JOptionPane.showInputDialog("Nombre del Guia:");
                    String leng = JOptionPane.showInputDialog("Idioma:");
                    gerenteEm.registrarRecurso(new GuiaTuristico(idG, nomI, leng));
                    break;

                case "2":

                    String patV = JOptionPane.showInputDialog("patente Vehiculo: ");
                    String tipoV = JOptionPane.showInputDialog("Tipo de Vehiculo: ");
                    String est = JOptionPane.showInputDialog("Estado (Funcional/Mantenimiento): ");
                    gerenteEm.registrarRecurso(new Vehiculo(patV, tipoV, est));
                    break;

                case "3":

                    String idCol = JOptionPane.showInputDialog("id Colaborador: ");
                    String nomCol = JOptionPane.showInputDialog("Nombre Colaborador Externo: ");
                    String esp = JOptionPane.showInputDialog("Especialidad:");
                    gerenteEm.registrarRecurso(new ColaboradorExterno(idCol, nomCol, esp));
                    break;

                case "4":

                    gerenteEm.generarRepo();
                    JOptionPane.showMessageDialog(null, "Reporte generado en consola.");
                    break;

                default: JOptionPane.showMessageDialog(null, "Opción inválida");
            }

        }


    }

}