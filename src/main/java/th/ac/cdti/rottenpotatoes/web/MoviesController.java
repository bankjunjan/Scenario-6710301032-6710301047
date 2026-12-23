package th.ac.cdti.rottenpotatoes.web;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import th.ac.cdti.rottenpotatoes.persistence.StoredMovie;
import th.ac.cdti.rottenpotatoes.service.MovieService;

/** Web layer for the movie catalog: lists movies and handles the "new movie" form. */
@Controller
@RequestMapping("/movies")
public class MoviesController {

  private final MovieService movies;

  public MoviesController(MovieService movies) {
    this.movies = movies;
  }

  /** Shows every movie. */
  @GetMapping
  public String index(Model model) {
    model.addAttribute("movies", movies.all());
    return "movies/index";
  }

  /** Shows an empty form. */
  @GetMapping("/new")
  public String newForm(@ModelAttribute("movieForm") MovieForm form) {
    return "movies/new";
  }

  /**
   * Saves a valid form and redirects to the list (Post/Redirect/Get). An invalid form is
   * shown again with its field errors, and nothing is saved.
   */
  @PostMapping
  public String create(
      @Valid @ModelAttribute("movieForm") MovieForm form,
      BindingResult errors, // must directly follow the validated parameter
      RedirectAttributes redirect) {
    if (errors.hasErrors()) {
      return "movies/new";
    }
    StoredMovie saved = movies.add(form.toMovie());
    redirect.addFlashAttribute("notice", "Movie '%s' was added.".formatted(saved.movie().title()));
    return "redirect:/movies";
  }
}
