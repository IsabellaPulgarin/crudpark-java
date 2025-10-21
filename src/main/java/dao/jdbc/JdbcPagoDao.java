package dao.jdbc;



import model.Pago;
import config.DB;

import java.sql.*;

public class JdbcPagoDao {

    public Pago insertar(Pago p) throws SQLException {
        String sql = """
            INSERT INTO pagos (ticket_id, monto_cobrado, metodo_pago, tiempo_estadia_minutos, 
             tarifa_aplicada_id, fecha_hora_pago, operador_id)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            RETURNING id
        """;

        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, p.getTicketId());
            ps.setFloat(2, p.getMontoCobrado());
            ps.setString(3, p.getMetodoPago());
            ps.setInt(4, p.getTiempoEstadiaMinutos());

            if (p.getTarifaAplicadaId() == null) ps.setNull(5, Types.INTEGER);
            else ps.setInt(5, p.getTarifaAplicadaId());

            ps.setTimestamp(6, Timestamp.valueOf(p.getFechaHoraPago()));
            ps.setInt(7, p.getOperadorId());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) p.setId(rs.getInt("id"));
            }
        }
        return p;
    }

    public Pago buscarPorTicket(int ticketId) throws SQLException {
        String sql = """
            SELECT id, ticket_id, monto_cobrado, metodo_pago, tiempo_estadia_minutos, 
                   tarifa_aplicada_id, fecha_hora_pago, operador_id
            FROM pagos
            WHERE ticket_id = ?
        """;

        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, ticketId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Pago p = new Pago();
                    p.setId(rs.getInt("id"));
                    p.setTicketId(rs.getInt("ticket_id"));
                    p.setMontoCobrado(rs.getFloat("monto_cobrado"));
                    p.setMetodoPago(rs.getString("metodo_pago"));
                    p.setTiempoEstadiaMinutos(rs.getInt("tiempo_estadia_minutos"));
                    int tarifaId = rs.getInt("tarifa_aplicada_id");
                    if (!rs.wasNull()) p.setTarifaAplicadaId(tarifaId);
                    p.setFechaHoraPago(rs.getTimestamp("fecha_hora_pago").toLocalDateTime());
                    p.setOperadorId(rs.getInt("operador_id"));
                    return p;
                }
            }
        }
        return null;
    }
}

