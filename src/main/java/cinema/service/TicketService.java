package cinema.service;

import cinema.model.Session;
import cinema.model.Ticket;
import cinema.repository.TicketRepository;
import java.util.Objects;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Бизнес-логика покупки билетов. Репозиторий внедряется извне. */
public class TicketService {
    private static final Logger LOGGER = LoggerFactory.getLogger(TicketService.class);
    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = Objects.requireNonNull(ticketRepository,
                "Репозиторий билетов не должен быть null");
    }

    public Ticket purchaseTicket(Session session, int seatNumber) {
        Objects.requireNonNull(session, "Сеанс не должен быть null");
        if (seatNumber < 1 || seatNumber > session.getSeatCount()) {
            LOGGER.warn("Invalid seat requested: session={}, seat={}", session.getId(), seatNumber);
            throw new IllegalArgumentException(
                    "Место должно находиться в диапазоне от 1 до " + session.getSeatCount());
        }
        if (ticketRepository.existsBySessionIdAndSeatNumber(session.getId(), seatNumber)) {
            LOGGER.warn("Seat already occupied: session={}, seat={}", session.getId(), seatNumber);
            throw new IllegalStateException("Место " + seatNumber + " на сеанс уже занято");
        }

        Ticket ticket = new Ticket(UUID.randomUUID().toString(), session.getId(), seatNumber);
        // save также атомарно защищает от двойной покупки при одновременных запросах.
        try {
            ticketRepository.save(ticket);
        } catch (IllegalStateException exception) {
            LOGGER.warn("Seat was purchased concurrently: session={}, seat={}", session.getId(), seatNumber);
            throw exception;
        } catch (RuntimeException exception) {
            LOGGER.error("Ticket storage failed: session={}, seat={}", session.getId(), seatNumber, exception);
            throw exception;
        }
        LOGGER.info("Ticket purchased: session={}, seat={}, ticket={}",
                session.getId(), seatNumber, ticket.getId());
        return ticket;
    }
}
