package universidad.modelo;

public class Estudiante extends Persona {
    public Estudiante(int id, String nombre, String email) {super(id, nombre, email);}
    @Override public String toString() {return "Estudiante: " + getNombre();}
}
