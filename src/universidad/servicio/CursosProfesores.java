package universidad.servicio;

import universidad.modelo.CursoProfesor;
import java.util.ArrayList;
import java.util.List;

public class CursosProfesores implements Servicios {
    private List<CursoProfesor> listado;

    public CursosProfesores() {
        this.listado = new ArrayList<>();
    }

    public void inscribir(CursoProfesor cursoProfesor) {
        listado.add(cursoProfesor);
    }

    @Override
    public void guardarInformacion(Object o) {
        if (o instanceof CursoProfesor cp) {
            System.out.println("Guardando info: " + cp);
        }
    }

    @Override
    public List<CursoProfesor> cargarDatos() {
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
                      .map(CursoProfesor::toString)
                      .toList();
    }
}
