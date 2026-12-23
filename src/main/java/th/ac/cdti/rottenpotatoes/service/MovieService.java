package th.ac.cdti.rottenpotatoes.service;

import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;
import th.ac.cdti.rottenpotatoes.domain.Movie;
import th.ac.cdti.rottenpotatoes.persistence.MovieRepository;
import th.ac.cdti.rottenpotatoes.persistence.StoredMovie;

/** Use cases over the catalog. Controllers call this; it decides; the repository remembers. */
@Service
public class MovieService {

  private final MovieRepository movies;

  public MovieService(MovieRepository movies) {
    this.movies = movies;
  }

  /** Every movie, in the order they were added. */
  public List<StoredMovie> all() {
    return movies.findAll();
  }

  /** Every movie in the given order. */
  public List<StoredMovie> sortedBy(MovieSort sort) {
    Comparator<Movie> order = switch (sort) {
      case TITLE -> Comparator.naturalOrder();
      case RATING -> Comparator
          .comparing(Movie::rating, Comparator.nullsLast(Comparator.naturalOrder()))
          .thenComparing(Comparator.naturalOrder());
      case NEWEST -> Comparator.comparing(Movie::releaseDate).reversed();
    };
    return movies.findAll().stream()
        .sorted(Comparator.comparing(StoredMovie::movie, order))
        .toList();
  }

  /** The movie with this id, or {@link MovieNotFoundException}. */
  public StoredMovie get(long id) {
    return movies.findById(id).orElseThrow(() -> new MovieNotFoundException(id));
  }

  /** Adds a movie and returns it with its new id. */
  public StoredMovie add(Movie movie) {
    return movies.save(movie);
  }

  /** Replaces the movie with this id, or {@link MovieNotFoundException}. */
  public StoredMovie update(long id, Movie movie) {
    return movies.update(id, movie).orElseThrow(() -> new MovieNotFoundException(id));
  }

  /** Removes the movie with this id, or {@link MovieNotFoundException}. */
  public void delete(long id) {
    if (!movies.deleteById(id)) {
      throw new MovieNotFoundException(id);
    }
  }
}
