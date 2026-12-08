package th.ac.cdti.rottenpotatoes.domain;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;

/**
 * Read-only view over a list of movies, with the queries the web pages will need.
 *
 * <p>Abstraction function: AF(movies) = the set of movies in the catalog, in the order given.
 *
 * <p>Rep invariant: movies is non-null, contains no null, and no two movies share a title when
 * compared ignoring case with {@link String#equalsIgnoreCase(String)} (so that
 * {@link #findByTitle(String)}, which compares the same way, has at most one answer).
 */
public final class MovieCatalog {

  private final List<Movie> movies;

  /**
   * Keeps an immutable copy, so later changes to the caller's list do not leak in.
   *
   * @param movies the movies to show
   * @throws NullPointerException if movies is null or contains null
   * @throws IllegalArgumentException if two movies share a title, ignoring case
   */
  public MovieCatalog(List<Movie> movies) {
    this.movies = List.copyOf(movies);
    checkRep();
  }

  /**
   * Asserts the rep invariant; called at the end of every constructor. It compares titles as
   * {@link #findByTitle(String)} does, character by character and independent of the locale.
   */
  private void checkRep() {
    Set<String> seen = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
    for (Movie movie : movies) {
      if (!seen.add(movie.title())) {
        throw new IllegalArgumentException("duplicate title: " + movie.title());
      }
    }
  }

  /**
   * Returns the movies with the given rating, sorted by title ignoring case.
   *
   * @see #findByRating(Rating)
   */
  public List<Movie> byRating(Rating rating) {
    return movies.stream()
        .filter(movie -> movie.rating() == rating)
        .sorted().toList();   // ใช้ compareTo ของ Movie
  }

  /** Returns every title, sorted ignoring case. */
  public List<String> titlesSorted() {
    return movies.stream().sorted().map(Movie::title).toList();
  }

  /** Returns at most limit movies, the newest release first. */
  public List<Movie> newestFirst(int limit) {
    return movies.stream()
        .sorted(Comparator.comparing(Movie::releaseDate).reversed())
        .limit(limit).toList();
  }

  /**
   * Returns the movies that have exactly the given rating.
   *
   * <p>Contract (committed before any implementation, A1):
   *
   * <ul>
   *   <li>The result contains every movie whose {@link Movie#rating()} equals {@code rating} and
   *       no other movie.
   *   <li>The result keeps the catalogue order, that is the order the movies were given to the
   *       constructor. It is not sorted.
   *   <li>The result is unmodifiable: {@code add}, {@code remove} and {@code set} on it throw
   *       {@link UnsupportedOperationException}.
   *   <li>When no movie has the rating, the result is an empty list, never {@code null}.
   *   <li>A {@code null} rating throws {@link NullPointerException} whose message names the
   *       parameter {@code rating}.
   * </ul>
   *
   * @param rating the rating to match
   * @return an unmodifiable list of the matching movies in catalogue order, empty when none
   * @throws NullPointerException if {@code rating} is {@code null}
   * @see #byRating(Rating)
   */
  public List<Movie> findByRating(Rating rating) {
    Objects.requireNonNull(rating, "rating");
    return movies.stream()
        .filter(movie -> movie.rating() == rating)
        .toList();
  }

  /** Returns the first movie whose title equals the given title ignoring case. */
  public Optional<Movie> findByTitle(String title) {
    return movies.stream()
        .filter(movie -> movie.title().equalsIgnoreCase(title))
        .findFirst();
  }
}
