package th.ac.cdti.rottenpotatoes.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import th.ac.cdti.rottenpotatoes.domain.Rating;
import th.ac.cdti.rottenpotatoes.persistence.InMemoryMovieRepository;

/** Search over the three seeded movies: Aladdin (G), The Terminator (R), The Help (PG-13). */
class MovieServiceSearchTest {

  private final MovieService service = new MovieService(new InMemoryMovieRepository());

  @Test
  void titleMatchIgnoresCaseAndOuterSpaces() {
    assertThat(titles(" THE ", null, null)).containsExactly("The Terminator", "The Help");
  }

  @Test
  void ratingAloneKeepsOnlyThatRating() {
    assertThat(titles(null, Rating.PG13, null)).containsExactly("The Help");
  }

  @Test
  void titleAndRatingMustBothMatch() {
    assertThat(titles("the", Rating.R, null)).containsExactly("The Terminator");
    assertThat(titles("the", Rating.G, null)).isEmpty();
  }

  @Test
  void matchesComeInTheChosenOrder() {
    assertThat(titles("the", null, MovieSort.TITLE)).containsExactly("The Help", "The Terminator");
  }

  @Test
  void blankQueryWithoutRatingMatchesEverything() {
    assertThat(titles("  ", null, null)).hasSize(3);
  }

  private List<String> titles(String query, Rating rating, MovieSort sort) {
    return service.search(query, rating, sort).stream()
        .map(stored -> stored.movie().title())
        .toList();
  }
}
