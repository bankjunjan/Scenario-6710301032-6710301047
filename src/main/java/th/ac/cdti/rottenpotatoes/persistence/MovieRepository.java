package th.ac.cdti.rottenpotatoes.persistence;

import java.util.List;
import java.util.Optional;
import th.ac.cdti.rottenpotatoes.domain.Movie;

/**
 * What the service layer needs from storage, and nothing about how it is stored.
 * L5 implements it in memory; L6 replaces the implementation with JPA behind the same interface.
 */
public interface MovieRepository {

  /** Every stored movie in insertion order. */
  List<StoredMovie> findAll();

  /** The movie with this id, if there is one. */
  Optional<StoredMovie> findById(long id);

  /** Stores a new movie and returns it with the id it was given. */
  StoredMovie save(Movie movie);

  /** Replaces the movie with this id; empty when no movie has the id. */
  Optional<StoredMovie> update(long id, Movie movie);

  /** Removes the movie with this id; false when no movie had the id. */
  boolean deleteById(long id);
}
