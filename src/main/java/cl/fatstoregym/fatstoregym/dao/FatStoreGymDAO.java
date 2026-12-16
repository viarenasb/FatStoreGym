package cl.fatstoregym.fatstoregym.dao;

import cl.fatstoregym.fatstoregym.model.Suscripcion;
import java.util.List;

public interface FatStoreGymDAO {
    List<Suscripcion> obtenerSuscripciones();

    boolean guardar(Suscripcion suscripcion);

    boolean eliminar(Suscripcion suscripcion);
}
