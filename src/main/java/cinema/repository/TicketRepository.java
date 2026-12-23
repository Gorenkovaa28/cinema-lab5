package cinema.repository;

import cinema.model.Ticket;
import java.util.List;

/** Абстракция хранилища билетов. */
public interface TicketRepository {
    boolean existsBySessionIdAndSeatNumber(String sessionId, int seatNumber);
    void save(Ticket ticket);
    List<Ticket> findAll();
}
