package th.ac.cdti.rottenpotatoes.web;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import th.ac.cdti.rottenpotatoes.domain.Rating;
import th.ac.cdti.rottenpotatoes.persistence.StoredMovie;
import th.ac.cdti.rottenpotatoes.service.MovieNotFoundException;
import th.ac.cdti.rottenpotatoes.service.MovieService;
import th.ac.cdti.rottenpotatoes.service.MovieSort;

/** The movie pages: list, show and add. Translates HTTP to {@link MovieService} calls. */
@Controller
@RequestMapping("/movies")
public class MoviesController {

  private final MovieService movies;

  public MoviesController(MovieService movies) {
    this.movies = movies;
  }

  /** Lists the movies that match the search, or every movie when nothing is searched for. */
  @GetMapping
  public String index(@RequestParam(name = "q", required = false) String query,
      @RequestParam(name = "rating", required = false) Rating rating,
      @RequestParam(name = "sort", required = false) MovieSort sort, Model model) {
    boolean searching = rating != null || (query != null && !query.isBlank());
    List<StoredMovie> shown;
    if (searching) {
      shown = movies.search(query, rating, sort);
    } else {
      shown = sort == null ? movies.all() : movies.sortedBy(sort);
    }
    model.addAttribute("movies", shown);
    model.addAttribute("searching", searching);
    model.addAttribute("query", query == null ? "" : query.strip());
    model.addAttribute("rating", rating);
    model.addAttribute("ratings", List.of(Rating.values()));
    model.addAttribute("sort", sort);
    return "movies/index";
  }

  /** Shows the empty form. */
  @GetMapping("/new")
  public String newMovie(Model model) {
    model.addAttribute("movieForm", new MovieForm());
    return showForm(model);
  }

  /** Saves a valid form and redirects to the list; an invalid one comes back with its errors. */
  @PostMapping
  public String create(@Valid @ModelAttribute("movieForm") MovieForm form, BindingResult errors,
      Model model, RedirectAttributes redirect) {
    if (errors.hasErrors()) {
      return showForm(model);
    }
    StoredMovie added = movies.add(form.toMovie());
    redirect.addFlashAttribute("notice", "Movie '" + added.movie().title() + "' was added.");
    return "redirect:/movies";
  }

  /** Shows one movie. */
  @GetMapping("/{id}")
  public String show(@PathVariable("id") long id, Model model) {
    model.addAttribute("movie", movies.get(id));
    return "movies/show";
  }

  /** Answers an unknown id with 404 Problem Details. */
  @ExceptionHandler
  public ProblemDetail notFound(MovieNotFoundException e) {
    return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
  }

  private static String showForm(Model model) {
    model.addAttribute("ratings", List.of(Rating.values()));
    return "movies/new";
  }
}
