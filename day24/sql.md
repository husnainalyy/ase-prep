# Day 24 — SQL

**Topic:** Pairs, teams, and islands

A call from 1 to 2 is the same pair as a call from 2 to 1. Store the pair as `LEAST(from_id, to_id)` and `GREATEST(from_id, to_id)`, then count and sum the duration.

A salary team exists only when at least two people share the salary. `DENSE_RANK() OVER (ORDER BY salary)` numbers the teams after you drop the salaries with one person.

Five logins on consecutive days: take distinct dates, number them, and subtract. Inside a real run, `date - row_number` stays the same. The same subtraction finds the start and end of a continuous id range: `log_id - ROW_NUMBER() OVER (ORDER BY log_id)`.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 58 easy, 40 medium.

### 1. 1699. Number of Calls Between Two Persons

Med. `Calls(from_id, to_id, duration)`. A call from 1 to 2 is the same pair as a call from 2 to 1. Put the smaller id first with `LEAST` and `GREATEST`, then `COUNT(*)` and `SUM(duration)` per pair.

```sql

```

### 2. 1875. Group Employees of the Same Salary

Med. `Employees(employee_id, name, salary)`. A salary team has at least two people. Return those people with a team id. The team id is `DENSE_RANK` of the salary. Drop salaries that appear once.

```sql

```

### 3. 1454. Active Users

Med. An active user has 5 or more logins in a row on consecutive days. Find each user's distinct login dates, number those dates, and compare the date with the number. Dates in a true run share the same `date - row number`.

```sql

```

### 4. 1285. Find the Start and End Number of Continuous Ranges

Med. `Logs(log_id)`. The ids form islands. A continuous range is a run of ids with no gap. Number the rows and subtract: `log_id - ROW_NUMBER()` is constant inside one island. `MIN` and `MAX` of `log_id` per island.

```sql

```
