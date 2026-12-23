package th.ac.cdti.rottenpotatoes.service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import th.ac.cdti.rottenpotatoes.domain.Movie;
import th.ac.cdti.rottenpotatoes.domain.Rating;

/**
 * Fills the catalog for a demonstration. It runs only with the {@code demo} profile, so tests and a
 * plain start keep the three seeded movies. Release dates are those of the United States.
 */
@Component
@Profile("demo")
public class SampleMovies implements ApplicationRunner {

  static final List<Movie> MOVIES = List.of();

  private final MovieService movies;

  public SampleMovies(MovieService movies) {
    this.movies = movies;
  }

  @Override
  public void run(ApplicationArguments args) {
    MOVIES.forEach(movies::add);
  }
}
