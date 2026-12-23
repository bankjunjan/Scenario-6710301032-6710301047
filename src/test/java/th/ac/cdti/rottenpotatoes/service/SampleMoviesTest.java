package th.ac.cdti.rottenpotatoes.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import th.ac.cdti.rottenpotatoes.domain.MovieCatalog;
import th.ac.cdti.rottenpotatoes.domain.Rating;
import th.ac.cdti.rottenpotatoes.persistence.InMemoryMovieRepository;
import th.ac.cdti.rottenpotatoes.persistence.StoredMovie;

/** The demonstration movies, added after the three seeded ones. */
class SampleMoviesTest {

  private final MovieService service = new MovieService(new InMemoryMovieRepository());

  @BeforeEach
  void addTheSamples() {
    new SampleMovies(service).run(null);
  }

  @Test
  void everyRatingHasAtLeastOneMovie() {
    assertThat(service.all()).extracting(stored -> stored.movie().rating())
        .contains(Rating.values());
  }

  @Test
  void noTitleRepeatsASeededOrAnotherSampleMovie() {
    assertThat(service.all()).hasSizeGreaterThan(20);
    assertThatCode(() -> new MovieCatalog(service.all().stream().map(StoredMovie::movie).toList()))
        .doesNotThrowAnyException();
  }
}
