package service;

import dao.TarifaDao;
import dao.jdbc.JdbcTarifaDao;
import model.Tarifa;
import java.sql.SQLException;
import java.util.List;

public class TarifaService {

    private final TarifaDao tarifaDao = new JdbcTarifaDao();


    public List<Tarifa> listarTarifasActivas() throws SQLException {
        return tarifaDao.getAllTarifas();
    }
}
