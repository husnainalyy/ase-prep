# Day 3 — SQL

**Topic:** Basic SELECT Queries

Use this table for the queries below.

| employee_id | name   | salary |
| ----------- | ------ | ------ |
| 1           | Ali    | 40000  |
| 2           | Bilal  | 60000  |
| 3           | Alina  | 75000  |
| 4           | Hassan | 30000  |
| 5           | Sara   | 90000  |

---

## 1. Find employees whose names contain Ali.

### Answer

`LIKE '%Ali%'` matches the letters Ali anywhere in the name: at the start, in the middle, or at the end.

- `%` stands for any characters, including none. One `%` on each side means "Ali" can sit anywhere.
- `WHERE name LIKE '%Ali%'` is the filter.
- On a typical MySQL collation this ignores case, so `ali` inside a name matches too.
- Ali matches because the whole name is Ali. Alina matches because it begins with Ali.
- Bilal does not match. Those letters are b-i-l-a-l, which never forms a-l-i in a row.

### Interview

I use `LIKE` with a percent sign on both sides: `SELECT * FROM Employees WHERE name LIKE '%Ali%'`. That finds Ali anywhere inside the name. On this table the result is Ali and Alina.

#### Example

```sql
SELECT *
FROM Employees
WHERE name LIKE '%Ali%';
```

| employee_id | name  | salary |
| ----------- | ----- | ------ |
| 1           | Ali   | 40000  |
| 3           | Alina | 75000  |

---

## 2. Retrieve employees whose salaries are between 40,000 and 80,000.

### Answer

`BETWEEN` keeps values from the low number through the high number. Both ends count.

- `WHERE salary BETWEEN 40000 AND 80000` is the same test as `salary >= 40000 AND salary <= 80000`.
- 40000 is included. 80000 would be included. 39999 and 80001 are not.
- Write the smaller number first.
- Do not put quotes around the numbers.
- On this table Ali, Bilal, and Alina pass. Hassan is below the range. Sara is above it.

### Interview

I filter the range with `BETWEEN`: `SELECT * FROM Employees WHERE salary BETWEEN 40000 AND 80000`. Both 40000 and 80000 are included. The result is Ali, Bilal, and Alina.

#### Example

```sql
SELECT *
FROM Employees
WHERE salary BETWEEN 40000 AND 80000;
```

| employee_id | name  | salary |
| ----------- | ----- | ------ |
| 1           | Ali   | 40000  |
| 2           | Bilal | 60000  |
| 3           | Alina | 75000  |

---

## 3. Label a row with CASE.

### Answer

`CASE` adds a label to every row. It does not drop rows. `WHERE` is what drops rows.

- `WHEN` is a test. `THEN` is the label when that test is true.
- The tests run from top to bottom. The first true test wins, and the later tests are skipped.
- `ELSE` covers every row that failed the tests above it.
- `END` closes the `CASE`. `AS band` names the new column.
- A salary of 90000 matches `>= 60000` first, so it is High. It never reaches the Mid test.
- A salary of 55000 fails the High test and passes the Mid test.
- Hassan is 30000. He fails both tests, so `ELSE` labels him Low.

### Interview

I label rows with `CASE`: High from 60000 up, Mid from 40000 up, and Low for the rest. The first true `WHEN` wins. On this table Sara and Alina and Bilal are High, Ali is Mid, and Hassan is Low.

#### Example

```sql
SELECT name,
       CASE
           WHEN salary >= 60000 THEN 'High'
           WHEN salary >= 40000 THEN 'Mid'
           ELSE 'Low'
       END AS band
FROM Employees;
```

| name   | band |
| ------ | ---- |
| Ali    | Mid  |
| Bilal  | High |
| Alina  | High |
| Hassan | Low  |
| Sara   | High |

The same shape answers a yes-or-no question. One `WHEN` holds the test, `THEN` is `Yes`, and `ELSE` is `No`.

---

## 4. Find an odd id with MOD, and reject a pattern with NOT LIKE.

### Answer

`MOD` is the remainder after division. `NOT LIKE` keeps text that fails a pattern.

