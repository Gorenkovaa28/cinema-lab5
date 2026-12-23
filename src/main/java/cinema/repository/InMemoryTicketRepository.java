package cinema.repository;

import cinema.model.Ticket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/** Хранилище билетов в памяти процесса. */
public class InMemoryTicketRepository implements TicketRepository {
    private final ConcurrentMap<String, Ticket> tickets = new ConcurrentHashMap<>();

    private String key(String sessionId, int seatNumber) {
        return sessionId + "::" + seatNumber;
    }

    @Override
    public boolean existsBySessionIdAndSeatNumber(String sessionId, int seatNumber) {
        return tickets.containsKey(key(sessionId, seatNumber));
    }

    @Override
    public void save(Ticket ticket) {
        String key = key(ticket.getSessionId(), ticket.getSeatNumber());
        Ticket previous = tickets.putIfAbsent(key, ticket);
        if (previous != null) {
            throw new IllegalStateException("Это место на данном сеансе уже занято");
        }
    }

    @Override
    public List<Ticket> findAll() {
        return new ArrayList<>(tickets.values());
    }
}
