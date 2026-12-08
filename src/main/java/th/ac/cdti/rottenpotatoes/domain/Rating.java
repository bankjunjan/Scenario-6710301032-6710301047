package th.ac.cdti.rottenpotatoes.domain;

/** MPAA rating of a movie, with the label shown to users. */
public enum Rating {
  G("G"), PG("PG"), PG13("PG-13"), R("R"), NC17("NC-17");

  private final String label;

  Rating(String label) {
    this.label = label;
  }

  /** Returns the label shown to users, such as "PG-13". */
  public String label() {
    return label;
  }

  /** Returns the rating whose label is the given label, or throws IllegalArgumentException. */
  public static Rating fromLabel(String label) {
    for (Rating r : values()) {
      if (r.label.equals(label)) {
        return r;
      }
    }
    throw new IllegalArgumentException("unknown rating: " + label);
  }
}
