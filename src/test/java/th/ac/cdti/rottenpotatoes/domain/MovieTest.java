package th.ac.cdti.rottenpotatoes.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.catchThrowable;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class MovieTest {

  @Test
  void stripsSpacesAroundTheTitle() {
    Movie movie = new Movie("  Aladdin ", Rating.G, "", LocalDate.of(1992, 11, 25));
    assertThat(movie.title()).isEqualTo("Aladdin");
  }

  @Test
  void rejectsBlankTitle() {
    assertThatThrownBy(() -> new Movie(" ", Rating.G, "", LocalDate.of(1992, 11, 25)))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("title");
  }

  @Test
  void rejectsReleaseBefore1930() {
    assertThatThrownBy(() -> new Movie("Metropolis", Rating.G, "", LocalDate.of(1927, 1, 10)))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("1930");
  }

  @Test
  void acceptsReleaseOn1Jan1930() {
    Movie movie = new Movie("All Quiet on the Western Front", Rating.PG, "",
        LocalDate.of(1930, 1, 1));
    assertThat(movie.releaseDate()).isEqualTo(LocalDate.of(1930, 1, 1));
  }

  @Test
  void rejectsReleaseOn31Dec1929() {
    assertThatThrownBy(() -> new Movie("Blackmail", Rating.PG, "", LocalDate.of(1929, 12, 31)))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("1930");
  }

  @Test
  void ratingMayBeMissingBefore1Nov1968() {
    Movie movie = new Movie("Psycho", null, "", LocalDate.of(1968, 10, 31));
    assertThat(movie.rating()).isNull();
  }

  @Test
  void ratingIsRequiredFrom1Nov1968() {
    assertThatThrownBy(() -> new Movie("Bullitt", null, "", LocalDate.of(1968, 11, 1)))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("rating");
  }

  @Test
  void ordersByTitleIgnoringCase() {
    Movie a = new Movie("aladdin", Rating.G, "", LocalDate.of(1992, 11, 25));
    Movie b = new Movie("Beauty and the Beast", Rating.G, "", LocalDate.of(1991, 11, 22));
    assertThat(a).isLessThan(b);
  }

  @Test
  void nullDescriptionBecomesEmpty() {
    Movie movie = new Movie("Aladdin", Rating.G, null, LocalDate.of(1992, 11, 25));
    assertThat(movie.description()).isEmpty();
  }

  /** Release-year boundary of Movie as a table: the exception a release date causes, or null. */
  @ParameterizedTest(name = "released {0} -> {1}")
  @CsvSource(delimiter = '|', value = {
      "1929-12-31 | java.lang.IllegalArgumentException: release year must be 1930 or later",
      "1930-01-01 | null",
      "1930-12-31 | null"
  })
  void releaseYearBoundary(LocalDate releaseDate, String outcome) {
    Throwable thrown = catchThrowable(() -> new Movie("Boundary", Rating.G, "", releaseDate));
    assertThat(String.valueOf(thrown)).isEqualTo(outcome);
  }
}
