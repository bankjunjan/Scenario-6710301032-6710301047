package th.ac.cdti.rottenpotatoes.domain;

import java.util.Objects;

/** A registered user who rates movies. Immutable. */
public record Moviegoer(String name, String email) {

  /** Rejects a null or blank name and an email without an at sign. */
  public Moviegoer {
    Objects.requireNonNull(name, "name");
    Objects.requireNonNull(email, "email");
    if (name.isBlank()) {
      throw new IllegalArgumentException("name must not be blank");
    }
    if (!email.contains("@")) {
      throw new IllegalArgumentException("email must contain @");
    }
  }
}
