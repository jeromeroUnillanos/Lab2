package universidad.modelo;

public class Profesor extends Persona {
    public Profesor(int id, String nombre, String email) {super(id, nombre, email);}
    @Override public String toString() { return "Profesor: " + getNombre(); }
}
