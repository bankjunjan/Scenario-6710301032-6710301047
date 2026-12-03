package th.ac.cdti.rottenpotatoes.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Black-box tests written from the Javadoc contract of ReleasePolicy, boundary values first. */
class ReleasePolicyTest {

  private static final LocalDate MPAA_START = LocalDate.of(1968, 11, 1);
  private static final LocalDate DAY_BEFORE = LocalDate.of(1968, 10, 31);

  @Test
  @DisplayName("1 Nov 1968 is the first day a rating is required")
  void ratingIsRequiredOn1Nov1968() {
    assertThat(ReleasePolicy.requiresRating(MPAA_START))
        .as("rating required on %s", MPAA_START)
        .isTrue();
  }

  @Test
  @DisplayName("31 Oct 1968, the day before, is grandfathered")
  void ratingIsNotRequiredOn31Oct1968() {
    assertThat(ReleasePolicy.requiresRating(DAY_BEFORE))
        .as("rating required on %s", DAY_BEFORE)
        .isFalse();
  }

  @Test
  void ratedMovieIsAlwaysAllowed() {
    assertThat(ReleasePolicy.isAllowed(MPAA_START, Rating.G)).isTrue();
    assertThat(ReleasePolicy.isAllowed(DAY_BEFORE, Rating.G)).isTrue();
  }

  @Test
  void unratedMovieIsAllowedOnlyBeforeTheBoundary() {
    assertThat(ReleasePolicy.isAllowed(DAY_BEFORE, null))
        .as("unrated movie released on %s", DAY_BEFORE)
        .isTrue();
    assertThat(ReleasePolicy.isAllowed(MPAA_START, null))
        .as("unrated movie released on %s", MPAA_START)
        .isFalse();
  }

  @Test
  void nullReleaseDateIsRejected() {
    assertThatThrownBy(() -> ReleasePolicy.requiresRating(null))
        .isInstanceOf(NullPointerException.class);
    assertThatThrownBy(() -> ReleasePolicy.isAllowed(null, Rating.G))
        .isInstanceOf(NullPointerException.class);
  }
}
