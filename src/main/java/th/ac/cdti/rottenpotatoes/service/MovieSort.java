package th.ac.cdti.rottenpotatoes.service;

/** The orders in which the movie list can be shown. */
public enum MovieSort {
  /** Alphabetically by title, ignoring case. */
  TITLE,
  /** From G to NC-17, unrated movies last; movies with the same rating are sorted by title. */
  RATING,
  /** The newest release first. */
  NEWEST
}
