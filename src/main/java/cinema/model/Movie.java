package cinema.model;

import java.util.Objects;

/** Информация о фильме. */
public class Movie {
    private final String id;
    private final String title;
    private final int durationMinutes;

    public Movie(String id, String title, int durationMinutes) {
        this.id = Objects.requireNonNull(id, "id не должен быть null");
        this.title = Objects.requireNonNull(title, "Название не должно быть null");
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Продолжительность должна быть положительной");
        }
        this.durationMinutes = durationMinutes;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public int getDurationMinutes() { return durationMinutes; }
}
