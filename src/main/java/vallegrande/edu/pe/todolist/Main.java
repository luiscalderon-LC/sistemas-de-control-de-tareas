package vallegrande.edu.pe.todolist;

import vallegrande.edu.pe.todolist.view.VistaTareas;
import vallegrande.edu.pe.todolist.Controler.ControladorTareas;

public class Main {
    public static void main(String[] args) {
        VistaTareas vista = new VistaTareas();
        new ControladorTareas(vista);
        vista.setVisible(true);
    }
}