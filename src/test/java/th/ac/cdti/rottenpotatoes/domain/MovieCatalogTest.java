package th.ac.cdti.rottenpotatoes.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

class MovieCatalogTest {

  private final MovieCatalog catalog = new MovieCatalog(List.of(
      new Movie("Aladdin", Rating.G, "", LocalDate.of(1992, 11, 25)),
      new Movie("The Terminator", Rating.R, "", LocalDate.of(1984, 10, 26)),
      new Movie("When Harry Met Sally", Rating.R, "", LocalDate.of(1989, 7, 21)),
      new Movie("The Help", Rating.PG13, "", LocalDate.of(2011, 8, 10)),
      new Movie("Chocolat", Rating.PG13, "", LocalDate.of(2000, 8, 5))));

  @Test
  void byRatingFiltersAndSortsByTitle() {
    assertThat(catalog.byRating(Rating.R)).extracting(Movie::title)
        .containsExactly("The Terminator", "When Harry Met Sally");
  }

  @Test
  void titlesSortedIgnoresCase() {
    assertThat(catalog.titlesSorted()).containsExactly("Aladdin", "Chocolat", "The Help",
        "The Terminator", "When Harry Met Sally");
  }

  @Test
  void newestFirstKeepsOnlyTheLimit() {
    assertThat(catalog.newestFirst(2)).extracting(Movie::title)
        .containsExactly("The Help", "Chocolat");
  }

  @Test
  void findByTitleIgnoresCase() {
    assertThat(catalog.findByTitle("aladdin")).isPresent().get()
        .extracting(Movie::rating).isEqualTo(Rating.G);
  }

  @Test
  void findByTitleIsEmptyWhenMissing() {
    assertThat(catalog.findByTitle("Nope")).isEmpty();
  }

  @Test
  void rejectsDuplicateTitlesIgnoringCase() {
    List<Movie> twice = List.of(
        new Movie("Aladdin", Rating.G, "", LocalDate.of(1992, 11, 25)),
        new Movie("ALADDIN", Rating.G, "", LocalDate.of(2019, 5, 24)));
    assertThatThrownBy(() -> new MovieCatalog(twice))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("duplicate title: ALADDIN");

    List<Movie> twiceAsFindByTitleSeesIt = List.of(
        new Movie("\u0130nception", Rating.PG13, "", LocalDate.of(2010, 7, 16)), // dotted capital I
        new Movie("inception", Rating.PG13, "", LocalDate.of(2010, 7, 16)));
    assertThatThrownBy(() -> new MovieCatalog(twiceAsFindByTitleSeesIt))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("duplicate title: inception");
  }

  @Test
  void findByRatingReturnsMoviesWithThatRating() {
    List<Movie> result = catalog.findByRating(Rating.R);

    assertThat(result).hasSize(2);
    assertThat(result)
        .extracting(Movie::title)
        .containsExactly("The Terminator", "When Harry Met Sally");
  }

  @Test
  void findByRatingResultIsUnmodifiable() {
    List<Movie> result = catalog.findByRating(Rating.R);
    Movie intruder = new Movie("Alien", Rating.R, "", LocalDate.of(1979, 5, 25));

    assertThatThrownBy(() -> result.add(intruder))
        .isInstanceOf(UnsupportedOperationException.class);
  }

  @Test
  void findByRatingRejectsNull() {
    assertThatThrownBy(() -> catalog.findByRating(null))
        .isInstanceOf(NullPointerException.class)
        .hasMessageContaining("rating");
  }

  @Test
  void findByRatingKeepsCatalogueOrder() {
    assertThat(catalog.findByRating(Rating.PG13))
        .extracting(Movie::title)
        .containsExactly("The Help", "Chocolat");
  }

  @Test
  void findByRatingIsEmptyWhenNoMovieHasTheRating() {
    assertThat(catalog.findByRating(Rating.NC17)).isEmpty();
  }
}
