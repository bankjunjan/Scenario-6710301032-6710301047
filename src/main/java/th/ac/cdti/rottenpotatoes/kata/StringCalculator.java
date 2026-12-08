package th.ac.cdti.rottenpotatoes.kata;

/** String calculator kata: sums the numbers in a string separated by commas or newlines. */
public final class StringCalculator {

  private StringCalculator() {}

  /** Returns 0 for the empty string, otherwise the sum of the comma-separated numbers. */
  public static int add(String numbers) {
    if (numbers.isEmpty()) {
      return 0;
    }
    int sum = 0;
    for (String part : numbers.split(",")) {
      sum += Integer.parseInt(part);
    }
    return sum;
  }
}
