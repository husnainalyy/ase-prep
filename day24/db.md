# Day 24 — DBMS

**Topic:** Pairs and continuous ranges

---

## 1. How do you treat a pair as the same in either order?

### Answer

Store the two ids in a fixed order before you group.

- `LEAST(from_id, to_id)` is the smaller id.
- `GREATEST(from_id, to_id)` is the larger id.
- Group by those two expressions.
- `COUNT(*)` is the number of calls and `SUM(duration)` is the total time.
- Grouping by `from_id, to_id` alone would split a conversation into two directions.

### Interview

A call from A to B is the same pair as a call from B to A. I group by `LEAST` and `GREATEST` of the two ids so both directions land in one group, then I count the calls and sum the duration.

#### Example

A 10-second call from 1 to 2 and a 20-second call from 2 to 1 become one pair, person 1 and person 2, with 2 calls and 30 seconds.

---

## 2. How do you find a continuous run of ids or dates?

### Answer

Subtract a row number from the value. Inside a run with no gaps, the difference stays constant.

- `log_id - ROW_NUMBER() OVER (ORDER BY log_id)` is the island key.
- `MIN(log_id)` and `MAX(log_id)` per island are the start and end.
- A gap changes the difference, which starts a new island.
- Consecutive login dates use the same trick: `date - row_number` is constant across a run of days.
- A run of five active days is an island whose count is at least 5.

### Interview

I subtract the row number from the id or the date. Rows in a continuous run share that difference, and a gap changes it. Grouping by the difference gives each island, and min and max are its ends. That finds both continuous log ids and five logins on consecutive days.

#### Example

Ids 1, 2, 3, 7, 8 form two islands. 1, 2, 3 share one difference. 7 and 8 share another. The reported ranges are 1 to 3 and 7 to 8.
