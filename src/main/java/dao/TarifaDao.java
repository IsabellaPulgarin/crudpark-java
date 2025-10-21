package dao;

import model.Tarifa;

import java.sql.SQLException;
import java.util.List;

public interface TarifaDao {

    List<Tarifa> getAllTarifas() throws SQLException;
    Tarifa obtenerTarifaActiva() throws SQLException;
}
