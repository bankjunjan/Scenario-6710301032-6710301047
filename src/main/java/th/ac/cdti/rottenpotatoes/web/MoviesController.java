package th.ac.cdti.rottenpotatoes.web;

import org.springframework.stereotype.Controller;
import th.ac.cdti.rottenpotatoes.service.MovieService;

/** Stub: the class exists so the slice test compiles, but no request is mapped yet. */
@Controller
public class MoviesController {

  private final MovieService movies;

  public MoviesController(MovieService movies) {
    this.movies = movies;
  }
}
