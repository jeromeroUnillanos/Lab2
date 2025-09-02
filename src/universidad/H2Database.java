package universidad;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class H2Database {
    private static final String URL = "jdbc:h2:file:C:/ruta-completa/data/universidadDB";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    static {
        try {
            inicializar();
            insertarDatosIniciales();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static void inicializar() throws SQLException {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // Crear tabla Profesor
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS Profesor (
                    id INT PRIMARY KEY,
                    nombre VARCHAR(100),
                    email VARCHAR(100)
                )
            """);

            // Crear tabla Estudiante
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS Estudiante (
                    id INT PRIMARY KEY,
                    nombre VARCHAR(100),
                    email VARCHAR(100)
                )
            """);

            // Crear tabla Curso
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS Curso (
                    id INT PRIMARY KEY,
                    nombre VARCHAR(100),
                    profesor_id INT,
                    FOREIGN KEY (profesor_id) REFERENCES Profesor(id)
                )
            """);

            // Crear tabla Inscripciones
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS Inscripciones (
                    id IDENTITY PRIMARY KEY,
                    estudiante_id INT,
                    curso_id INT,
                    estado VARCHAR(20),
                    FOREIGN KEY (estudiante_id) REFERENCES Estudiante(id),
                    FOREIGN KEY (curso_id) REFERENCES Curso(id)
                )
            """);
        }
    }

    private static void insertarDatosIniciales() throws SQLException {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // Profesores
            stmt.executeUpdate("""
                MERGE INTO Profesor (id, nombre, email) KEY(id) VALUES
                (1, 'Ana Gómez', 'ana@uni.edu'),
                (2, 'Luis Martínez', 'luis@uni.edu')
            """);

            // Estudiantes
            stmt.executeUpdate("""
                MERGE INTO Estudiante (id, nombre, email) KEY(id) VALUES
                (1, 'Carlos López', 'carlos@uni.edu'),
                (2, 'María Torres', 'maria@uni.edu'),
                (3, 'Jorge Ramírez', 'jorge@uni.edu')
            """);

            // Cursos
            stmt.executeUpdate("""
                MERGE INTO Curso (id, nombre, profesor_id) KEY(id) VALUES
                (101, 'Optimización', 1),
                (102, 'Programación', 1),
                (103, 'Bases de Datos', 2)
            """);
        }catch (SQLException e) {
        e.printStackTrace();
    }
    }
}
