# Day 6 — SQL

**Topic:** MAX, MIN, and groups

The theory below is the whole toolset for today. The LeetCode problems come after it.

---

## Theory

### MAX and MIN

`MAX` returns the largest value in a column. `MIN` returns the smallest.

- Each one returns a single value, not the rest of the row.
- Both skip `NULL`. An empty cell is ignored, so it cannot become the minimum by being treated as zero.
- If two rows share the extreme value, the function still returns that value once.
- `WHERE` limits the rows first. The function then sees only the rows that passed.
- Both can appear in the same `SELECT` when the question asks for the high value and the low value.
- The difference between them is `MAX(salary) - MIN(salary)`.

```sql
MAX(salary)
MIN(salary)
```

### Per group

With `GROUP BY`, `MAX` and `MIN` run inside each group.

- `GROUP BY player_id` with `MIN(event_date)` is each player's earliest date.
- `GROUP BY user_id` with `MAX(time_stamp)` is each user's latest time.
- The grouped column and the aggregate are what the `SELECT` may show.

### YEAR

`YEAR` reads the year out of a date or a timestamp. `YEAR('2020-11-02')` is the number 2020.

- A year limit belongs in `WHERE`, so only that year reaches `MAX` or `MIN`.
- `MONTH` reads the month as a number. `DAY` reads the day as a number.

```sql
WHERE YEAR(time_stamp) = 2020
```

### A difference, then SUM

Two numeric columns can be subtracted on each row. `out_time - in_time` is the time spent on that row.

- `SUM` of that difference adds the row totals.
- `GROUP BY event_day, emp_id` makes the sum restart for each employee on each day.
- The subtraction happens per row. The `SUM` happens per group.

```sql
SUM(out_time - in_time)
```

### Different values inside a group

`COUNT(DISTINCT column)` counts different values inside the current group.

- A subject taught twice by the same teacher counts once.
- `GROUP BY teacher_id` makes one row per teacher, and the distinct count belongs to that teacher.

```sql
COUNT(DISTINCT subject_id)
```

---

## LeetCode

The theory above is enough for these four. Write each query yourself, then paste it into LeetCode and choose MySQL.

### 1. 511. Game Play Analysis I

Easy. `Activity(player_id, device_id, event_date, games_played)`. For each player, return the date of their first login.

```sql
SELECT player_id,
    MIN(event_date)AS first_login
FROM Activity
GROUP BY player_id;
```

### 2. 1890. The Latest Login in 2020

Easy. `Logins(user_id, time_stamp)`. For each user, return the latest login during 2020.

```sql
SELECT user_id,
    MAX(time_stamp) AS last_stamp
FROM Logins
WHERE YEAR(time_stamp) = 2020
GROUP BY user_id;
```

### 3. 1741. Find Total Time Spent by Each Employee

Easy. `Employees(emp_id, event_day, in_time, out_time)`. Time spent on a row is `out_time - in_time`. Return the total time for each employee on each day.

```sql
SELECT
    event_day AS day,
    emp_id,
    SUM(out_time - in_time) AS total_time
FROM Employees
GROUP BY event_day, emp_id;
```

### 4. 2356. Number of Unique Subjects Taught by Each Teacher

Easy. `Teacher(teacher_id, subject_id, dept_id)`. For each teacher, count how many different subjects they teach.

```sql
SELECT
    teacher_id,
    COUNT(DISTINCT subject_id) AS cnt
FROM Teacher
GROUP BY teacher_id;
```
