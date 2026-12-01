# Day 20 — DBMS

**Topic:** Running totals and a backward window

---

## 1. How does a running total decide who still fits?

### Answer

Sort the rows in the required order and add the measure as you go.

- The bus boards people by `turn`. The running weight is `SUM(weight) OVER (ORDER BY turn)`.
- Keep rows whose running weight is at most 1000.
- The last of those rows, the greatest `turn`, is the last person who fits.
- The person after them is the first who does not fit. They are excluded by the filter.
- The window must be ordered. An unordered sum is just the grand total repeated on every row.

### Interview

I compute a running sum in boarding order and keep the last person whose running weight is still within the limit. `SUM(weight) OVER (ORDER BY turn)` is that running sum. Filtering `total <= 1000` and taking the maximum turn is the answer.

#### Example

Turns of 200, 500, and 400 accumulate to 200, 700, and 1100. The last person at or under 1000 is the second person, on 700.

---

## 2. How do you count a relationship that is stored in one direction?

### Answer

An accepted request stores requester and accepter. Friendship is both directions.

- Stack the two id columns with `UNION ALL`.
- Each accepted request then contributes one row to each person.
- `COUNT(*)` per id is the friend count.
- `UNION` without `ALL` would delete a repeated id and undercount.
- `ORDER BY` the count descending and `LIMIT 1` returns the person with the most friends. The problem usually guarantees a unique winner.

### Interview

A one-way stored friendship has to be counted from both ends. I `UNION ALL` the requester ids and the accepter ids, then count per id. `UNION ALL` is required because `UNION` would collapse repeated ids and the count would be too small.

#### Example

Request 1 accepted by 2, and request 2 accepted by 3. Person 2 appears twice, once as accepter and once as requester, so person 2 has two friends.
