package universidad.ui;

import universidad.dao.InscripcionDAO;
import universidad.modelo.Curso;
import universidad.modelo.Estudiante;
import universidad.modelo.Inscripcion;
import universidad.H2Database;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class VentanaPrincipal extends JFrame {
    private final JTable tabla;
    private final DefaultTableModel modeloTabla;
    private final InscripcionDAO inscripcionDAO;

    public VentanaPrincipal() {
        setTitle("Gestión de Inscripciones");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Conexión y DAO
        try {
            Connection conn = H2Database.getConnection();
            inscripcionDAO = new InscripcionDAO( conn);
        } catch (SQLException e) {
            throw new RuntimeException("Error conectando a la BD", e);
        }

        // Modelo de tabla
        modeloTabla = new DefaultTableModel(new Object[]{"ID", "Estudiante", "Curso", "Estado"}, 0);
        tabla = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tabla);

        // Botones
        JButton btnAgregar = new JButton("Agregar");
        JButton btnActualizar = new JButton("Actualizar Estado");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnRefrescar = new JButton("Refrescar");

        btnAgregar.addActionListener(e -> agregarInscripcion());
        btnActualizar.addActionListener(e -> actualizarEstado());
        btnEliminar.addActionListener(e -> eliminarInscripcion());
        btnRefrescar.addActionListener(e -> cargarInscripciones());

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnAgregar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnRefrescar);

        // Layout
        setLayout(new BorderLayout());
        add(scroll, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        // Primera carga
        cargarInscripciones();
    }

    private void cargarInscripciones() {
        modeloTabla.setRowCount(0);
        List<Inscripcion> lista = inscripcionDAO.listar();
        for (Inscripcion i : lista) {
            modeloTabla.addRow(new Object[]{
                    i.getId(),
                    i.getEstudiante().getNombre(),
                    i.getCurso().getNombre(),
                    i.getEstado()
            });
        }
    }

    private void agregarInscripcion() {
        String estudiante = JOptionPane.showInputDialog(this, "Nombre del estudiante:");
        String curso = JOptionPane.showInputDialog(this, "Nombre del curso:");
        String estado = JOptionPane.showInputDialog(this, "Estado (ej. Activo, Pendiente):");

        if (estudiante != null && curso != null && estado != null) {
            Estudiante est = new Estudiante(0, estudiante, "");
            Curso cur = new Curso(0, curso, null);
            Inscripcion ins = new Inscripcion(est, cur, estado);
            inscripcionDAO.guardar(ins);
            cargarInscripciones();
        }
    }

    private void actualizarEstado() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una inscripción.");
            return;
        }
        long id = (long) tabla.getValueAt(fila, 0);
        String nuevoEstado = JOptionPane.showInputDialog(this, "Nuevo estado:");
        if (nuevoEstado != null) {
            inscripcionDAO.actualizarEstado(id, nuevoEstado);
            cargarInscripciones();
        }
    }

    private void eliminarInscripcion() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una inscripción.");
            return;
        }
        long id = (long) tabla.getValueAt(fila, 0);
        inscripcionDAO.eliminar(id);
        cargarInscripciones();
    }
}
