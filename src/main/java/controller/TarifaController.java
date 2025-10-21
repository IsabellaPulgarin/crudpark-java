package controller;

import model.Tarifa;
import service.TarifaService;
import java.sql.SQLException;
import java.util.List;

public class TarifaController {
    private final TarifaService tarifaService;

    public TarifaController() {
        this.tarifaService = new TarifaService();
    }

    public List<Tarifa> obtenerTarifasActivas() throws SQLException {
        return tarifaService.listarTarifasActivas();
    }
}
