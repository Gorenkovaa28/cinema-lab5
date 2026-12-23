package cinema.service;

import cinema.model.Movie;
import cinema.model.Session;
import cinema.model.Ticket;
import cinema.repository.TicketRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TicketStorageFailureTest {
    @Test
    void shouldPropagateStorageFailure() {
        RuntimeException failure = new RuntimeException("Storage unavailable (test scenario)");
        TicketRepository repository = new TicketRepository() {
            @Override
            public boolean existsBySessionIdAndSeatNumber(String sessionId, int seatNumber) {
                return false;
            }
            @Override
            public void save(Ticket ticket) {
                throw failure;
            }
            @Override
            public List<Ticket> findAll() {
                return List.of();
            }
        };
        TicketService service = new TicketService(repository);
        Session session = new Session("S-error", new Movie("M-error", "Test", 90),
                LocalDateTime.of(2026, 12, 25, 18, 0), 30);
        RuntimeException actual = assertThrows(RuntimeException.class,
                () -> service.purchaseTicket(session, 1));
        assertSame(failure, actual);
    }
}
