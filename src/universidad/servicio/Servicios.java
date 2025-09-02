package universidad.servicio;

import java.util.List;

public interface Servicios<T> {
    void guardarInformacion(T obj);
    List<T> cargarDatos();
    T imprimirPosicion(int index);
    List<T> imprimirListado();   // 👈 antes seguro era void
    int cantidadActual();
}
