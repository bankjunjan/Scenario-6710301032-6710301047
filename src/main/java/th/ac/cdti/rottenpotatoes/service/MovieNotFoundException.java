package th.ac.cdti.rottenpotatoes.service;

/** Thrown when a movie id is unknown; the web layer turns it into a 404. */
public class MovieNotFoundException extends RuntimeException {

  public MovieNotFoundException(long id) {
    super("Movie " + id + " was not found");
  }
}
