package universidad.modelo;

public class Inscripcion {
    private Long id;
    private final Estudiante estudiante;
    private final Curso curso;
    private String estado;

    public Inscripcion(Estudiante estudiante, Curso curso) {
        this(estudiante, curso, "ACTIVA");
    }
    public Inscripcion(Estudiante estudiante, Curso curso, String estado) {
        this.estudiante = estudiante;
        this.curso = curso;
        this.estado = estado;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Estudiante getEstudiante() { return estudiante; }
    public Curso getCurso() { return curso; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    @Override public String toString() {return "Inscripción: " + estudiante.getNombre() + " en " + curso.getNombre() + " [" + estado + "]" + (id != null ? " (id=" + id + ")" : "");}
}
