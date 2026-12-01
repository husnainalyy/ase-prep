# Day 6 — SQL

**Topic:** Aggregate Functions

Use this table for the queries below.

| employee_id | name   | salary | department_id |
| ----------- | ------ | ------ | ------------- |
| 1           | Ali    | 40000  | 10            |
| 2           | Bilal  | 60000  | 20            |
| 3           | Alina  | 75000  | 10            |
| 4           | Hassan | 30000  | 30            |
| 5           | Sara   | 90000  | 20            |
| 6           | Usman  | 55000  | 10            |
| 7           | Hina   | 48000  | 40            |

---

## 1. Find the maximum salary.

### Answer

`MAX` returns the largest value in a column.

- `SELECT MAX(salary) FROM Employees` checks every salary because there is no `WHERE`.
- The result is one number, not the whole employee row. On this table the number is 90000. Sara is the person who has it.
- `MAX` skips `NULL`. A missing salary is ignored.
- If two employees share the largest salary, `MAX` still returns that salary once.
- Add `WHERE` to limit the rows first, such as the maximum inside one department.

### Interview

I use `SELECT MAX(salary) FROM Employees`. That returns 90000, which is Sara's salary. `MAX` returns the value, not the rest of the row, and it ignores `NULL`.

#### Example

```sql
SELECT MAX(salary)
FROM Employees;
```

| MAX(salary) |
| ----------- |
| 90000       |

---

## 2. Find the minimum salary.

### Answer

`MIN` returns the smallest value in a column.

- `SELECT MIN(salary) FROM Employees` checks every salary because there is no `WHERE`.
- The result is one number. On this table it is 30000. Hassan is the person who has it.
- `MIN` skips `NULL`. An empty salary is not treated as zero, so it cannot become the minimum by accident.
- `MIN` and `MAX` can both appear in the same query when the question asks for the range.
- Add `WHERE` when the smallest value should come from only some of the rows.

### Interview

I use `SELECT MIN(salary) FROM Employees`. That returns 30000, which is Hassan's salary. Like `MAX`, it returns the value rather than the whole row, and it ignores `NULL`.

#### Example

```sql
SELECT MIN(salary)
FROM Employees;
```

| MIN(salary) |
| ----------- |
| 30000       |

---

## 3. Take MAX and MIN inside each group.

### Answer

`GROUP BY` makes one row per group. `MAX` and `MIN` then run inside that group, not across the whole table.

- `GROUP BY department_id` with `MAX(salary)` returns the largest salary in each department. Department 10 is 75000. Department 20 is 90000.
- `MIN(salary)` in the same query returns the smallest salary in that department. Department 10 is 40000. Department 20 is 60000.
- A player’s first date is `MIN(event_date)` with `GROUP BY player_id`. One player, one earliest date.
- A user’s latest time is `MAX(time_stamp)` with `GROUP BY user_id`.
- `WHERE` drops rows before the groups are built. A year test belongs there when only that year should enter the `MAX`.

`YEAR` reads the year out of a date or a timestamp. `YEAR('2020-11-02')` is 2020.

Logins:

| user_id | time_stamp          |
| ------- | ------------------- |
| 1       | 2020-03-01 09:00:00 |
| 1       | 2020-11-02 18:00:00 |
| 1       | 2019-12-31 23:00:00 |
| 2       | 2020-01-05 10:00:00 |

### Interview

Per group I write `GROUP BY`, then `MAX` or `MIN` of the column. The highest salary in each department is `MAX(salary)` grouped by `department_id`. For a latest login in 2020 I filter with `WHERE YEAR(time_stamp) = 2020`, then `MAX(time_stamp)` grouped by `user_id`.

#### Example

```sql
SELECT department_id,
       MAX(salary) AS highest,
       MIN(salary) AS lowest
FROM Employees
GROUP BY department_id;
```

| department_id | highest | lowest |
| ------------- | ------- | ------ |
| 10            | 75000   | 40000  |
| 20            | 90000   | 60000  |
| 30            | 30000   | 30000  |
| 40            | 48000   | 48000  |

```sql
SELECT user_id, MAX(time_stamp) AS last_login
FROM Logins
WHERE YEAR(time_stamp) = 2020
GROUP BY user_id;
```

| user_id | last_login          |
| ------- | ------------------- |
| 1       | 2020-11-02 18:00:00 |
| 2       | 2020-01-05 10:00:00 |

---

## 4. Sum a difference, and count different values per group.

### Answer

Two numeric columns can be subtracted on each row. `SUM` then adds those differences inside a group.

- Time spent on a row is `out_time - in_time`.
- `GROUP BY event_day, emp_id` makes one row per employee per day. `SUM(out_time - in_time)` is that person’s total for that day.
- On the attendance table below, Ali has two rows on 1 January. Each is 3 hours, so the day total is 6. His 2 January row is 4 hours.
- `COUNT(DISTINCT subject)` counts different values inside the group. A repeated subject is counted once.
- Ali teaches Math twice and Physics once, so he has 2 subjects. Sara teaches Math once, so she has 1.

Attendance:

| emp_id | event_day  | in_time | out_time |
| ------ | ---------- | ------- | -------- |
| 1      | 2020-01-01 | 1       | 4        |
| 1      | 2020-01-01 | 5       | 8        |
| 1      | 2020-01-02 | 2       | 6        |

Classes:

| teacher | subject |
| ------- | ------- |
| Ali     | Math    |
| Ali     | Math    |
| Ali     | Physics |
| Sara    | Math    |

### Interview

I subtract on the row, then `SUM` inside the group: `SUM(out_time - in_time)` grouped by the day and the employee. I count different values with `COUNT(DISTINCT subject)` grouped by the teacher. A repeated subject counts once.

#### Example

```sql
SELECT event_day, emp_id, SUM(out_time - in_time) AS hours
FROM Attendance
GROUP BY event_day, emp_id;
```

| event_day  | emp_id | hours |
| ---------- | ------ | ----- |
| 2020-01-01 | 1      | 6     |
| 2020-01-02 | 1      | 4     |

```sql
SELECT teacher, COUNT(DISTINCT subject) AS subjects
FROM Classes
GROUP BY teacher;
```

| teacher | subjects |
| ------- | -------- |
| Ali     | 2        |
| Sara    | 1        |

---

## Practice

Solve these yourself. Interviewers ask them with `MAX` and `MIN`. Use `Employees(employee_id, name, salary, department_id)`.

### Task 1. The highest salary in department 10.

```sql

```

### Task 2. The lowest salary among employees in department 10 or department 20.

```sql

```

### Task 3. The difference between the highest salary and the lowest salary in the company.

```sql

```

---

## LeetCode

The words above are enough for these four. Write each query yourself, then paste it into LeetCode and choose MySQL.

### 1. 511. Game Play Analysis I

Easy. `Activity(player_id, device_id, event_date, games_played)`. For each player, return the date of their first login.

```sql

```

### 2. 1890. The Latest Login in 2020

Easy. `Logins(user_id, time_stamp)`. For each user, return the latest login during 2020.

```sql

```

### 3. 1741. Find Total Time Spent by Each Employee

Easy. `Employees(emp_id, event_day, in_time, out_time)`. Time spent on a row is `out_time - in_time`. Return the total time for each employee on each day.

```sql

```

### 4. 2356. Number of Unique Subjects Taught by Each Teacher

Easy. `Teacher(teacher_id, subject_id, dept_id)`. For each teacher, count how many different subjects they teach.

```sql

```
