package th.ac.cdti.rottenpotatoes.kata;

import java.util.ArrayList;
import java.util.List;

/** String calculator kata: sums the numbers in a string separated by commas or newlines. */
public final class StringCalculator {

  private StringCalculator() {}

  /**
   * Sums the numbers in {@code numbers}.
   *
   * @param numbers zero or more integers separated by a comma or a newline
   * @return 0 for the empty string, otherwise the sum of all numbers
   * @throws NullPointerException if {@code numbers} is null
   * @throws IllegalArgumentException if any number is negative; the message lists every negative
   *     number, for example {@code "negatives not allowed: -2, -3"}
   * @throws NumberFormatException if a token is not an integer
   */
  public static int add(String numbers) {
    if (numbers.isEmpty()) {
      return 0;
    }
    int sum = 0;
    List<String> negatives = new ArrayList<>();
    for (String part : numbers.split("[,\n]")) {
      int number = Integer.parseInt(part);
      if (number < 0) {
        negatives.add(part);
      }
      sum += number;
    }
    if (!negatives.isEmpty()) {
      throw new IllegalArgumentException("negatives not allowed: " + String.join(", ", negatives));
    }
    return sum;
  }
}
