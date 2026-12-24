package th.ac.cdti.rottenpotatoes.persistence;

import th.ac.cdti.rottenpotatoes.domain.Movie;

/**
 * A movie as the repository stores it: the domain record plus the id the repository assigned.
 * The domain {@link Movie} stays free of identity and of any web or database concern.
 */
public record StoredMovie(long id, Movie movie) {}
