# Day 1 — SQL

**Topic:** Basic SELECT Queries

The theory below is the whole toolset for today. The LeetCode problems come after it.

---

## Theory

### SELECT and FROM

`SELECT` chooses the columns. `FROM` names the table.

- `SELECT *` returns every column. The star means all columns.
- `SELECT name, salary` returns those two columns, in that order. A column left off the list stays in the table and is absent from the result.
- `FROM Employees` is required. A `SELECT` of table data needs a table.
- With no `WHERE`, every row is returned.

```sql
SELECT name, salary
FROM Employees;
```

### WHERE

`WHERE` keeps the rows that pass a test. Rows that fail are dropped.

- `salary > 50000` means greater than 50000. The number 50000 itself fails.
- `>=` means greater than or equal. The written number passes. `<=` and `<` work the same way on the low side.
- A number is written without quotes. Quotes are for text. `name = 'Sara'` checks the whole name. `Sara` without quotes is read as a column name.
- `SELECT` still decides the columns. `WHERE` only decides the rows.

### AND and OR

`AND` and `OR` join two tests inside one `WHERE`.

- `AND` keeps a row only when both tests are true.
- `OR` keeps a row when at least one test is true.
- A failing side of an `AND` drops the row. A passing side of an `OR` keeps it.

```sql
WHERE salary > 40000 AND salary < 60000
WHERE salary < 35000 OR salary > 55000
```

### DISTINCT

`DISTINCT` sits right after `SELECT`. It keeps one copy of a repeated result row.

- `SELECT DISTINCT name` prints a repeated name once.
- It looks at the whole selected row. `SELECT DISTINCT name, salary` repeats a row only when both values match another row.
- `DISTINCT` does not sort. Order is a separate clause.

### AS

`AS` renames a column in the result. The stored table is unchanged.

- `name AS employee_name` shows the header `employee_name`.
- The new name exists only in this result. Later clauses in the same query can use it, as in `ORDER BY id` after `author_id AS id`.
- A judge that asks for a header of `id` needs `author_id AS id` when the stored column has another name.

### ORDER BY

`ORDER BY` sorts the rows that passed the filter. It does not drop rows.

- With no direction word, the sort is low to high. `ASC` says that explicitly. `DESC` sorts high to low.
- `ORDER BY name` sorts A to Z.
- A second column breaks a tie. `ORDER BY salary DESC, name` uses salary first, then name when the salaries are equal.
- `DESC` applies only to the column it follows.

### NULL

An empty cell is `NULL`. A normal comparison does not match it.

- `referee_id <> 2` and `referee_id != 2` mean the same thing: not equal to 2. Both need a real value in the cell.
- A comparison with `NULL` is unknown. `WHERE` drops unknown rows, so a blank cell fails `<>` and fails `=`.
- `IS NULL` is true when the cell is empty. `IS NOT NULL` is true when the cell holds a value.
- To keep a blank cell and also keep every filled cell except one value, join the two tests with `OR`.

```sql
WHERE referee_id IS NULL OR referee_id <> 2
```

---

## LeetCode

The theory above is enough for these four. Write each query yourself, then paste it into LeetCode and choose MySQL.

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
