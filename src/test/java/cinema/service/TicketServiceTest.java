package cinema.service;

import cinema.model.Movie;
import cinema.model.Session;
import cinema.repository.InMemoryTicketRepository;
import cinema.repository.TicketRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TicketServiceTest {
    private TicketRepository repository;
    private TicketService service;
    private Session session;

    @BeforeEach
    void setUp() {
        repository = new InMemoryTicketRepository();
        service = new TicketService(repository);
        Movie movie = new Movie("M-1", "Интерстеллар", 169);
        session = new Session("S-1", movie, LocalDateTime.of(2026, 12, 1, 18, 30), 30);
    }

    @Test
    void shouldPurchaseTicketForAvailableSeat() {
        var ticket = service.purchaseTicket(session, 10);
        assertNotNull(ticket);
        assertEquals("S-1", ticket.getSessionId());
        assertEquals(10, ticket.getSeatNumber());
        assertEquals(1, repository.findAll().size());
    }

    @Test
    void shouldRejectPurchaseForOccupiedSeat() {
        service.purchaseTicket(session, 10);
        assertThrows(IllegalStateException.class, () -> service.purchaseTicket(session, 10));
        assertEquals(1, repository.findAll().size());
    }

    @Test
    void sameSeatCanBePurchasedForAnotherSession() {
        service.purchaseTicket(session, 10);
        Session anotherSession = new Session("S-2", session.getMovie(),
                session.getStartTime().plusHours(2), 30);
        var secondTicket = service.purchaseTicket(anotherSession, 10);
        assertEquals("S-2", secondTicket.getSessionId());
        assertEquals(2, repository.findAll().size());
    }

    @Test
    void shouldRejectSeatOutsideSessionRange() {
        assertThrows(IllegalArgumentException.class, () -> service.purchaseTicket(session, 31));
        assertTrue(repository.findAll().isEmpty());
    }
}
