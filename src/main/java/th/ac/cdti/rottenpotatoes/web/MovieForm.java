package th.ac.cdti.rottenpotatoes.web;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import th.ac.cdti.rottenpotatoes.domain.Movie;
import th.ac.cdti.rottenpotatoes.domain.Rating;

/**
 * What the HTML form carries, validated at the boundary with Bean Validation. The domain
 * {@link Movie} still enforces the same rules in its constructor (defence in depth).
 */
public class MovieForm {

  @NotBlank
  private String title;

  @NotNull
  private Rating rating;

  private String description;

  @NotNull
  @Min(1930)
  @Max(9999)
  private Integer releaseYear;

  /** Builds the domain record; call only after validation passed. */
  public Movie toMovie() {
    return new Movie(title, rating, description, LocalDate.of(releaseYear, 1, 1));
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public Rating getRating() {
    return rating;
  }

  public void setRating(Rating rating) {
    this.rating = rating;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public Integer getReleaseYear() {
    return releaseYear;
  }

  public void setReleaseYear(Integer releaseYear) {
    this.releaseYear = releaseYear;
  }
}
