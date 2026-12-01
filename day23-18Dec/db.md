# Day 23 — DBMS

**Topic:** A row against its own group

---

## 1. How do you compare an aggregate with another aggregate of the same group?

### Answer

Both aggregates belong in `HAVING`, because both describe the group.

- `MAX(quantity) > AVG(quantity)` keeps an order whose largest line is above that order's own average.
- No subquery is required when both numbers come from the same grouping.
- The group key is the order. Item rows inside the order disappear into the one comparison.
- A strict `>` leaves out an order where every quantity is equal, because the max and the average match.
- Round only if the problem prints the figures. A comparison does not need a rounded copy.

### Interview

When both numbers are aggregates of the same group, I compare them in `HAVING`. An order whose maximum quantity is above its average quantity is `HAVING MAX(quantity) > AVG(quantity)`. I do not join the table to itself for this.

#### Example

An order of quantities 1, 1, and 10 has average 4 and max 10. It stays. An order of 5, 5, and 5 has max equal to the average and is left out.

---

## 2. What is LAG, and how does it show improvement?

### Answer

`LAG` reads a column from the previous row inside a window.

- `LAG(score) OVER (PARTITION BY student_id ORDER BY exam_date)` is the score before this exam.
- The first exam has no previous score. `LAG` returns null there.
- Improved means every later score is greater than its `LAG`, ignoring the first null.
- A single drop disqualifies the student. The test is "no row fails", which is a count of failing steps equal to 0.
- `LEAD` is the same function aimed at the next row.

### Interview

`LAG` is the previous row's value inside a partition. I partition by student and order by exam date, then keep a student only when every score is above the lagged score. The first row's lag is null and is not a failure.

#### Example

Scores 70, then 80, then 90, all improve. Scores 70, then 90, then 85 fail because 85 is below 90.
