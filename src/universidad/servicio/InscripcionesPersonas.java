package universidad.servicio;

import universidad.modelo.Persona;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class InscripcionesPersonas implements Servicios {
    private List<Persona> listado;

    public InscripcionesPersonas() {
        this.listado = new ArrayList<>();
    }

    public void inscribir(Persona persona) {
        listado.add(persona);
    }

    public void eliminar(Persona persona) {
        listado.remove(persona);
    }

    public void actualizar(Persona persona) {
        for (int i = 0; i < listado.size(); i++) {
            if (listado.get(i).getId() == persona.getId()) { // si ID es int
                listado.set(i, persona);
                break;
            }
        }
    }

    @Override
    public void guardarInformacion(Object o) {
        if (o instanceof Persona persona) {
            System.out.println("Guardando información de: " + persona.getNombre()); 
            // 👆 aquí uso getNombre() porque no tienes getApellido()
        }
    }

    @Override
    public List<Persona> cargarDatos() {
        return listado;
    }

    @Override
    public String imprimirPosicion(int posicion) {
        return listado.get(posicion).toString();
    }

    @Override
    public int cantidadActual() {
        return listado.size();
    }

    @Override
    public List<String> imprimirListado() {
        return listado.stream()
                      .map(Persona::getNombre) // 👈 uso el nombre solamente
                      .collect(Collectors.toList()); // 👈 compatible con Java 8
    }
}
