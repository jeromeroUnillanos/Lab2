package universidad.ui;

import javax.swing.*;
import java.awt.*;
import universidad.modelo.*;
import universidad.servicio.CursosInscritos;
import java.util.List;

public class VentanaProfesores extends JFrame {
    private CursosInscritos servicio;
    private DefaultListModel<String> listaModel;

    public VentanaProfesores(CursosInscritos servicio) {
        this.servicio = servicio;

        setTitle("Gestión de Profesores");
        setSize(500, 400);
        setLocationRelativeTo(null);

        listaModel = new DefaultListModel<>();
        JList<String> lista = new JList<>(listaModel);
        JButton btnCargar = new JButton("Cargar Profesores");
        JButton btnNuevo = new JButton("Nuevo Profesor");

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnCargar);
        panelBotones.add(btnNuevo);

        add(new JScrollPane(lista), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        btnCargar.addActionListener(e -> cargarProfesores());
        btnNuevo.addActionListener(e -> crearProfesorDemo());
    }

    private void cargarProfesores() {
        listaModel.clear();
        try {
            List<Inscripcion> inscripciones = servicio.cargarDatos();
            for (Inscripcion i : inscripciones) {
                listaModel.addElement(i.getCurso().getProfesor().toString());
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar profesores: " + ex.getMessage());
        }
    }

    private void crearProfesorDemo() {
        try {
            Profesor prof = new Profesor(55, "Profesor Nuevo", "nuevo.prof@uni.edu");
            Curso curso = new Curso(555, "Curso con Profesor Nuevo", prof);
            Estudiante est = new Estudiante(99, "Alumno Nuevo", "nuevo.alum@uni.edu");

            Inscripcion ins = servicio.inscribirCurso(new Inscripcion(est, curso, "ACTIVA"));
            servicio.guardarInformacion(ins);

            cargarProfesores();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al crear profesor: " + ex.getMessage());
        }
    }
}
