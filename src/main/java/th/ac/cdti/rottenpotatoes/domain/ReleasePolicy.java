package th.ac.cdti.rottenpotatoes.domain;

import java.time.LocalDate;
import java.util.Objects;

/**
 * The release rules of Rotten Potatoes that depend on the release date.
 *
 * <p>A rating is required for every movie released on or after 1 November 1968, the day the MPAA
 * rating system started. Movies released before that day may be shown without a rating. The other
 * release rule, release year 1930 or later, belongs to {@link Movie} and is not repeated here.
 *
 * <p>This class has no state; all methods are pure functions of their arguments.
 */
public final class ReleasePolicy {

  /** First day on which a rating is required. */
  public static final LocalDate MPAA_START = LocalDate.of(1968, 11, 1);

  private ReleasePolicy() {}

  /**
   * Tells whether a movie released on this date must carry a rating.
   *
   * @param releaseDate the release date of the movie
   * @return true if and only if {@code releaseDate} is on or after 1 November 1968
   * @throws NullPointerException if {@code releaseDate} is null
   */
  public static boolean requiresRating(LocalDate releaseDate) {
    Objects.requireNonNull(releaseDate, "releaseDate");
    return !releaseDate.isBefore(MPAA_START);
  }

  /**
   * Tells whether a movie with this release date and rating satisfies the policy.
   *
   * @param releaseDate the release date of the movie
   * @param rating the rating, or null when the movie has none
   * @return true if and only if {@code rating} is present or no rating is required on
   *     {@code releaseDate}
   * @throws NullPointerException if {@code releaseDate} is null
   */
  public static boolean isAllowed(LocalDate releaseDate, Rating rating) {
    Objects.requireNonNull(releaseDate, "releaseDate");
    return rating != null || !requiresRating(releaseDate);
  }
}
