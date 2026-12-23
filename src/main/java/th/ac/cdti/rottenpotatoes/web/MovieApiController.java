package th.ac.cdti.rottenpotatoes.web;

import java.time.LocalDate;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import th.ac.cdti.rottenpotatoes.persistence.StoredMovie;
import th.ac.cdti.rottenpotatoes.service.MovieService;

/** JSON representation of the same resources, for Swagger UI and the full-stack course. */
@RestController
@RequestMapping("/api/movies")
public class MovieApiController {

  /** The representation on the wire: a flat record, not the domain object. */
  public record MovieResponse(long id, String title, String rating, String description,
      LocalDate releaseDate) {

    static MovieResponse of(StoredMovie stored) {
      return new MovieResponse(stored.id(), stored.movie().title(),
          stored.movie().rating().label(), stored.movie().description(),
          stored.movie().releaseDate());
    }
  }

  private final MovieService movies;

  public MovieApiController(MovieService movies) {
    this.movies = movies;
  }

  /** GET /api/movies: every movie as JSON. */
  @GetMapping
  public List<MovieResponse> list() {
    return movies.all().stream().map(MovieResponse::of).toList();
  }

  /** GET /api/movies/{id}: one movie, or a 404 Problem Detail from ApiExceptionHandler. */
  @GetMapping("/{id}")
  public MovieResponse get(@PathVariable long id) {
    return MovieResponse.of(movies.get(id));
  }
}
