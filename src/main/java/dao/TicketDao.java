package dao;
import model.Ticket;
import java.util.Optional;

public interface TicketDao {
    Ticket create(Ticket t) throws Exception;
    Optional<Ticket> findOpenByPlaca(String placa) throws Exception;
    Ticket updateOnExit(Ticket t) throws Exception;
}
