package universidad.servicio;

import universidad.modelo.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursosInscritos implements Servicios<Inscripcion> {

    private Connection connection;

    public CursosInscritos(Connection connection) {
        this.connection = connection;
    }

    // Guardar inscripción en BD
    public Inscripcion inscribirCurso(Inscripcion inscripcion) {
        String sql = "INSERT INTO inscripciones (id, estudiante, curso, estado) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, inscripcion.getId());
            stmt.setString(2, inscripcion.getEstudiante().getNombre());
            stmt.setString(3, inscripcion.getCurso().getNombre());
            stmt.setString(4, inscripcion.getEstado());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return inscripcion;
    }

    public void actualizar(Inscripcion inscripcion) {
        String sql = "UPDATE inscripciones SET estado=? WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, inscripcion.getEstado());
            stmt.setLong(2, inscripcion.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // === Métodos de la interfaz Servicios<Inscripcion> ===

    @Override
    public void guardarInformacion(Inscripcion obj) {
        inscribirCurso(obj);
    }

    @Override
    public List<Inscripcion> cargarDatos() {
        List<Inscripcion> lista = new ArrayList<>();
        String sql = "SELECT * FROM inscripciones";
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Estudiante est = new Estudiante(0, rs.getString("estudiante"), "");
                Curso cur = new Curso(0, rs.getString("curso"), null);
                Inscripcion ins = new Inscripcion(est, cur, rs.getString("estado"));
                ins.setId(rs.getLong("id"));
                lista.add(ins);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public Inscripcion imprimirPosicion(int index) {
        List<Inscripcion> lista = cargarDatos();
        if (index >= 0 && index < lista.size()) {
            Inscripcion ins = lista.get(index);
            System.out.println(ins);
            return ins;
        }
        return null;
    }

    @Override
    public List<Inscripcion> imprimirListado() {
        List<Inscripcion> lista = cargarDatos();
        lista.forEach(System.out::println);
        return lista;
    }

    @Override
    public int cantidadActual() {
        String sql = "SELECT COUNT(*) AS total FROM inscripciones";
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getInt("total");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
