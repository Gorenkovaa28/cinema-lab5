package cinema.model;

import java.util.Objects;

/** Купленный билет на определённое место конкретного сеанса. */
public class Ticket {
    private final String id;
    private final String sessionId;
    private final int seatNumber;

    public Ticket(String id, String sessionId, int seatNumber) {
        this.id = Objects.requireNonNull(id, "id не должен быть null");
        this.sessionId = Objects.requireNonNull(sessionId, "sessionId не должен быть null");
        if (seatNumber <= 0) {
            throw new IllegalArgumentException("Номер места должен быть положительным");
        }
        this.seatNumber = seatNumber;
    }

    public String getId() { return id; }
    public String getSessionId() { return sessionId; }
    public int getSeatNumber() { return seatNumber; }
}
