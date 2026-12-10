# Day 18 — DBMS

**Topic:** Conditional aggregation

---

## 1. How do you compute two totals from one column?

### Answer

`SUM(CASE ...)` adds a number only when a condition is true.

- Approved amount: `SUM(CASE WHEN state = 'approved' THEN amount ELSE 0 END)`.
- The `ELSE 0` matters. `ELSE NULL` would skip the row, and a month of only declined rows would sum to null.
- A gain is sells minus buys: add the price on a sell and subtract it on a buy.
- `AVG(action = 'confirmed')` is a rate. The comparison is 1 or 0, and the average is the fraction.
- Left-join before that average so a person with no events contributes a null action, and `AVG` of no true values can be coalesced to 0.

### Interview

I split one amount column with `SUM(CASE WHEN ... THEN amount ELSE 0 END)`. The else is 0 so a group that never qualifies still sums to 0. A rate is the average of a boolean comparison. I left-join first when people with no events must remain in the report as 0.

#### Example

A month has one approved transaction of 100 and one declined transaction of 50. The total count is 2 and the total amount is 150. The approved count is 1 and the approved amount is 100.

---

## 2. How do you return two different rankings in one result?

### Answer

Write each ranking as its own query and stack them.

- One select finds the user with the most ratings. `ORDER BY COUNT(*) DESC, name LIMIT 1`.
- The other select finds the movie with the highest average in February 2020. `ORDER BY AVG(rating) DESC, title LIMIT 1`.
- `UNION ALL` keeps both rows in that order.
- `LIMIT` applies to each select separately when each select is parenthesized, which is the safe way to write this.
- A single `ORDER BY` cannot express two unrelated contests.

### Interview

When the result is two unrelated one-row answers, I write two selects and combine them with `UNION ALL`. Each select has its own order and its own `LIMIT 1`, including the tie-break column. One grouped query cannot rank users and movies at the same time.

#### Example

The first row is the user who rated the most films, name breaking the tie. The second row is the film with the best February average, title breaking the tie.