- `MOD(employee_id, 2)` divides the id by 2 and keeps the remainder. An odd id has remainder 1. An even id has remainder 0.
- `MOD(employee_id, 2) = 1` keeps Ali, Alina, and Sara. Bilal is 2 and Hassan is 4, so they are even.
- `NOT LIKE 'A%'` keeps names that do not start with A. Ali and Alina fail it. Hassan, Bilal, and Sara pass it.
- `AND` can join the two tests. The id is odd and the name does not start with A. On this table that is Sara.
- `ORDER BY employee_id` then lists the rows from id 1 upward.

### Interview

An odd id is `MOD(employee_id, 2) = 1`. A name that must not start with A is `name NOT LIKE 'A%'`. I join them with `AND` when both have to be true. Sara is the only row that passes both.

#### Example

```sql
SELECT name
FROM Employees
WHERE MOD(employee_id, 2) = 1
  AND name NOT LIKE 'A%';
```

| name |
| ---- |
| Sara |

---

## 5. Stack two results with UNION.

### Answer

`UNION` runs two selects and stacks their rows into one result. Both selects need the same number of columns, in the same order.

- Each select has its own `WHERE`. The first keeps salaries above 80000. The second keeps salaries below 40000.
- Sara comes from the first select. Hassan comes from the second.
- `UNION` keeps one copy if the same row appears in both selects.
- `UNION ALL` keeps every copy, including duplicates.
- An empty cell is `NULL`. `WHERE price IS NOT NULL` drops those cells before they enter the stack. `IS NULL` would keep only the empty ones.

### Interview

I stack two selects with `UNION` when the rows come from two different tests. Both selects list the same columns. `UNION` removes a duplicated row. `UNION ALL` keeps it. I use `IS NOT NULL` when an empty value should stay out of the stack.

#### Example

```sql
SELECT name, salary
FROM Employees
WHERE salary > 80000
UNION
SELECT name, salary
FROM Employees
WHERE salary < 40000;
```

| name   | salary |
| ------ | ------ |
| Sara   | 90000  |
| Hassan | 30000  |

---

## 6. Count rows with COUNT and COUNT DISTINCT.

### Answer

`COUNT` returns how many rows match. The result is one number.

- `COUNT(*)` counts rows. With no `WHERE`, this table has 5 employees.
- `WHERE salary > 50000` runs first. `COUNT(*)` then counts the rows that remain: Bilal, Alina, and Sara, so the count is 3.
- `COUNT(DISTINCT salary)` counts different salaries. Five different salaries give 5.
- If two people shared a salary, `COUNT(*)` would still count both people, and `COUNT(DISTINCT salary)` would count that salary once.
- `AS` names the number, so the header is `people` or `different_salaries` instead of `COUNT(*)`.

### Interview

I count rows with `COUNT(*)`. I count different values with `COUNT(DISTINCT salary)`. A filter goes in `WHERE` before the count. On this table, salaries above 50000 give 3 people, and the five salaries are all different.

#### Example

```sql
SELECT COUNT(*) AS people
FROM Employees
WHERE salary > 50000;
```

| people |
| ------ |
| 3      |

```sql
SELECT COUNT(DISTINCT salary) AS different_salaries
FROM Employees;
```

| different_salaries |
| ------------------ |
| 5                  |

---

## LeetCode

The words above are enough for these four. Write each query yourself, then paste it into LeetCode and choose MySQL.

### 1. 610. Triangle Judgement

Easy. `Triangle(x, y, z)`. Return the three sides, and `Yes` or `No` for whether those sides form a triangle.

```sql

```

### 2. 1873. Calculate Special Bonus

Easy. `Employees(employee_id, name, salary)`. The bonus equals the salary when the id is odd and the name does not start with `M`. Otherwise the bonus is 0. Sort by `employee_id`.

```sql

```

### 3. 1795. Rearrange Products Table

Easy. `Products(product_id, store1, store2, store3)`. Turn the three store columns into rows of product id, store, and price. Leave out a store whose price is empty.

```sql

```

### 4. 2082. The Number of Rich Customers

Easy. `Store(bill_id, customer_id, amount)`. Count how many different customers have at least one bill strictly above 500.

```sql

```
