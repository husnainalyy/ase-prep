# Day 1 — SQL

**Topic:** Basic SELECT Queries

Use this table for the queries below.

| employee_id | name   | salary |
| ----------- | ------ | ------ |
| 1           | Ali    | 40000  |
| 2           | Bilal  | 60000  |
| 3           | Sara   | 55000  |
| 4           | Hassan | 30000  |

---

## 1. Retrieve all records from an Employees table.

### Answer

`SELECT *` reads every column of every row. The star means all columns.

- `SELECT` chooses the columns. `*` means do not leave any column out.
- `FROM Employees` names the table to read.
- There is no `WHERE`, so no row is filtered out.
- The result has the same columns as the table: id, name, and salary.
- Use `SELECT *` when you need the whole row. Name the columns when you only need some of them.

### Interview

To get every record, I use `SELECT * FROM Employees`. The star means all columns, and leaving out `WHERE` means all rows. The result is the full table.

#### Example

```sql
SELECT *
FROM Employees;
```

| employee_id | name   | salary |
| ----------- | ------ | ------ |
| 1           | Ali    | 40000  |
| 2           | Bilal  | 60000  |
| 3           | Sara   | 55000  |
| 4           | Hassan | 30000  |

---

## 2. Retrieve only employee names and salaries.

### Answer

Name the columns you want after `SELECT`. The other columns stay in the table, but they are not returned.

- `name, salary` asks for two columns, in that order.
- `employee_id` is not in the list, so it does not appear in the result.
- `FROM Employees` is still required. `SELECT` needs a table.
- There is no `WHERE`, so every employee is included.
- Listing columns is safer than `SELECT *` when a table later gains extra columns.

### Interview

I list the columns instead of using a star: `SELECT name, salary FROM Employees`. Every row comes back, but only those two columns. The id is stored in the table and is left out of this result.

#### Example

```sql
SELECT name, salary
FROM Employees;
```

| name   | salary |
| ------ | ------ |
| Ali    | 40000  |
| Bilal  | 60000  |
| Sara   | 55000  |
| Hassan | 30000  |

---

## 3. Find employees whose salary is greater than 50,000.

### Answer

`WHERE` keeps only the rows that pass a test. Here the test is `salary > 50000`.

- `SELECT *` still returns every column of the rows that pass.
- `WHERE` is the filter. Rows that fail the test are dropped.
- `>` means greater than, so 50000 itself is not included. Use `>=` if 50000 should count.
- Do not put quotes around the number. Quotes are for text.
- With this table, Bilal and Sara pass. Ali and Hassan do not.

### Interview

I filter with `WHERE`: `SELECT * FROM Employees WHERE salary > 50000`. The star returns the full row, and the condition keeps only salaries above 50000. On this table that is Bilal and Sara.

#### Example

```sql
SELECT *
FROM Employees
WHERE salary > 50000;
```

| employee_id | name  | salary |
| ----------- | ----- | ------ |
| 2           | Bilal | 60000  |
| 3           | Sara  | 55000  |

---

## 4. Keep a row only when both tests pass.

### Answer

`AND` joins two tests. The row stays only when the left test and the right test are both true.

- `WHERE salary > 40000 AND salary < 60000` is one filter with two parts.
- Ali is 40000, so the first test fails. Hassan is 30000, so the first test fails.
- Bilal is 60000, so the second test fails. A failing side drops the row.
- Sara is 55000. She is above 40000 and below 60000, so she stays.
- Text uses quotes. `name = 'Sara'` checks the whole name. `Sara` without quotes is read as a column name.

### Interview

I join two tests with `AND`: `SELECT * FROM Employees WHERE salary > 40000 AND salary < 60000`. Both sides must pass. On this table the result is Sara.

#### Example

```sql
SELECT *
FROM Employees
WHERE salary > 40000 AND salary < 60000;
```

| employee_id | name | salary |
| ----------- | ---- | ------ |
| 3           | Sara | 55000  |

---

## 5. Keep a row when either test passes.

### Answer

`OR` also joins two tests. The row stays when at least one side is true.

- `WHERE salary < 35000 OR salary > 55000` keeps a low salary or a high salary.
- Hassan is 30000, so the first test passes.
- Bilal is 60000, so the second test passes.
- Sara is 55000. She is not below 35000, and she is not above 55000, so she is left out. Ali is left out for the same reason.
- `>=` means greater than or equal. The written number counts. `salary >= 55000` keeps Sara and Bilal. `>` would leave Sara out.

### Interview

I use `OR` when one success is enough: `SELECT * FROM Employees WHERE salary < 35000 OR salary > 55000`. The result is Hassan and Bilal. I use `>=` when the endpoint itself should count.

#### Example

```sql
SELECT *
FROM Employees
WHERE salary < 35000 OR salary > 55000;
```

| employee_id | name   | salary |
| ----------- | ------ | ------ |
| 2           | Bilal  | 60000  |
| 4           | Hassan | 30000  |

---

## 6. Return each repeated value once with DISTINCT.

### Answer

`DISTINCT` keeps one copy of a repeated result row.

- It sits right after `SELECT`: `SELECT DISTINCT name`.
- On this table every name is already unique, so the result is still Ali, Bilal, Sara, and Hassan.
- If two rows were both named Sara, `SELECT name` would print Sara twice. `SELECT DISTINCT name` would print Sara once.
- `DISTINCT` looks at the whole row you selected. `SELECT DISTINCT name, salary` repeats a row only when both the name and the salary match another row.
- It does not sort. Two identical names can come out in either order.

