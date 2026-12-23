package th.ac.cdti.rottenpotatoes.service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import th.ac.cdti.rottenpotatoes.domain.Movie;
import th.ac.cdti.rottenpotatoes.domain.Rating;

/**
 * Fills the catalog for a demonstration. It runs only with the {@code demo} profile, so tests and a
 * plain start keep the three seeded movies. Release dates are those of the United States.
 */
@Component
@Profile("demo")
public class SampleMovies implements ApplicationRunner {

  static final List<Movie> MOVIES = List.of(
      movie("Toy Story", Rating.G, 1995, 11, 22,
          "A cowboy doll feels replaced by a new space ranger toy."),
      movie("Finding Nemo", Rating.G, 2003, 5, 30,
          "A clownfish crosses the ocean to find his son."),
      movie("Ratatouille", Rating.G, 2007, 6, 29,
          "A rat with a gift for cooking helps in a Paris kitchen."),
      movie("WALL-E", Rating.G, 2008, 6, 27,
          "A lonely cleaning robot follows a probe into space."),
      movie("Star Wars", Rating.PG, 1977, 5, 25,
          "A farm boy joins the rebellion against the Empire."),
      movie("Back to the Future", Rating.PG, 1985, 7, 3,
          "A teenager is sent to 1955 in a time-travelling car."),
      movie("Shrek", Rating.PG, 2001, 5, 18,
          "An ogre rescues a princess to get his swamp back."),
      movie("Spirited Away", Rating.PG, 2002, 9, 20,
          "A girl works in a bathhouse for spirits to free her parents."),
      movie("Up", Rating.PG, 2009, 5, 29,
          "A widower flies his house to South America with balloons."),
      movie("Frozen", Rating.PG, 2013, 11, 27,
          "A princess searches for her sister, whose magic froze the land."),
      movie("Inside Out", Rating.PG, 2015, 6, 19,
          "Five emotions guide a girl through a move to a new city."),
      movie("Coco", Rating.PG, 2017, 11, 22,
          "A young musician enters the Land of the Dead."),
      movie("Jurassic Park", Rating.PG13, 1993, 6, 11,
          "Cloned dinosaurs escape in an island theme park."),
      movie("Men in Black", Rating.PG13, 1997, 7, 2,
          "Two agents police the aliens living secretly on Earth."),
      movie("Titanic", Rating.PG13, 1997, 12, 19,
          "Two passengers fall in love on a doomed ocean liner."),
      movie("The Dark Knight", Rating.PG13, 2008, 7, 18,
          "Batman faces the Joker in Gotham City."),
      movie("Avatar", Rating.PG13, 2009, 12, 18,
          "A former marine joins the people of a distant moon."),
      movie("Inception", Rating.PG13, 2010, 7, 16,
          "A thief plants an idea inside a dream."),
      movie("The Avengers", Rating.PG13, 2012, 5, 4,
          "Six heroes unite to stop an alien invasion."),
      movie("Alien", Rating.R, 1979, 5, 25,
          "A deadly creature hunts the crew of a spaceship."),
      movie("Terminator 2: Judgment Day", Rating.R, 1991, 7, 3,
          "A reprogrammed cyborg protects a boy from a newer model."),
      movie("Pulp Fiction", Rating.R, 1994, 10, 14,
          "Crime stories in Los Angeles cross each other."),
      movie("The Matrix", Rating.R, 1999, 3, 31,
          "A hacker learns that his world is a simulation."),
      movie("Gladiator", Rating.R, 2000, 5, 5,
          "A betrayed Roman general returns as a gladiator."),
      movie("Get Out", Rating.R, 2017, 2, 24,
          "A visit to his girlfriend's family turns sinister."),
      movie("Henry & June", Rating.NC17, 1990, 10, 5,
          "A writer meets Henry Miller and his wife in 1931 Paris."));

  private final MovieService movies;

  public SampleMovies(MovieService movies) {
    this.movies = movies;
  }

  @Override
  public void run(ApplicationArguments args) {
    MOVIES.forEach(movies::add);
  }

  private static Movie movie(String title, Rating rating, int year, int month, int day,
      String description) {
    return new Movie(title, rating, description, LocalDate.of(year, month, day));
  }
}
