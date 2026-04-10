package vallegrande.edu.pe.todolist.Controler;

import vallegrande.edu.pe.todolist.model.Tarea;
import vallegrande.edu.pe.todolist.view.VistaTareas;

import javax.swing.*;

public class ControladorTareas {
    private VistaTareas vista;

    public ControladorTareas(VistaTareas vista) {
        this.vista = vista;

        vista.btnAgregar.addActionListener(e -> agregarTarea());
        vista.btnEliminar.addActionListener(e -> eliminarTarea());
        vista.btnCompletar.addActionListener(e -> completarTarea());
    }

    private void agregarTarea() {
        String texto = vista.txtTarea.getText().trim();

        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No puedes agregar tareas vacías");
            return;
        }

        vista.modeloLista.addElement(new Tarea(texto));
        vista.txtTarea.setText("");
        actualizarContador();

        JOptionPane.showMessageDialog(null, "Tarea agregada");
    }

    private void eliminarTarea() {
        int index = vista.lista.getSelectedIndex();

        if (index != -1) {
            vista.modeloLista.remove(index);
            actualizarContador();
            JOptionPane.showMessageDialog(null, "Tarea eliminada");
        }
    }

    private void completarTarea() {
        Tarea tarea = vista.lista.getSelectedValue();

        if (tarea != null) {
            tarea.completar();
            vista.lista.repaint();
            JOptionPane.showMessageDialog(null, "Tarea completada");
        }
    }

    private void actualizarContador() {
        vista.lblTotal.setText("Total: " + vista.modeloLista.size());
    }
}