### Interview

I add `DISTINCT` when the same answer would otherwise appear more than once: `SELECT DISTINCT name FROM Employees`. An author who views their own article on two days is that situation. The id is the same, so `DISTINCT` keeps it once.

#### Example

```sql
SELECT DISTINCT name
FROM Employees;
```

| name   |
| ------ |
| Ali    |
| Bilal  |
| Sara   |
| Hassan |

---

## 7. Rename a result column with AS.

### Answer

`AS` changes the header of a column in the result. The table itself stays the same.

- `name AS employee_name` shows the header `employee_name`.
- The stored column is still called `name`. The new name exists only in this result.
- `salary AS pay` does the same for the salary column.
- LeetCode checks the header. If it asks for `id` and the column is `author_id`, write `author_id AS id`.

### Interview

I rename a column with `AS`: `SELECT name AS employee_name, salary AS pay FROM Employees`. The headers in the result are employee_name and pay. The Employees table is unchanged.

#### Example

```sql
SELECT name AS employee_name, salary AS pay
FROM Employees;
```

| employee_name | pay   |
| ------------- | ----- |
| Ali           | 40000 |
| Bilal         | 60000 |
| Sara          | 55000 |
| Hassan        | 30000 |

---

## 8. Sort rows with ORDER BY.

### Answer

`ORDER BY` sorts the rows that passed the filter. It does not remove anyone.

- `ORDER BY salary` sorts from the smallest salary to the largest. Hassan comes first and Bilal comes last.
- `ASC` means low to high. It is the default, so `ORDER BY salary` and `ORDER BY salary ASC` are the same query.
- `DESC` means high to low. `ORDER BY salary DESC` puts Bilal first and Hassan last.
- `ORDER BY name` sorts A to Z: Ali, Bilal, Hassan, Sara.
- A second column breaks a tie: `ORDER BY salary DESC, name`. The salary decides first. Equal salaries then go by name.

### Interview

I sort with `ORDER BY`. `SELECT * FROM Employees ORDER BY salary DESC` puts the highest salary first. Leaving out `DESC` puts the lowest salary first. `DISTINCT` does not sort. The sort is a separate line.

#### Example

```sql
SELECT *
FROM Employees
ORDER BY salary DESC;
```

| employee_id | name   | salary |
| ----------- | ------ | ------ |
| 2           | Bilal  | 60000  |
| 3           | Sara   | 55000  |
| 1           | Ali    | 40000  |
| 4           | Hassan | 30000  |

---

## 9. Test a missing value, and test "not equal".

### Answer

An empty cell is `NULL`. `<>` means not equal. Those two tests are written differently.

- `<>` compares two real values. `name <> 'Ali'` keeps Bilal, Sara, and Hassan. `!=` means the same thing.
- `NULL <> 'Ali'` is unknown. It is neither true nor false. `WHERE` drops unknown rows, so a blank name would disappear.
- `IS NULL` is true when the cell is empty. `IS NOT NULL` is true when the cell has a value.
- `OR` joins the two cases you want to keep: the cell is empty, or the cell is filled with something other than the forbidden value.

Use this small table for the example. It is not the employee table, because that table has no empty cells.

| name | referee_id |
| ---- | ---------- |
| Will |            |
| Alex | 2          |
| Zack | 1          |

### Interview

A blank cell needs `IS NULL`. A filled cell that must not be 2 needs `<>`. I keep both groups with `OR`: `WHERE referee_id IS NULL OR referee_id <> 2`. Will has no referee. Zack's referee is 1. Alex's referee is 2, so Alex is left out.

#### Example

```sql
SELECT name
FROM Friends
WHERE referee_id IS NULL OR referee_id <> 2;
```

| name |
| ---- |
| Will |
| Zack |

---

## LeetCode

The words above are enough for these four. Write each query yourself, then paste it into LeetCode and choose MySQL.

### 1. 1757. Recyclable and Low Fat Products

Easy. `Products(product_id, low_fats, recyclable)`. Both columns store `Y` or `N`. Return the ids of products that are low fat and recyclable.

```sql
SELECT product_id
FROM Products
WHERE low_fats LIKE "Y" AND recyclable LIKE "Y";
```

### 2. 595. Big Countries

Easy. `World(name, continent, area, population, gdp)`. A big country has `area` of at least 3000000 or `population` of at least 25000000. Return name, population, and area.

```sql
# Write your MySQL query statement below
SELECT name, population, area
FROM World
WHERE area >= 3000000 OR population >= 25000000;
```

### 3. 1148. Article Views I

Easy. `Views(article_id, author_id, viewer_id, view_date)`. Return each author who viewed their own article. The result column is named `id`, and the ids go from low to high.

```sql
SELECT DISTINCT author_id AS id
FROM Views
WHERE author_id = viewer_id
ORDER BY id;
```

### 4. 584. Find Customer Referee

Easy. `Customer(id, name, referee_id)`. Return the names of customers whose referee is not 2. Include customers who have no referee.

```sql
SELECT name
FROM Customer
WHERE referee_id IS NULL OR referee_id !=2;
```
