package universidad.ui;

import javax.swing.*;
import java.awt.*;
import universidad.modelo.*;
import universidad.servicio.CursosInscritos;
import java.util.List;

public class VentanaInscripciones extends JFrame {
    private CursosInscritos servicio;
    private DefaultListModel<String> listaModel;

    public VentanaInscripciones(CursosInscritos servicio) {
        this.servicio = servicio;

        setTitle("Inscripciones");
        setSize(500, 400);
        setLocationRelativeTo(null);

        listaModel = new DefaultListModel<>();
        JList<String> lista = new JList<>(listaModel);
        JButton btnCargar = new JButton("Cargar Inscripciones");
        JButton btnNueva = new JButton("Nueva Inscripción");

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnCargar);
        panelBotones.add(btnNueva);

        add(new JScrollPane(lista), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        btnCargar.addActionListener(e -> cargarInscripciones());
        btnNueva.addActionListener(e -> crearInscripcionDemo());
    }

    private void cargarInscripciones() {
        listaModel.clear();
        try {
            List<Inscripcion> inscripciones = servicio.cargarDatos();
            for (Inscripcion i : inscripciones) {
                listaModel.addElement(i.toString());
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar: " + ex.getMessage());
        }
    }

    private void crearInscripcionDemo() {
        try {
            Estudiante est = new Estudiante(99, "Demo Estudiante", "demo@uni.edu");
            Profesor prof = new Profesor(50, "Demo Profesor", "prof@uni.edu");
            Curso curso = new Curso(500, "Demo Curso", prof);
            Inscripcion ins = servicio.inscribirCurso(new Inscripcion(est, curso, "ACTIVA"));
            servicio.guardarInformacion(ins);
            cargarInscripciones();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al inscribir: " + ex.getMessage());
        }
    }
}
