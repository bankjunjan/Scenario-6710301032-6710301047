package th.ac.cdti.rottenpotatoes.kata;

/** String calculator kata: sums the numbers in a string separated by commas or newlines. */
public final class StringCalculator {

  private StringCalculator() {}

  /** Returns 0 for the empty string, otherwise the sum of the numbers between commas or newlines. */
  public static int add(String numbers) {
    if (numbers.isEmpty()) {
      return 0;
    }
    int sum = 0;
    for (String part : numbers.split("[,\n]")) {
      sum += Integer.parseInt(part);
    }
    return sum;
  }
}
