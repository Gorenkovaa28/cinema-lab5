package cinema.model;

import java.time.LocalDateTime;
import java.util.Objects;

/** Киносеанс конкретного фильма. */
public class Session {
    private final String id;
    private final Movie movie;
    private final LocalDateTime startTime;
    private final int seatCount;

    public Session(String id, Movie movie, LocalDateTime startTime, int seatCount) {
        this.id = Objects.requireNonNull(id, "id не должен быть null");
        this.movie = Objects.requireNonNull(movie, "Фильм не должен быть null");
        this.startTime = Objects.requireNonNull(startTime, "Время начала не должно быть null");
        if (seatCount <= 0) {
            throw new IllegalArgumentException("Количество мест должно быть положительным");
        }
        this.seatCount = seatCount;
    }

    public String getId() { return id; }
    public Movie getMovie() { return movie; }
    public LocalDateTime getStartTime() { return startTime; }
    public int getSeatCount() { return seatCount; }
}
