package th.ac.cdti.rottenpotatoes.web;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import th.ac.cdti.rottenpotatoes.domain.Movie;
import th.ac.cdti.rottenpotatoes.domain.Rating;
import th.ac.cdti.rottenpotatoes.persistence.StoredMovie;
import th.ac.cdti.rottenpotatoes.service.MovieNotFoundException;
import th.ac.cdti.rottenpotatoes.service.MovieService;

/** Slice test for the JSON endpoint; the @RestControllerAdvice is part of the slice. */
@WebMvcTest(MovieApiController.class)
class MovieApiControllerTest {

  @Autowired
  private MockMvc mvc;

  @MockitoBean
  private MovieService movies;

  @Test
  void knownMovieIsReturnedAsJson() throws Exception {
    given(movies.get(1L)).willReturn(
        new StoredMovie(1L, new Movie("Aladdin", Rating.G, "", LocalDate.of(1992, 11, 25))));

    mvc.perform(get("/api/movies/1"))
        .andExpect(status().isOk())
        .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$.id").value(1))
        .andExpect(jsonPath("$.title").value("Aladdin"))
        .andExpect(jsonPath("$.rating").value("G"))
        .andExpect(jsonPath("$.releaseDate").value("1992-11-25"));
  }

  @Test
  void unknownMovieIsProblemDetailNotFound() throws Exception {
    given(movies.get(999L)).willThrow(new MovieNotFoundException(999L));

    mvc.perform(get("/api/movies/999"))
        .andExpect(status().isNotFound())
        .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
        .andExpect(jsonPath("$.status").value(404))
        .andExpect(jsonPath("$.title").value("Not Found"))
        .andExpect(jsonPath("$.detail").value("Movie 999 was not found"))
        .andExpect(jsonPath("$.instance").value("/api/movies/999"));
  }
}
