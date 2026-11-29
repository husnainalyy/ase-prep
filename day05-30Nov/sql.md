# Day 5 — SQL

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

## 1. Count the total number of employees.

### Answer

`COUNT` returns how many rows match. `COUNT(*)` counts every row in the result.

- `SELECT COUNT(*) FROM Employees` counts the whole table because there is no `WHERE`.
- The star means rows, so a row is counted even if some of its columns are empty.
- `COUNT(salary)` counts rows where salary is not `NULL`. It skips missing salaries.
- `COUNT(DISTINCT department_id)` would count different department ids, not employees. This table has 4 departments.
- On this table every salary is filled in, so `COUNT(*)` and `COUNT(salary)` both return 7.

### Interview

I count rows with `SELECT COUNT(*) FROM Employees`. That returns 7. `COUNT(*)` counts every row. `COUNT(salary)` skips rows whose salary is `NULL`. On this table there is no empty salary, so both return 7.

#### Example

```sql
SELECT COUNT(*)
FROM Employees;
```

| COUNT(\*) |
| --------- |
| 7         |

---

## 2. Calculate the average employee salary.

### Answer

`AVG` adds the values in a column and divides by how many values it used.

- `SELECT AVG(salary) FROM Employees` averages every salary because there is no `WHERE`.
- `AVG` skips `NULL`. A missing salary is left out of the sum and left out of the count. It is not treated as 0.
- The seven salaries add up to 398000. Dividing by 7 gives 56857.14.
- `AVG` returns a single number, not a row for each employee.
- Add `WHERE` to average one group, such as `WHERE department_id = 10`.

### Interview

I use `SELECT AVG(salary) FROM Employees`. The salaries add up to 398000, and there are 7 employees, so the average is about 56857. `AVG` ignores `NULL`, so a missing salary would not be counted as zero.

#### Example

```sql
SELECT AVG(salary)
FROM Employees;
```

| AVG(salary) |
| ----------- |
| 56857.14    |

---

## Practice

Solve these yourself. Interviewers ask them as soon as you know `COUNT` and `AVG`. Use `Employees(employee_id, name, salary, department_id)`.

### Task 1. How many employees earn more than 50,000?

```sql
SELECT COUNT(*)
FROM employees
WHERE salary > 50000;
```

### Task 2. The average salary of department 20.

```sql
SELECT AVG(salary)
FROM employees
WHERE department_id = 20;
```

### Task 3. How many employees have a name that ends with a?

```sql
SELECT COUNT(*)
FROM employees
WHERE name LIKE "%a";
```
