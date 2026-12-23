package cinema.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MovieTest {

    @Test
    void shouldCreateMovieWithCorrectTitleAndDuration() {
        Movie movie = new Movie("M-2", "Дюна", 155);

        assertEquals("M-2", movie.getId());
        assertEquals("Дюна", movie.getTitle());
        assertEquals(155, movie.getDurationMinutes());
    }

    @Test
    void shouldRejectMovieWithZeroOrNegativeDuration() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Movie("M-3", "Некорректный фильм", 0)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Movie("M-4", "Некорректный фильм", -10))
        );
    }
    @Test
    void shouldRejectMovieWithoutTitle() {
        assertThrows(
                NullPointerException.class,
                () -> new Movie("M-5", null, 120)
        );
    }
}
