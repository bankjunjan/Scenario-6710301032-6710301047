package th.ac.cdti.rottenpotatoes.domain;

import java.time.LocalDate;
import java.util.Objects;

/**
 * A movie in the catalog. Immutable.
 *
 * <p>Rep invariant: title is non-null, non-blank and has no leading or trailing spaces; releaseDate
 * is non-null and its year is 1930 or later; rating is non-null whenever
 * {@link ReleasePolicy#requiresRating(LocalDate)} holds for releaseDate; description is non-null.
 * The compact constructor establishes the invariant and the record keeps it, because every field is
 * final and of an immutable type.
 */
public record Movie(String title, Rating rating, String description, LocalDate releaseDate)
    implements Comparable<Movie> {

  /**
   * Validates and normalises the fields before the record is created.
   *
   * @throws NullPointerException if title or releaseDate is null
   * @throws IllegalArgumentException if title is blank, the release year is before 1930, or the
   *     rating is missing for a movie released on or after 1 November 1968
   */
  public Movie {
    Objects.requireNonNull(title, "title");
    Objects.requireNonNull(releaseDate, "releaseDate");
    if (title.isBlank()) {
      throw new IllegalArgumentException("title must not be blank");
    }
    if (releaseDate.getYear() < 1930) {
      throw new IllegalArgumentException("release year must be 1930 or later");
    }
    if (!ReleasePolicy.isAllowed(releaseDate, rating)) {
      throw new IllegalArgumentException(
          "rating is required for movies released on or after " + ReleasePolicy.MPAA_START);
    }
    title = title.strip();
    description = description == null ? "" : description;
  }

  @Override
  public int compareTo(Movie other) {
    return title.compareToIgnoreCase(other.title);
  }
}
