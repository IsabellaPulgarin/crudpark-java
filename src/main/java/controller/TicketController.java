package controller;
import model.Operador;
import model.Pago;
import model.Ticket;
import service.TicketService;

public class TicketController {
    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = service;
    }

    public Ticket createTicket(String placa, Operador usuarioOperador) {
        try {
            return service.createTicket(placa, usuarioOperador);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Pago metodoPago(String metodo , Ticket ticket, Operador operador) throws Exception {

        return service.metodoPagoService(metodo , ticket, operador);

    }

    public Ticket closeTicket(String placa, Operador usuarioOperador) {
        try {
            System.out.println("Controller...");
            return service.closeTicketByPlaca(placa, usuarioOperador);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
