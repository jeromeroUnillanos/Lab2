package universidad.modelo;

public class Curso {
    private final int id;
    private final String nombre;
    private final Profesor profesor;

    public Curso(int id, String nombre, Profesor profesor) {this.id = id; this.nombre = nombre; this.profesor = profesor;}
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public Profesor getProfesor() { return profesor; }
    @Override public String toString() {return "Curso: " + nombre + " - " + (profesor != null ? profesor.getNombre() : "Sin profesor");}
}
