package th.ac.cdti.rottenpotatoes.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.never;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import th.ac.cdti.rottenpotatoes.domain.Movie;
import th.ac.cdti.rottenpotatoes.domain.Rating;
import th.ac.cdti.rottenpotatoes.persistence.StoredMovie;
import th.ac.cdti.rottenpotatoes.service.MovieNotFoundException;
import th.ac.cdti.rottenpotatoes.service.MovieService;
import th.ac.cdti.rottenpotatoes.service.MovieSort;

/** Slice test: only MoviesController and the MVC machinery load; the service is a double. */
@WebMvcTest(MoviesController.class)
class MoviesControllerTest {

  private static final StoredMovie ALADDIN =
      new StoredMovie(1L, new Movie("Aladdin", Rating.G, "", LocalDate.of(1992, 11, 25)));

  @Autowired
  private MockMvc mvc;

  @MockitoBean
  private MovieService movies;

  @Test
  void listPageShowsTheMoviesFromTheService() throws Exception {
    given(movies.all()).willReturn(List.of(ALADDIN));

    mvc.perform(get("/movies"))
        .andExpect(status().isOk())
        .andExpect(view().name("movies/index"))
        .andExpect(model().attribute("movies", List.of(ALADDIN)))
        .andExpect(result ->
            assertThat(result.getResponse().getContentAsString()).contains("Aladdin"));
  }

  @Test
  void invalidFormComesBackWithErrorsAndNothingIsSaved() throws Exception {
    mvc.perform(post("/movies")
            .param("title", " ")
            .param("rating", "")
            .param("releaseYear", "1920"))
        .andExpect(status().isOk())
        .andExpect(view().name("movies/new"))
        .andExpect(model().attributeHasFieldErrors("movieForm", "title", "rating", "releaseYear"));

    then(movies).should(never()).add(any());
  }

  @Test
  void validFormIsSavedAndRedirectsToTheList() throws Exception {
    given(movies.add(any())).willReturn(
        new StoredMovie(4L, new Movie("Alien", Rating.R, "", LocalDate.of(1979, 1, 1))));

    mvc.perform(post("/movies")
            .param("title", "Alien")
            .param("rating", "R")
            .param("releaseYear", "1979"))
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/movies"))
        .andExpect(flash().attribute("notice", "Movie 'Alien' was added."));
  }

  @Test
  void newPageShowsAnEmptyFormWithEveryRating() throws Exception {
    mvc.perform(get("/movies/new"))
        .andExpect(status().isOk())
        .andExpect(view().name("movies/new"))
        .andExpect(model().attributeExists("movieForm"))
        .andExpect(result -> assertThat(result.getResponse().getContentAsString())
            .contains("PG-13", "NC-17"));
  }

  @Test
  void invalidFormStillOffersEveryRating() throws Exception {
    mvc.perform(post("/movies").param("title", " "))
        .andExpect(status().isOk())
        .andExpect(result -> assertThat(result.getResponse().getContentAsString())
            .contains("PG-13", "NC-17"));
  }

  @Test
  void showPageShowsOneMovie() throws Exception {
    given(movies.get(1L)).willReturn(ALADDIN);

    mvc.perform(get("/movies/1"))
        .andExpect(status().isOk())
        .andExpect(view().name("movies/show"))
        .andExpect(result -> assertThat(result.getResponse().getContentAsString())
            .contains("Aladdin", "1992-11-25"));
  }

  @Test
  void unknownMovieIsAnswered404() throws Exception {
    given(movies.get(99L)).willThrow(new MovieNotFoundException(99L));

    mvc.perform(get("/movies/99"))
        .andExpect(status().isNotFound())
        .andExpect(result -> assertThat(result.getResponse().getContentAsString())
            .contains("Movie 99 was not found"));
  }

  @Test
  void yearBeyondFourDigitsIsRejectedByTheForm() throws Exception {
    mvc.perform(post("/movies")
            .param("title", "Alien")
            .param("rating", "R")
            .param("releaseYear", "2147483647"))
        .andExpect(status().isOk())
        .andExpect(view().name("movies/new"))
        .andExpect(model().attributeHasFieldErrors("movieForm", "releaseYear"));
  }

  @Test
  void listPageAsksTheServiceForTheChosenOrder() throws Exception {
    given(movies.sortedBy(MovieSort.RATING)).willReturn(List.of(ALADDIN));

    mvc.perform(get("/movies").param("sort", "RATING"))
        .andExpect(status().isOk())
        .andExpect(view().name("movies/index"))
        .andExpect(model().attribute("movies", List.of(ALADDIN)))
        .andExpect(result -> assertThat(result.getResponse().getContentAsString())
            .contains("sort=TITLE", "sort=RATING", "sort=NEWEST"));
  }

  @Test
  void unknownOrderIsRejected() throws Exception {
    mvc.perform(get("/movies").param("sort", "BUDGET"))
        .andExpect(status().isBadRequest());
  }

  @Test
  void searchKeepsTheCriteriaInTheFormAndInTheSortLinks() throws Exception {
    given(movies.search("ala", Rating.G, MovieSort.TITLE)).willReturn(List.of(ALADDIN));

    mvc.perform(get("/movies").param("q", "ala").param("rating", "G").param("sort", "TITLE"))
        .andExpect(status().isOk())
        .andExpect(model().attribute("movies", List.of(ALADDIN)))
        .andExpect(result -> assertThat(result.getResponse().getContentAsString())
            .contains("value=\"ala\"", "selected=\"selected\">G<",
                "q=ala&amp;rating=G&amp;sort=NEWEST"));
  }

  @Test
  void ratingWithoutMoviesShowsTheAgreedMessage() throws Exception {
    given(movies.search(null, Rating.G, null)).willReturn(List.of());

    mvc.perform(get("/movies").param("rating", "G"))
        .andExpect(status().isOk())
        .andExpect(result -> assertThat(result.getResponse().getContentAsString())
            .contains("No movies with this rating", "Show all movies"));
  }

  @Test
  void unmatchedTitleIsShownBackEscaped() throws Exception {
    given(movies.search("<b>", null, null)).willReturn(List.of());

    mvc.perform(get("/movies").param("q", "<b>"))
        .andExpect(status().isOk())
        .andExpect(result -> assertThat(result.getResponse().getContentAsString())
            .contains("No movies match", "&lt;b&gt;").doesNotContain("<b>"));
  }

  @Test
  void unknownRatingInTheUrlIsRejected() throws Exception {
    mvc.perform(get("/movies").param("rating", "ZZ"))
        .andExpect(status().isBadRequest());
  }

  @Test
  void formPageListsEveryRating() throws Exception {
    mvc.perform(get("/movies/new"))
        .andExpect(status().isOk())
        .andExpect(view().name("movies/new"))
        .andExpect(model().attribute("ratings", Rating.values()));
  }
}
