package th.ac.cdti.rottenpotatoes.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import th.ac.cdti.rottenpotatoes.domain.Movie;
import th.ac.cdti.rottenpotatoes.domain.Rating;
import th.ac.cdti.rottenpotatoes.persistence.InMemoryMovieRepository;

/** The three orders of the movie list, over the seeded movies plus three awkward ones. */
class MovieServiceSortTest {

  private final MovieService service = new MovieService(new InMemoryMovieRepository());

  @BeforeEach
  void addAwkwardMovies() {
    service.add(new Movie("Casablanca", null, "", LocalDate.of(1942, 11, 26)));
    service.add(new Movie("alien", Rating.R, "", LocalDate.of(1979, 5, 25)));
    service.add(new Movie("Showgirls", Rating.NC17, "", LocalDate.of(1995, 9, 22)));
  }

  @Test
  void titleOrderIgnoresCase() {
    assertThat(titles(MovieSort.TITLE)).containsExactly(
        "Aladdin", "alien", "Casablanca", "Showgirls", "The Help", "The Terminator");
  }

  @Test
  void ratingOrderGoesFromMildToStrictThenByTitleWithUnratedLast() {
    assertThat(titles(MovieSort.RATING)).containsExactly(
        "Aladdin", "The Help", "alien", "The Terminator", "Showgirls", "Casablanca");
  }

  @Test
  void newestOrderStartsWithTheLatestRelease() {
    assertThat(titles(MovieSort.NEWEST)).containsExactly(
        "The Help", "Showgirls", "Aladdin", "The Terminator", "alien", "Casablanca");
  }

  private List<String> titles(MovieSort sort) {
    return service.sortedBy(sort).stream().map(stored -> stored.movie().title()).toList();
  }
}
