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

## 3. Add a column with SUM.

### Answer

`SUM` adds the values in a column and returns one number.

- `SUM(salary)` on this table is 398000. That is every salary added together.
- `SUM` skips `NULL`. A missing salary is left out. It is not added as 0.
- `WHERE` runs first. `SUM(salary)` with `WHERE department_id = 10` adds Ali, Alina, and Usman: 40000 + 75000 + 55000 = 170000.
- `SUM` of two columns multiplied, such as `SUM(item_count * order_occurrences)`, adds a product from each row. That is the total items when each row is a count and how many times it happened.
- Divide one `SUM` by another `SUM` when the question asks for a weighted mean: total items divided by total orders.

### Interview

I add a column with `SELECT SUM(salary) FROM Employees`. The total is 398000. A filter in `WHERE` adds only the rows that pass. Department 10 adds up to 170000.

#### Example

```sql
SELECT SUM(salary) AS total_pay
FROM Employees
WHERE department_id = 10;
```

| total_pay |
| --------- |
| 170000    |

---

## 4. Round a result with ROUND.

### Answer

`ROUND` shortens a number to a set number of decimal places.

- The second argument is how many digits stay after the decimal point. `ROUND(number, 2)` keeps two digits.
- The average salary is 56857.1428.... `ROUND(AVG(salary), 2)` returns 56857.14.
- `ROUND(number, 0)` keeps no decimal digits.
- A percentage uses the same function. Compute the share, multiply by 100, then round.

### Interview

I round with `ROUND(AVG(salary), 2)`. The 2 means two decimal places, so the average comes back as 56857.14.

#### Example

```sql
SELECT ROUND(AVG(salary), 2) AS average_pay
FROM Employees;
```

| average_pay |
| ----------- |
| 56857.14    |

---

## 5. Turn a yes-or-no test into a percentage.

### Answer

In MySQL a comparison used as a number is 1 when it is true and 0 when it is false. `AVG` of those ones and zeros is the share of rows that passed.

- `salary > 50000` is 1 for Bilal, Alina, Sara, and Usman. It is 0 for Ali, Hassan, and Hina.
- `AVG(salary > 50000)` is 4 divided by 7, about 0.5714.
- Multiply by 100 to get a percentage: about 57.14.
- `ROUND(100 * AVG(salary > 50000), 2)` returns 57.14.
- The same shape answers "what percent of the dates are equal": average the test `order_date = customer_pref_delivery_date`, multiply by 100, and round to 2 places.

### Interview

A percentage is an average of a yes-or-no test. `ROUND(100 * AVG(salary > 50000), 2)` is the percent of employees above 50000. Four of the seven pass, so the result is 57.14.

#### Example

```sql
SELECT ROUND(100 * AVG(salary > 50000), 2) AS high_pay_percent
FROM Employees;
```

| high_pay_percent |
| ---------------- |
| 57.14            |

---

## 6. Make one row per group with GROUP BY.

### Answer

`GROUP BY` collapses rows that share a value into one result row. Aggregates then run inside each group.

- `GROUP BY department_id` makes one row for 10, one for 20, one for 30, and one for 40.
- `COUNT(*)` inside that query counts the people in the department. Department 10 has Ali, Alina, and Usman, so the count is 3.
- `SUM(salary)` and `AVG(salary)` also reset for each department. Department 20 is Bilal plus Sara, so the sum is 150000 and the average is 75000.
- `COUNT(DISTINCT salary)` counts different salaries inside the group. Here every salary is different, so it matches `COUNT(*)`.
- Every column in the `SELECT` is either in the `GROUP BY` or inside `COUNT`, `SUM`, `AVG`, `MIN`, or `MAX`.
- `WHERE` drops rows before the groups are built. `ORDER BY` sorts the finished groups.

### Interview

I use `GROUP BY department_id` when the question wants one row per department. `COUNT(*)` counts the people in that department, and `SUM` or `AVG` runs on that department only. Department 10 comes back as 3 people and 170000 in pay.

#### Example

```sql
SELECT department_id,
       COUNT(*) AS people,
       SUM(salary) AS total_pay
FROM Employees
GROUP BY department_id;
```

| department_id | people | total_pay |
| ------------- | ------ | --------- |
| 10            | 3      | 170000    |
| 20            | 2      | 150000    |
| 30            | 1      | 30000     |
| 40            | 1      | 48000     |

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

---

## LeetCode

The words above are enough for these four. Write each query yourself, then paste it into LeetCode and choose MySQL.

### 1. 1173. Immediate Food Delivery I

Easy. `Delivery` has `order_date` and `customer_pref_delivery_date`. An order is immediate when those two dates are equal. Return the percentage of immediate orders, rounded to 2 places.

```sql

```

### 2. 2985. Calculate Compressed Mean

Easy. Each row is an `item_count` and how many orders had that count. Return the mean number of items per order, rounded to 2 places. The mean is the total items divided by the total orders.

```sql

```

### 3. 1211. Queries Quality and Percentage

Easy. `Queries(query_name, result, position, rating)`. For each query name, return the average of `rating / position`, and the percentage of rows whose rating is under 3. Round both to 2 places.

```sql

```

### 4. 1693. Daily Leads and Partners

Easy. `DailySales(date_id, make_name, lead_id, partner_id)`. For each date and make, count the different leads and the different partners.

```sql

```
