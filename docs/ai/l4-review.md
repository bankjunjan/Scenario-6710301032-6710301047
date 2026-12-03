# Review of docs/ai/l4-testcases.md
Reviewers: bankjunjan and winxtxrgit. Checked against the contract in ReleasePolicy.java, its partitions and boundary values (worksheet 2.1).

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| 9: `TC-01 \| requiresRating \| 1950-06-15 \| false \| RP1, typical before-start date` | ตรงตาม contract เป็นค่ากลางของ partition RP1 (ก่อน 1968-11-01) | เก็บ |
| 10: `TC-02 \| requiresRating \| 1968-10-31 \| false \| BV: one day before start` | ตรงตาม contract เป็นค่าขอบวันก่อน 1968-11-01 | เก็บ |
| 11: `TC-03 \| requiresRating \| 1968-11-01 \| true \| BV: exactly on start` | ตรงตาม contract (`on or after`) เป็นค่าขอบวันเริ่มกฎ MPAA | เก็บ |
| 12: `TC-04 \| requiresRating \| 1968-11-02 \| true \| BV: one day after start` | ซ้ำ partition RP2 กับ TC-03 และ TC-05 และไม่ใช่ค่าขอบของเงื่อนไข `>= 1968-11-01` | ตัด |
| 13: `TC-05 \| requiresRating \| 1994-09-10 \| true \| RP2, typical on/after-start date` | ตรงตาม contract เป็นค่ากลางใน RP2 ช่วยตรวจพบโค้ดที่เทียบเฉพาะวันขอบวันเดียว | เก็บ |
| 14: `TC-06 \| requiresRating \| 1900-01-01 \| false \| RP1, far before start` | ซ้ำ partition RP1 กับ TC-01 และ TC-02 (กฎปี 1930 เป็นของ `Movie` ไม่ใช่ `ReleasePolicy`) | ตัด |
| 15: `TC-07 \| requiresRating \| LocalDate.MIN \| false \| RP1, extreme low value` | เป็นค่าสุดขั้วของชนิดข้อมูล `LocalDate` ไม่ใช่ค่าขอบของ contract และซ้ำ RP1 | ตัด |
| 16: `TC-08 \| requiresRating \| LocalDate.MAX \| true \| RP2, extreme high value` | เป็นค่าสุดขั้วของชนิดข้อมูล `LocalDate` ไม่ใช่ค่าขอบของ contract และซ้ำ RP2 | ตัด |
| 17: `TC-09 \| requiresRating \| null \| NullPointerException \| RP3, invalid null date` | ตรงตาม `@throws NullPointerException` ของ contract (RP3) | เก็บ |
| 18: `TC-10 \| isAllowed \| 1950-06-15, null \| true \| DP1 × RT1, typical` | ซ้ำ partition DP1×RT1 กับ TC-12 (`1968-10-31, null`) | ตัด |
| 19: `TC-11 \| isAllowed \| 1950-06-15, G \| true \| DP1 × RT2` | ซ้ำ partition DP1×RT2 กับ TC-13 (`1968-10-31, NC-17`) | ตัด |
| 20: `TC-12 \| isAllowed \| 1968-10-31, null \| true \| BV below start × RT1` | ตรงตาม `@return` ค่าขอบก่อนเริ่มกฎและไม่มี rating (DP1×RT1) | เก็บ |
| 21: `TC-13 \| isAllowed \| 1968-10-31, NC-17 \| true \| BV below start × RT2` | ตรงตาม `@return` ค่าขอบก่อนเริ่มกฎและมี rating (DP1×RT2) | เก็บ |
| 22: `TC-14 \| isAllowed \| 1968-11-01, null \| false \| BV on start × RT1` | `@return` ของ `isAllowed` สัญญาเฉพาะกรณี `true` ร่างคาดเดา `false` โดย contract ยังไม่ได้สัญญา | แก้: แก้ contract ของ `isAllowed` เป็น `if and only if` แล้วเก็บ |
| 23: `TC-15 \| isAllowed \| 1968-11-01, G \| true \| BV on start × RT2 (G)` | ตรงตาม `@return` เป็นตัวแทนของค่าขอบวันเริ่มกฎและมี rating (DP2×RT2) | เก็บ |
| 24: `TC-16 \| isAllowed \| 1968-11-01, PG \| true \| BV on start × RT2 (PG)` | ซ้ำ partition DP2×RT2 กับ TC-15 เพราะ contract สนใจเพียงมีหรือไม่มี rating | ตัด |
| 25: `TC-17 \| isAllowed \| 1968-11-01, PG-13 \| true \| BV on start × RT2 (PG-13)` | ซ้ำ partition DP2×RT2 กับ TC-15 | ตัด |
| 26: `TC-18 \| isAllowed \| 1968-11-01, R \| true \| BV on start × RT2 (R)` | ซ้ำ partition DP2×RT2 กับ TC-15 | ตัด |
| 27: `TC-19 \| isAllowed \| 1968-11-01, NC-17 \| true \| BV on start × RT2 (NC-17)` | ซ้ำ partition DP2×RT2 กับ TC-15 | ตัด |
| 28: `TC-20 \| isAllowed \| 1968-11-02, null \| false \| BV above start × RT1` | ซ้ำ partition DP2×RT1 กับ TC-14 และคาดเดา `false` ที่ contract เดิมไม่ได้สัญญา | ตัด |
| 29: `TC-21 \| isAllowed \| 1994-09-10, PG-13 \| true \| DP2 × RT2, typical` | ซ้ำ partition DP2×RT2 กับ TC-15 | ตัด |
| 30: `TC-22 \| isAllowed \| 2026-11-24, null \| false \| DP2 × RT1, typical` | ซ้ำ partition DP2×RT1 กับ TC-14 และคาดเดา `false` ที่ contract เดิมไม่ได้สัญญา | ตัด |
| 31: `TC-23 \| isAllowed \| 1900-01-01, null \| true \| DP1 × RT1, far before start` | ซ้ำ partition DP1×RT1 กับ TC-12 และกฎปี 1930 เป็นของ `Movie` | ตัด |
| 32: `TC-24 \| isAllowed \| LocalDate.MAX, null \| false \| DP2 × RT1, extreme high value` | ค่าสุดขั้วของ `LocalDate` ไม่ใช่ค่าขอบของ contract และซ้ำ DP2×RT1 | ตัด |
| 33: `TC-25 \| isAllowed \| null, null \| NullPointerException \| DP3, invalid null date` | ตรงตาม `@throws NullPointerException` ของ contract (DP3×RT1) | เก็บ |
| 34: `TC-26 \| isAllowed \| null, G \| NullPointerException \| DP3 with a rating present` | ตรงตาม `@throws` แม้มี rating ต้อง throw `NullPointerException` (DP3×RT2) | เก็บ |
| 35: `TC-27 \| MPAA_START (field) \| — \| LocalDate of 1968-11-01 \| Constant value` | ไม่ใช่การเรียกหนึ่งในสอง static methods ที่ prompt สั่ง และขอบวันถูกทดสอบใน TC-03/TC-14 แล้ว | ตัด |
| 44: `Boundary values: 1968-10-31 (just below), 1968-11-01 (on), 1968-11-02 (just above).` | ค่าขอบจริงของ contract มีสองวันคือ `1968-10-31` กับ `1968-11-01` ส่วน `1968-11-02` ไม่ใช่ค่าขอบ | แก้: ตัด `1968-11-02` เหลือสองวันขอบ |
| 45: `Extra extremes: LocalDate.MIN and LocalDate.MAX.` | เป็นค่าสุดขั้วของชนิดข้อมูล `LocalDate` ไม่ใช่ค่าขอบของ contract | ตัด |
| 54: `RT2: present. ... I used all five constants (G, PG, PG-13, R, NC-17) on the start date` | ขัดกับที่ร่างระบุเองว่าใช้ตัวแทนเดียวพอ ทำให้เกิดแถวซ้ำ TC-16 ถึง TC-19 | ตัด |
| 55: `Expected results by combination: ... DP2×RT1 → false` | คาดเดาผล `false` ของ DP2×RT1 ทั้งที่ `@return` ของ `isAllowed` สัญญาเฉพาะ `true` | แก้: แก้ contract เป็น `if and only if` แล้วเก็บ |
| 56: `Boundary values: date 1968-10-31, 1968-11-01, 1968-11-02, crossed with null and present ratings.` | รวม `1968-11-02` ซึ่งไม่ใช่ค่าขอบของ contract | ตัด |
| 61: `Undecided 1: Whether a specific rating is correct for a given date` | ตรงตาม contract (`isAllowed` ตรวจเฉพาะว่ามีหรือไม่มี rating) | เก็บ |
| 62: `Undecided 2: Whether a 1900 film with no rating should be "allowed" in the wider system` | ถูกต้อง กฎปี 1930 เป็นหน้าที่ของ `Movie` ไม่ใช่ `ReleasePolicy` (ส่งต่อค่าขอบปี 1930 ไปที่ `MovieTest`) | เก็บ |
| 63: `Undecided 3: Whether future release dates are valid input` | ถูกต้อง contract ไม่ได้จำกัดวันในอนาคต | เก็บ |
| 64: `Undecided 4: Whether the class has a private constructor or can be instantiated` | เกินขอบเขต black-box test ของ static methods ตาม prompt | ตัด |
| 65: `Undecided 5: Whether any exception other than NullPointerException can occur` | ถูกต้องตาม `@throws` ใน contract | เก็บ |
| 66: `Undecided 6: Concurrency` | คลาสไม่มี state และเป็น pure functions จึงไม่จำเป็นต้องทดสอบ concurrency แบบ black-box | ตัด |
| 67: `Undecided 7: Whether MPAA_START can be changed by reflection` | นอกขอบเขต black-box testing จริง ไม่ต้องนำมาพิจารณา | ตัด |
| 68: `Undecided 8: Whether 1968-11-01 is the historically correct start of the MPAA system` | ถูกต้อง test ยึดค่าจาก contract เป็น oracle | เก็บ |
| 71: `Assumption 1: The Javadoc is the only oracle` | ถูกต้องตามหลัก black-box testing จาก contract | เก็บ |
| 72: `Assumption 2: Rating has exactly the five constants listed` | ตรงตามข้อมูลที่ให้ใน prompt | เก็บ |
| 73: `Assumption 3: Dates use the ISO proleptic Gregorian calendar; time zones do not apply` | ถูกต้องตามชนิด `java.time.LocalDate` | เก็บ |
| 74: `Assumption 4: A null rating means "no rating"` | contract ระบุไว้ชัดเจนแล้วใน `@param rating` ไม่ใช่สมมติฐานที่ไม่ได้ระบุ | ตัด |
| 75: `Assumption 5: Tests check return values and exceptions only. Both methods have no side effects.` | contract ระบุไว้แล้วว่าเป็น pure functions จึงไม่ใช่สมมติฐานนอกเหนือ contract | ตัด |
| 76: `Assumption 6: Each call is independent` | สอดคล้องกับ contract ที่ระบุว่าไม่มี state | เก็บ |
| 77: `Assumption 7: The 1930 year rule is out of scope for these tests` | สอดคล้องกับ class Javadoc ที่ระบุว่ากฎปี 1930 อยู่ที่ `Movie` | เก็บ |
| ไม่มี (ส่วนที่ 3 บรรทัด 58 ถึง 77 ไม่มีกรณีนี้) | `@return` ของ `isAllowed` สัญญาเฉพาะกรณี `true` จึงยังไม่ได้ตัดสินกรณีวันที่ตั้งแต่ `1968-11-01` ที่ `rating` เป็น `null` แต่ร่างไม่ได้ระบุไว้ในส่วนที่ 3 | เพิ่ม: เพิ่มเป็นกรณีที่ contract เดิมไม่ตัดสิน และแก้ contract ในโจทย์ 2d |

Kept: TC-26 (`isAllowed(null, G) -> NullPointerException`) เพราะตรวจกรณีที่ `rating` มีค่าแต่ `releaseDate` เป็น `null` ซึ่งอาจพลาดได้หากโค้ดใช้ short-circuit `rating != null || ...` ก่อนตรวจ `Objects.requireNonNull`
Counts: แก้ 3 ตัด 24 เพิ่ม 1 เก็บ 20
Contract changed: `@return` ของ `isAllowed` ใน `ReleasePolicy.java` เปลี่ยนจาก `true if` เป็น `true if and only if` เพื่อสัญญากรณี `false` ด้วย
