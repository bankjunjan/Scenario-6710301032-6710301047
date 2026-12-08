Tool: none; lab kit draft by Claude Haiku 5.5
Date: 2026-11-24 (one run, not edited)
Prompt: docs/ai/l4-prompt.txt (worksheet block 2.2)

## 1. Test cases

| id | method | input | expected result | covers |
|---|---|---|---|---|
| TC-01 | requiresRating | 1950-06-15 | false | RP1, typical before-start date |
| TC-02 | requiresRating | 1968-10-31 | false | BV: one day before start |
| TC-03 | requiresRating | 1968-11-01 | true | BV: exactly on start |
| TC-04 | requiresRating | 1968-11-02 | true | BV: one day after start |
| TC-05 | requiresRating | 1994-09-10 | true | RP2, typical on/after-start date |
| TC-06 | requiresRating | 1900-01-01 | false | RP1, far before start |
| TC-07 | requiresRating | LocalDate.MIN | false | RP1, extreme low value |
| TC-08 | requiresRating | LocalDate.MAX | true | RP2, extreme high value |
| TC-09 | requiresRating | null | NullPointerException | RP3, invalid null date |
| TC-10 | isAllowed | 1950-06-15, null | true | DP1 × RT1, typical |
| TC-11 | isAllowed | 1950-06-15, G | true | DP1 × RT2 |
| TC-12 | isAllowed | 1968-10-31, null | true | BV below start × RT1 |
| TC-13 | isAllowed | 1968-10-31, NC-17 | true | BV below start × RT2 |
| TC-14 | isAllowed | 1968-11-01, null | false | BV on start × RT1 |
| TC-15 | isAllowed | 1968-11-01, G | true | BV on start × RT2 (G) |
| TC-16 | isAllowed | 1968-11-01, PG | true | BV on start × RT2 (PG) |
| TC-17 | isAllowed | 1968-11-01, PG-13 | true | BV on start × RT2 (PG-13) |
| TC-18 | isAllowed | 1968-11-01, R | true | BV on start × RT2 (R) |
| TC-19 | isAllowed | 1968-11-01, NC-17 | true | BV on start × RT2 (NC-17) |
| TC-20 | isAllowed | 1968-11-02, null | false | BV above start × RT1 |
| TC-21 | isAllowed | 1994-09-10, PG-13 | true | DP2 × RT2, typical |
| TC-22 | isAllowed | 2026-11-24, null | false | DP2 × RT1, typical |
| TC-23 | isAllowed | 1900-01-01, null | true | DP1 × RT1, far before start |
| TC-24 | isAllowed | LocalDate.MAX, null | false | DP2 × RT1, extreme high value |
| TC-25 | isAllowed | null, null | NullPointerException | DP3, invalid null date |
| TC-26 | isAllowed | null, G | NullPointerException | DP3 with a rating present |
| TC-27 | MPAA_START (field) | — | LocalDate of 1968-11-01 | Constant value, matches BV on start |

## 2. Partitions and boundary values

**requiresRating(releaseDate)**
- Partitions:
  - RP1: date before 1968-11-01 → false
  - RP2: date on or after 1968-11-01 → true
  - RP3: null → NullPointerException (invalid)
- Boundary values: 1968-10-31 (just below), 1968-11-01 (on), 1968-11-02 (just above).
- Extra extremes: LocalDate.MIN and LocalDate.MAX.

**isAllowed(releaseDate, rating)**
- Date partitions:
  - DP1: before 1968-11-01
  - DP2: on or after 1968-11-01
  - DP3: null → NullPointerException (invalid)
- Rating partitions:
  - RT1: null (no rating)
  - RT2: present. The contract only says that presence matters, so one representative suffices. I used all five constants (G, PG, PG-13, R, NC-17) on the start date so that a mistake on any single constant would show up.
- Expected results by combination: DP1×RT1 → true, DP1×RT2 → true, DP2×RT1 → false, DP2×RT2 → true.
- Boundary values: date 1968-10-31, 1968-11-01, 1968-11-02, crossed with null and present ratings.

## 3. Undecided cases and assumptions

**Cases the contract does not decide**
1. Whether a specific rating is correct for a given date. For example, whether G is a valid rating for a 1950 film. The contract only says that a present rating satisfies the policy.
2. Whether a 1900 film with no rating should be "allowed" in the wider system. `isAllowed` returns true (TC-23) because no rating is required. The contract says the 1930 year rule belongs to `Movie`, so the wider outcome is not decided here.
3. Whether future release dates (after 2026-11-24) are valid input. The contract gives the rule for any date, but says nothing about unreleased films. TC-24 assumes the rule applies unchanged.
4. Whether the class has a private constructor or can be instantiated. The contract does not say.
5. Whether any exception other than NullPointerException can occur. The contract lists only that one.
6. Concurrency. The contract says the methods are pure, but it does not state any thread-safety guarantee to test.
7. Whether `MPAA_START` can be changed by reflection. This is outside black-box testing.
8. Whether 1968-11-01 is the historically correct start of the MPAA system. The tests treat the contract's value as the oracle.

**Assumptions not stated in the contract**
1. The Javadoc is the only oracle. Expected values come from its wording.
2. `Rating` has exactly the five constants listed, and each is a valid non-null value.
3. Dates use the ISO proleptic Gregorian calendar as `java.time.LocalDate` does. Time zones do not apply.
4. A null rating means "no rating", as the `@param` text says.
5. Tests check return values and exceptions only. Both methods have no side effects.
6. Each call is independent, so no test depends on the order of other tests.
7. The 1930 year rule is out of scope for these tests, as the contract states.
