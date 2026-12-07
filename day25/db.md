# Day 25 — DBMS

**Topic:** Averages that a row must beat

---

## 1. How do you compare one event with the average of its type?

### Answer

The average is per type, and a business has several types.

- First average `occurences` grouped by `event_type`.
- Join that average back to every event.
- A row beats its type when its own occurrences are strictly greater than the type average.
- Count those winning rows per business.
- Active means the count is greater than 1. One strong event type is not enough.

### Interview

I compute the average per event type, join it back, and count how many of a business's event types beat their own average. `HAVING` that count greater than 1 returns the active businesses. The average must be by event type, not one average for the whole table.

#### Example

Reviews average 4 occurrences. A business with 6 reviews beats that average. If its only other event is below the average for that event, the business has one win and is not active.

---

## 2. How do you exclude both the maximum and the minimum group?

### Answer

Aggregate first, then compare those aggregates with the largest and smallest of them.

- Count participants per activity.
- The largest count and the smallest count are `MAX` and `MIN` of that subquery.
- Keep activities whose count is strictly between those two.
- If every activity has the same count, the max and the min are equal and nothing is strictly between them. The result is empty, which is correct.
- Do this in a subquery. You cannot take `MAX` of a `COUNT` in the same select without a nested query or a window.

### Interview

I count per activity in a subquery, compute the max and min of those counts, and keep counts strictly between them. Equal counts across every activity leave no row between the max and the min, so the answer is empty.

#### Example

Activities of size 10, 7, and 3 return only the activity of size 7. The 10 and the 3 are the extremes.
