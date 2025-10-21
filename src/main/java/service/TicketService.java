package service;
import dao.TarifaDao;
import dao.TicketDao;
import dao.OperadorDao;
import dao.jdbc.JdbcPagoDao;
import dao.jdbc.JdbcTarifaDao;
import dao.jdbc.JdbcTicketDao;
import dao.jdbc.JdbcOperadorDao;
import model.Pago;
import model.Tarifa;
import model.Ticket;
import model.Operador;
import util.TicketPrinter;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.sql.*;
import config.DB;
import java.util.Optional;
import java.util.UUID;

public class TicketService {
    private final TicketDao ticketDao = new JdbcTicketDao();
    private final OperadorDao operadorDao = new JdbcOperadorDao();
    private final TarifaDao tarifaDao = new JdbcTarifaDao();
    private final JdbcPagoDao pagoDao = new JdbcPagoDao();

    public Ticket createTicket(String placa, Operador usuarioOperador) throws Exception {
        Operador op = operadorDao.findByUsuario(usuarioOperador.getUsuario());
        Integer operadorId = op == null ? null : op.getId();

        Optional<Ticket> existing = ticketDao.findOpenByPlaca(placa);
        if (existing.isPresent()) throw new IllegalStateException("Ya existe un ticket abierto para esa placa.");

        boolean hasMensual = false;
        String tipo = "Invitado";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT 1 FROM mensualidades m WHERE m.placa = ? AND m.activa = TRUE AND m.fecha_inicio <= CURRENT_DATE AND m.fecha_fin >= CURRENT_DATE LIMIT 1"
             )) {
            ps.setString(1, placa);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    hasMensual = true;
                    tipo = "Mensualidad";
                }
            }
        }

        Ticket t = new Ticket();
        t.setPlaca(placa);
        t.setTipoVehiculo(tipo);
        t.setFechaHoraIngreso(LocalDateTime.now());
        t.setOperadorIngresoId(operadorId);
        String codigo = String.format("TICKET:%s|PLATE:%s|DATE:%d", UUID.randomUUID().toString().substring(0,8).toUpperCase(), placa, System.currentTimeMillis()/1000);
        t.setCodigoQr(codigo);
        t.setEstado("Abierto");
        t.setNameOperadorIngreso(op.getNombre());

        ticketDao.create(t);

        try {
            TicketPrinter.printTurn(t);
        } catch (Exception e) {
            System.err.println("Warning: printing failed: " + e.getMessage());
        }

        return t;
    }

    public Ticket closeTicketByPlaca(String placa, Operador usuarioOperador) throws Exception {
        Optional<Ticket> opt = ticketDao.findOpenByPlaca(placa);
        if (opt.isEmpty()) throw new IllegalStateException("No hay ticket abierto para esa placa.");
        Ticket t = opt.get();

        Operador op = operadorDao.findByUsuario(usuarioOperador.getUsuario());
        if (op != null) t.setOperadorSalidaId(op.getId());
        t.setFechaHoraSalida(LocalDateTime.now());

        if ("Mensualidad".equalsIgnoreCase(t.getTipoVehiculo())) {
            t.setEstado("Cerrado/Mensualidad");
            t.setTotal(0.00F);
            t.setEstado("Cerrado");
        } else {

            t.setTotal(calcularMontoTotal(t));
            t.setEstado("Cerrado");
        }
        ticketDao.updateOnExit(t);
        return t;
    }

    public Pago metodoPagoService(String metodo , Ticket ticket, Operador operador) throws Exception {

        Operador op = operadorDao.findByUsuario(operador.getUsuario());
        Pago pago = new Pago();
        pago.setTicketId(ticket.getId());
        pago.setMontoCobrado(ticket.getTotal());
        pago.setMetodoPago(metodo);
        pago.setFechaHoraPago(LocalDateTime.now());

        Tarifa tarifaActiva = tarifaDao.obtenerTarifaActiva();
        int minutos = Math.toIntExact(Duration.between(ticket.getFechaHoraIngreso(), ticket.getFechaHoraSalida()).toMinutes());

        pago.setOperadorId(operador.getId());
        pago.setTiempoEstadiaMinutos(minutos);
        pago.setTarifaAplicadaId(tarifaActiva.getId());

        return pagoDao.insertar(pago);
    }


    public float calcularMontoTotal(Ticket ticket) throws Exception {
        // 🔹 Validar que tenga hora de salida
        if (ticket.getFechaHoraSalida() == null) {
            throw new Exception("El ticket aún no tiene hora de salida registrada.");
        }

        // 🔹 Obtener la tarifa activa (puedes reemplazar esta función con tu consulta real)
        Tarifa tarifaActiva = tarifaDao.obtenerTarifaActiva(); // Ejemplo: 2000 por hora

        // 🔹 Calcular duración en minutos
        long minutos = Duration.between(
                ticket.getFechaHoraIngreso(),
                ticket.getFechaHoraSalida()
        ).toMinutes();

        // 🔹 Si son 30 minutos o menos → gratis
        if (minutos <= tarifaActiva.getTiempoGraciaMinutos()) {
            return 0.0f;
        }

        // 🔹 Si pasa de 30 minutos, se cobra por horas completas (redondeo hacia arriba)
        long horas = (long) Math.ceil(minutos / 60.0);

        // 🔹 Calcular total
        float total = tarifaActiva.getValorBaseHora() * horas;

        return total;
    }
}
