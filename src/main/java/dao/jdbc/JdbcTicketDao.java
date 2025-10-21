package dao.jdbc;
import dao.TicketDao;
import model.Ticket;
import config.DB;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.Optional;

public class JdbcTicketDao implements TicketDao {

    @Override
    public Ticket create(Ticket t) throws Exception {
        String sql = "INSERT INTO tickets (placa, tipo_vehiculo, fecha_hora_ingreso, operador_ingreso_id, codigo_qr, estado) VALUES (?, ?, ?, ?, ?, ?) RETURNING id";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, t.getPlaca());
            ps.setString(2, t.getTipoVehiculo());
            ps.setTimestamp(3, Timestamp.valueOf(t.getFechaHoraIngreso()));
            if (t.getOperadorIngresoId() == null) ps.setNull(4, Types.INTEGER);
            else ps.setInt(4, t.getOperadorIngresoId());
            ps.setString(5, t.getCodigoQr());
            ps.setString(6, t.getEstado());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) t.setId(rs.getInt(1));
            }
        }
        return t;
    }

    @Override
    public Optional<Ticket> findOpenByPlaca(String placa) throws Exception {
        String sql = "SELECT id, placa, tipo_vehiculo, fecha_hora_ingreso, fecha_hora_salida, operador_ingreso_id, operador_salida_id, codigo_qr, estado FROM tickets WHERE placa = ? AND estado = 'Abierto'";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, placa);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Ticket t = new Ticket();
                    t.setId(rs.getInt("id"));
                    t.setPlaca(rs.getString("placa"));
                    t.setTipoVehiculo(rs.getString("tipo_vehiculo"));
                    Timestamp tin = rs.getTimestamp("fecha_hora_ingreso");
                    if (tin != null) t.setFechaHoraIngreso(tin.toLocalDateTime());
                    Timestamp tout = rs.getTimestamp("fecha_hora_salida");
                    if (tout != null) t.setFechaHoraSalida(tout.toLocalDateTime());
                    int opIn = rs.getInt("operador_ingreso_id");
                    if (!rs.wasNull()) t.setOperadorIngresoId(opIn);
                    int opOut = rs.getInt("operador_salida_id");
                    if (!rs.wasNull()) t.setOperadorSalidaId(opOut);
                    t.setCodigoQr(rs.getString("codigo_qr"));
                    t.setEstado(rs.getString("estado"));
                    return Optional.of(t);
                }
                return Optional.empty();
            }
        }
    }

    @Override
    public Ticket updateOnExit(Ticket t) throws Exception {
        String sql = "UPDATE tickets SET fecha_hora_salida = ?, operador_salida_id = ?, estado = ? WHERE id = ?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setTimestamp(1, Timestamp.valueOf(t.getFechaHoraSalida()));
            if (t.getOperadorSalidaId() == null) ps.setNull(2, Types.INTEGER);
            else ps.setInt(2, t.getOperadorSalidaId());
            ps.setString(3, t.getEstado());
            ps.setInt(4, t.getId());
            ps.executeUpdate();
            System.out.println("ya hecho close");
        }
        return t;
    }
}
