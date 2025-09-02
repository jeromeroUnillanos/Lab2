package universidad;

import universidad.H2Database;
import universidad.modelo.Estudiante;
import java.sql.*;
import javax.swing.*;
import java.awt.*;

public class VentanaEstudiantes extends JFrame {
    private JTextField txtNombre, txtCorreo;
    private JButton btnAgregar, btnCargar;
    private DefaultListModel<String> modeloLista;
    private JList<String> lista;

    public VentanaEstudiantes() {
        setTitle("Gestión de Estudiantes (H2)");
        setSize(400, 300);
        setLocationRelativeTo(null);

        // Panel superior: formulario
        JPanel form = new JPanel(new GridLayout(2, 2, 5, 5));
        form.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        form.add(txtNombre);
        form.add(new JLabel("Correo:"));
        txtCorreo = new JTextField();
        form.add(txtCorreo);

        btnAgregar = new JButton("Agregar Estudiante");
        btnCargar = new JButton("Cargar Estudiantes");

        // Lista
        modeloLista = new DefaultListModel<>();
        lista = new JList<>(modeloLista);

        add(form, BorderLayout.NORTH);
        add(btnAgregar, BorderLayout.CENTER);
        add(btnCargar, BorderLayout.EAST);
        add(new JScrollPane(lista), BorderLayout.SOUTH);

        // Eventos
        btnAgregar.addActionListener(e -> agregarEstudiante());
        btnCargar.addActionListener(e -> cargarEstudiantes());
    }

    private void agregarEstudiante() {
        try (Connection conn = H2Database.getConnection()) {
            String sql = "INSERT INTO estudiantes (nombre, correo) VALUES (?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txtNombre.getText());
            ps.setString(2, txtCorreo.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Estudiante agregado correctamente");
            txtNombre.setText("");
            txtCorreo.setText("");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al agregar estudiante");
        }
    }

    private void cargarEstudiantes() {
        modeloLista.clear();
        try (Connection conn = H2Database.getConnection()) {
            String sql = "SELECT id, nombre, correo FROM estudiantes";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String correo = rs.getString("correo");
                modeloLista.addElement(id + " - " + nombre + " (" + correo + ")");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
