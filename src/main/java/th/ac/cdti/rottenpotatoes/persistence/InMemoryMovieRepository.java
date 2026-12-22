package th.ac.cdti.rottenpotatoes.persistence;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;
import th.ac.cdti.rottenpotatoes.domain.Movie;
import th.ac.cdti.rottenpotatoes.domain.Rating;

/** Keeps the movies in a map for the lifetime of the process, seeded with three titles. */
@Repository
public class InMemoryMovieRepository implements MovieRepository {

  private final Map<Long, Movie> movies = new ConcurrentSkipListMap<>();
  private final AtomicLong nextId = new AtomicLong(1);

  /** Seeds the three movies the lecture examples use, with ids 1, 2 and 3. */
  public InMemoryMovieRepository() {
    save(new Movie("Aladdin", Rating.G, "A street urchin finds a magic lamp.",
        LocalDate.of(1992, 11, 25)));
    save(new Movie("The Terminator", Rating.R, "A cyborg assassin is sent back in time.",
        LocalDate.of(1984, 10, 26)));
    save(new Movie("The Help", Rating.PG13, "Three women in 1960s Mississippi.",
        LocalDate.of(2011, 8, 10)));
  }

  @Override
  public List<StoredMovie> findAll() {
    return movies.entrySet().stream()
        .map(entry -> new StoredMovie(entry.getKey(), entry.getValue()))
        .toList();
  }

  @Override
  public Optional<StoredMovie> findById(long id) {
    return Optional.ofNullable(movies.get(id)).map(movie -> new StoredMovie(id, movie));
  }

  @Override
  public StoredMovie save(Movie movie) {
    long id = nextId.getAndIncrement();
    movies.put(id, movie);
    return new StoredMovie(id, movie);
  }

  @Override
  public Optional<StoredMovie> update(long id, Movie movie) {
    return Optional.ofNullable(movies.replace(id, movie)).map(old -> new StoredMovie(id, movie));
  }

  @Override
  public boolean deleteById(long id) {
    return movies.remove(id) != null;
  }
}
