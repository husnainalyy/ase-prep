# Day 19 — DBMS

**Topic:** Window functions

---

## 1. What is a window function?

### Answer

A window function computes a value across related rows and does not collapse those rows.

- `GROUP BY` turns 10 rows into 2. A window keeps all 10 and adds a column.
- `OVER ()` is the window. `PARTITION BY player_id` restarts it per player.
- `ORDER BY event_date` inside `OVER` makes the window move forward in time.
- `SUM(...) OVER (PARTITION BY player_id ORDER BY event_date)` is the running total of games.
- `DENSE_RANK() OVER (ORDER BY score DESC)` numbers scores. Ties share a rank, and the next rank does not skip.

### Interview

A window function adds a calculation without collapsing the rows, which is the difference from `GROUP BY`. `PARTITION BY` is the group, and `ORDER BY` inside `OVER` is the direction of a running total or a rank. `DENSE_RANK` gives ties the same number and continues with the next integer. `RANK` would skip.

#### Example

A player plays 5 games, then 6. The running column is 5 on the first date and 11 on the second. Both activity rows stay in the result.

---

## 2. Difference between RANK and DENSE_RANK.

### Answer

Both give the same number to tied rows. They disagree about the number that follows a tie.

- Scores 100, 90, 90, 80.
- `RANK` produces 1, 2, 2, 4. The next rank skips the hole.
- `DENSE_RANK` produces 1, 2, 2, 3. The next rank is the next integer.
- LeetCode's Rank Scores problem wants dense rank.
- `ROW_NUMBER` never ties. It assigns a unique number even when the scores are equal, and the winner of a tie is arbitrary unless a second sort column is added.

### Interview

`RANK` skips numbers after a tie. `DENSE_RANK` does not. For scores, the required output is dense: a two-way tie for second place is followed by third, not fourth. I add a second column in `ORDER BY` only when a tie must be broken the same way every time. `ROW_NUMBER` is the one to use when I need exactly one row per group.

#### Example

Two employees on 90000. Dense rank lists both as 1, and the next salary is 2. Rank would list the next salary as 3.
