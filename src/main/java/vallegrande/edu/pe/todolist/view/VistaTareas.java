package vallegrande.edu.pe.todolist.view;

import javax.swing.*;
import java.awt.*;
import vallegrande.edu.pe.todolist.model.Tarea;

public class VistaTareas extends JFrame {

    public JTextField txtTarea = new JTextField(20);
    public JButton btnAgregar = new JButton("Agregar");
    public JButton btnEliminar = new JButton("Eliminar");
    public JButton btnCompletar = new JButton("Completar");

    public DefaultListModel<Tarea> modeloLista = new DefaultListModel<>();
    public JList<Tarea> lista = new JList<>(modeloLista);

    public JLabel lblTotal = new JLabel("Total: 0");

    public VistaTareas() {
        setTitle("Gestor de Tareas");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.add(txtTarea);
        top.add(btnAgregar);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(lista), BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.add(btnCompletar);
        bottom.add(btnEliminar);
        bottom.add(lblTotal);

        add(bottom, BorderLayout.SOUTH);
    }
}