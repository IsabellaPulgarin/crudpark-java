package dao.jdbc;

import config.DB;
import dao.TarifaDao;
import model.Tarifa;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class JdbcTarifaDao implements TarifaDao {

    @Override
    public List<Tarifa> getAllTarifas() throws SQLException {
        List<Tarifa> list = new ArrayList<>();
        String sql = """
            SELECT id, nombre, valor_base_hora, valor_adicional_fraccion,
                   tope_diario, tiempo_gracia_minutos, activa, fecha_creacion
            FROM tarifas
            WHERE activa = TRUE
            ORDER BY id;
        """;

        try (Connection conn = DB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Tarifa t = new Tarifa(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getFloat("valor_base_hora"),
                        rs.getDouble("valor_adicional_fraccion"),
                        rs.getObject("tope_diario") != null ? rs.getDouble("tope_diario") : null,
                        rs.getInt("tiempo_gracia_minutos"),
                        rs.getBoolean("activa"),
                        rs.getTimestamp("fecha_creacion").toLocalDateTime()
                );
                list.add(t);
            }
        }
        return list;
    }

    @Override
    public Tarifa obtenerTarifaActiva() throws SQLException {

        String sql = "SELECT * FROM tarifas WHERE activa = 'TRUE' LIMIT 1";

        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                Tarifa tarifa = new Tarifa();
                tarifa.setId(rs.getInt("id"));
                tarifa.setNombre(rs.getString("nombre"));
                tarifa.setValorBaseHora(rs.getFloat("valor_base_hora"));
                tarifa.setTopeDiario(rs.getDouble("tope_diario"));
                tarifa.setTiempoGraciaMinutos(rs.getInt("tiempo_gracia_minutos"));
                tarifa.setValorAdicionalFraccion(rs.getDouble("valor_adicional_fraccion"));
                tarifa.setActiva(rs.getBoolean("activa"));
                return tarifa;
            } else {
                throw new SQLException("No hay ninguna tarifa activa en la base de datos.");
            }
        }
    }
}

