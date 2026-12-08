package th.ac.cdti.rottenpotatoes.kata;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

/** String-calculator kata, grown one rule at a time (test first). */
class StringCalculatorTest {

  @Test
  void emptyStringIsZero() {
    assertThat(StringCalculator.add("")).isZero();
  }

  @Test
  void oneNumberIsItself() {
    assertThat(StringCalculator.add("1")).isEqualTo(1);
  }

  @Test
  void twoNumbersAreSummed() {
    assertThat(StringCalculator.add("1,2")).isEqualTo(3);
  }

  @Test
  void manyNumbersAreSummed() {
    assertThat(StringCalculator.add("1,2,3,4")).isEqualTo(10);
  }

  @Test
  void newlineSeparatesNumbersToo() {
    assertThat(StringCalculator.add("1\n2,3")).isEqualTo(6);
  }

  @Test
  void negativesAreRejectedWithTheList() {
    assertThatThrownBy(() -> StringCalculator.add("1,-2,-3"))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("negatives not allowed: -2, -3");
  }
}
