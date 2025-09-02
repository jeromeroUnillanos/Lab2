package universidad.dao;

import universidad.modelo.Inscripcion;
import universidad.modelo.Curso;
import universidad.modelo.Estudiante;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InscripcionDAO {
    private final Connection conn;

    public InscripcionDAO(Connection conn) {
        this.conn = conn;
    }

    //  guardar nueva inscripción
    public void guardar(Inscripcion i) {
        String sql = "INSERT INTO Inscripciones (estudiante_id, curso_id, estado) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, i.getEstudiante().getId());
            ps.setInt(2, i.getCurso().getId());
            ps.setString(3, i.getEstado());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) i.setId(rs.getLong(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 👉 Actualizar estado de una inscripción
    public boolean actualizarEstado(long id, String nuevoEstado) {
        String sql = "UPDATE Inscripciones SET estado=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setLong(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 👉 Eliminar inscripción
    public void eliminar(long id) {
        String sql = "DELETE FROM Inscripciones WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 👉 Listar todas las inscripciones (con JOIN para traer nombres de estudiante y curso)
    public List<Inscripcion> listar() {
        List<Inscripcion> lista = new ArrayList<>();
        String sql = """
            SELECT i.id, e.id AS estudiante_id, e.nombre AS estudiante_nombre,
                   c.id AS curso_id, c.nombre AS curso_nombre,
                   i.estado
            FROM Inscripciones i
            JOIN Estudiante e ON i.estudiante_id = e.id
            JOIN Curso c ON i.curso_id = c.id
            """;
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Estudiante est = new Estudiante(
                        rs.getInt("estudiante_id"),
                        rs.getString("estudiante_nombre"),
                        "" // email no lo pedimos aquí
                );
                Curso curso = new Curso(
                        rs.getInt("curso_id"),
                        rs.getString("curso_nombre"),
                        null // profesor no lo pedimos aquí
                );
                Inscripcion i = new Inscripcion(est, curso, rs.getString("estado"));
                i.setId(rs.getLong("id"));
                lista.add(i);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
