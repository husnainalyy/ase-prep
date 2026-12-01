# Day 7 — DBMS

**Topic:** GROUP BY

---

## 1. Difference between WHERE and HAVING.

### Answer

`WHERE` filters rows before any group is built. `HAVING` filters the groups after the aggregate has run.

- `WHERE salary > 50000` drops Hassan before anyone is counted.
- `HAVING COUNT(*) >= 5` looks at a finished group and keeps or drops that whole group.
- A column in `WHERE` is a real column. An aggregate in `WHERE` is rejected.
- `HAVING` can use `COUNT`, `SUM`, `AVG`, `MIN`, and `MAX`.
- Both can appear in one query. The row filter runs first.

### Interview

`WHERE` decides which rows enter the groups. `HAVING` decides which groups survive. I filter a salary with `WHERE` and a department size with `HAVING COUNT(*)`. Aggregates are legal in `HAVING` and rejected in `WHERE`.

#### Example

```sql
SELECT department_id, COUNT(*) AS employees
FROM Employees
WHERE salary > 50000
GROUP BY department_id
HAVING COUNT(*) >= 2;
```

Departments are built only from people above 50000. A department stays only when at least two of those people exist.

---

## 2. Difference between GROUP BY and ORDER BY.

### Answer

`GROUP BY` collapses rows. `ORDER BY` only sorts them.

- `GROUP BY department_id` returns one row per department.
- The select list then holds the grouped column or an aggregate.
- `ORDER BY salary DESC` returns every employee, highest salary first.
- A query can group and then sort the groups: `ORDER BY` comes after `GROUP BY`.
- Sorting does not change how many rows come back. Grouping does.

### Interview

`GROUP BY` reduces many rows to one row per group and is how counts and totals are computed per department. `ORDER BY` arranges rows and does not combine them. When both are present, the groups are built first and then sorted.

#### Example

```sql
SELECT department_id, AVG(salary) AS avg_pay
FROM Employees
GROUP BY department_id
ORDER BY avg_pay DESC;
```

Each department is one row. The sort puts the richest department on top.

---

## 3. Difference between DISTINCT and GROUP BY.

### Answer

Both can remove repeated values. They are used for different jobs.

- `SELECT DISTINCT city` returns each city once and computes nothing.
- `GROUP BY city` also returns each city once, and it is the place where `COUNT` and `SUM` belong.
- `COUNT(DISTINCT subject_id)` counts different values inside one group.
- Use `DISTINCT` when the only goal is a unique list. Use `GROUP BY` when each unique value needs a number attached.

### Interview

`DISTINCT` removes duplicate rows from the result. `GROUP BY` builds groups so an aggregate can run inside each one. I use `DISTINCT` for a list of authors. I use `GROUP BY` plus `COUNT` for how many articles each author has. `COUNT(DISTINCT ...)` is the mix: count the different values inside a group.

#### Example

```sql
SELECT teacher_id, COUNT(DISTINCT subject_id) AS subjects
FROM Teacher
GROUP BY teacher_id;
```

Each teacher is one row. The count ignores a subject the teacher teaches twice.
