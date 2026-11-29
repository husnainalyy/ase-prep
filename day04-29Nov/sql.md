# Day 4 — SQL

**Topic:** Basic SELECT Queries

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

## 1. Retrieve employees whose department IDs are in a given list.

### Answer

`IN` keeps a row when the column matches any value in a list. It is the short form of several `OR` tests.

- `WHERE department_id IN (10, 20)` keeps department 10 and department 20.
- The same test written out is `department_id = 10 OR department_id = 20`.
- A department that is not in the list is dropped. Here 30 and 40 are dropped.
- The list goes inside parentheses, and the values are separated by commas.
- On this table Ali, Bilal, Alina, Sara, and Usman pass. Hassan and Hina do not.

### Interview

I use `IN` for a list of allowed values: `SELECT * FROM Employees WHERE department_id IN (10, 20)`. That is the same as checking 10 or 20. The result is Ali, Bilal, Alina, Sara, and Usman.

#### Example

```sql
SELECT *
FROM Employees
WHERE department_id IN (10, 20);
```

| employee_id | name  | salary | department_id |
| ----------- | ----- | ------ | ------------- |
| 1           | Ali   | 40000  | 10            |
| 2           | Bilal | 60000  | 20            |
| 3           | Alina | 75000  | 10            |
| 5           | Sara  | 90000  | 20            |
| 6           | Usman | 55000  | 10            |

---

## 2. Retrieve the first six records from a table.

### Answer

`LIMIT` stops the result after a set number of rows. `LIMIT 6` returns six rows and leaves the rest out.

- `LIMIT` comes at the end of the query, after `WHERE` and `ORDER BY` if those are present.
- There is no `WHERE` here, so every row is eligible, and only the first six are returned.
- On this table Hina is the seventh row, so she is left out.
- Without `ORDER BY`, the database chooses which rows count as first. Add `ORDER BY` when "first" must mean a real order, such as the six highest salaries.
- `LIMIT` is the MySQL form. SQL Server writes `SELECT TOP 6`, and standard SQL can write `FETCH FIRST 6 ROWS ONLY`.

### Interview

In MySQL I cap the result with `LIMIT`: `SELECT * FROM Employees LIMIT 6`. That returns six rows. If I need a defined order, I add `ORDER BY` before `LIMIT`. On this table the seventh employee, Hina, is left out.

#### Example

```sql
SELECT *
FROM Employees
LIMIT 6;
```

| employee_id | name   | salary | department_id |
| ----------- | ------ | ------ | ------------- |
| 1           | Ali    | 40000  | 10            |
| 2           | Bilal  | 60000  | 20            |
| 3           | Alina  | 75000  | 10            |
| 4           | Hassan | 30000  | 30            |
| 5           | Sara   | 90000  | 20            |
| 6           | Usman  | 55000  | 10            |

---

## 3. Retrieve employees in descending order of salary.

### Answer

`ORDER BY` sorts the rows. `DESC` sorts from high to low.

- `ORDER BY salary DESC` puts the largest salary first.
- `ASC` sorts from low to high. If you write neither word, the sort is ascending, so say `DESC` when you want the largest first.
- Sorting does not remove rows. Every employee is still in the result.
- The sort is applied to the rows that passed `WHERE`. This query has no `WHERE`, so all seven are sorted.
- On this table Sara is first at 90000 and Hassan is last at 30000.

### Interview

I sort with `ORDER BY` and use `DESC` for high to low: `SELECT * FROM Employees ORDER BY salary DESC`. Sara comes first and Hassan comes last. Leaving out `DESC` would put the smallest salary first.

#### Example

```sql
SELECT *
FROM Employees
ORDER BY salary DESC;
```

| employee_id | name   | salary | department_id |
| ----------- | ------ | ------ | ------------- |
| 5           | Sara   | 90000  | 20            |
| 3           | Alina  | 75000  | 10            |
| 2           | Bilal  | 60000  | 20            |
| 6           | Usman  | 55000  | 10            |
| 7           | Hina   | 48000  | 40            |
| 1           | Ali    | 40000  | 10            |
| 4           | Hassan | 30000  | 30            |

---

## Practice

Solve these yourself on the table above. Interviewers ask them with `WHERE`, `IN`, `LIKE`, `ORDER BY`, and `LIMIT`.

### Task 1. Employees in department 10 or department 30 who earn more than 50,000.

```sql
SELECT *
FROM employees
WHERE salary > 50000
   AND department_id IN (10,30);
```

### Task 2. Employees whose names start with A, highest salary first.

```sql
SELECT *
FROM employees
WHERE name LIKE "A%"
   ORDER BY salary DESC;
```

### Task 3. The three lowest-paid employees.

```sql
SELECT *
FROM employees
ORDER BY salary
LIMIT 3;
```
