package cinema;

import cinema.model.Movie;
import cinema.model.Session;
import cinema.repository.InMemoryTicketRepository;
import cinema.repository.TicketRepository;
import cinema.service.TicketService;
import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Application {
        // AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA
    private static final Logger LOGGER = LoggerFactory.getLogger(Application.class);
    public static void main(String[] args) {
        TicketRepository repository = new InMemoryTicketRepository();
        TicketService ticketService = new TicketService(repository); // Constructor Injection

        Movie movie = new Movie("M-1", "Интерстеллар", 169);
        Session session = new Session("S-1", movie, LocalDateTime.now().plusDays(1), 30);

        LOGGER.info("Фильм: " + session.getMovie().getTitle());
        LOGGER.info("Время сеанса: " + session.getStartTime());
        LOGGER.info("Покупка места 12...");
        LOGGER.info("Билет успешно куплен: " + ticketService.purchaseTicket(session, 12).getId());

        LOGGER.info("Повторная покупка места 12...");
        try {
            ticketService.purchaseTicket(session, 12);
        } catch (IllegalStateException exception) {
            LOGGER.info("Покупка отклонена: " + exception.getMessage());
        }
        LOGGER.info("Всего продано билетов: " + repository.findAll().size());
    }
}
