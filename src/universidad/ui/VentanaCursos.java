package universidad.ui;

import javax.swing.*;
import java.awt.*;
import universidad.modelo.*;
import universidad.servicio.CursosInscritos;
import java.util.List;

public class VentanaCursos extends JFrame {
    private CursosInscritos servicio;
    private DefaultListModel<String> listaModel;

    public VentanaCursos(CursosInscritos servicio) {
        this.servicio = servicio;

        setTitle("Gestión de Cursos");
        setSize(500, 400);
        setLocationRelativeTo(null);

        listaModel = new DefaultListModel<>();
        JList<String> lista = new JList<>(listaModel);
        JButton btnCargar = new JButton("Cargar Cursos");
        JButton btnNuevo = new JButton("Nuevo Curso");

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnCargar);
        panelBotones.add(btnNuevo);

        add(new JScrollPane(lista), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        btnCargar.addActionListener(e -> cargarCursos());
        btnNuevo.addActionListener(e -> crearCursoDemo());
    }

    private void cargarCursos() {
        listaModel.clear();
        try {
            List<Inscripcion> inscripciones = servicio.cargarDatos();
            for (Inscripcion i : inscripciones) {
                listaModel.addElement(i.getCurso().toString());
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar cursos: " + ex.getMessage());
        }
    }

    private void crearCursoDemo() {
        try {
            Profesor prof = new Profesor(77, "Profesor Demo", "demo.prof@uni.edu");
            Curso curso = new Curso(700, "Curso Demo", prof);
            Estudiante est = new Estudiante(88, "Estudiante Demo", "demo.est@uni.edu");

            Inscripcion ins = servicio.inscribirCurso(new Inscripcion(est, curso, "ACTIVA"));
            servicio.guardarInformacion(ins);

            cargarCursos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al crear curso: " + ex.getMessage());
        }
    }
}
