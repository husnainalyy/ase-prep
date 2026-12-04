# Day 3 — SQL

**Topic:** CASE, patterns, and counts

The theory below is the whole toolset for today. The LeetCode problems come after it.

---

## Theory

### LIKE with the pattern in the middle

`'%Ali%'` matches those letters anywhere in the text. One `%` on each side means the fixed letters can sit at the start, in the middle, or at the end.

- The letters have to appear in that order, as one run. `Bilal` does not contain `Ali`, because those three letters never sit together in that order.
- On a typical MySQL collation the match ignores case.

### BETWEEN

`BETWEEN` keeps values from the low number through the high number. Both ends count.

- `salary BETWEEN 40000 AND 80000` is the same test as `salary >= 40000 AND salary <= 80000`.
- Write the smaller number first.
- Numbers have no quotes.

### CASE

`CASE` adds a label to every row. It does not drop rows. `WHERE` is what drops rows.

- `WHEN` is a test. `THEN` is the value when that test is true.
- The tests run from top to bottom. The first true test wins, and the later tests are skipped.
- `ELSE` covers every row that failed the tests above it.
- `END` closes the `CASE`. `AS` names the new column.
- A yes-or-no label uses one `WHEN` for the test, `THEN 'Yes'`, and `ELSE 'No'`.
- A bonus can use the same shape: `THEN salary` when the tests pass, `ELSE 0`.

```sql
CASE
    WHEN salary >= 60000 THEN 'High'
    WHEN salary >= 40000 THEN 'Mid'
    ELSE 'Low'
END
```

### MOD

`MOD` is the remainder after division.

- `MOD(id, 2)` divides the id by 2. An odd id has remainder 1. An even id has remainder 0.
- `MOD(id, 2) = 1` is the test for an odd id.
- `AND` joins it with another test when both have to be true. `NOT LIKE 'M%'` rejects a name that starts with M.

### UNION

`UNION` runs two selects and stacks their rows into one result.

- Both selects need the same number of columns, in the same order. The headers come from the first select.
- Each select can have its own `WHERE`. That is how three store columns become three blocks of rows.
- `UNION` keeps one copy if the same row appears twice. `UNION ALL` keeps every copy.
- `WHERE price IS NOT NULL` drops an empty cell before that select enters the stack.

### COUNT

`COUNT` returns how many rows match. The result is one number.

- `COUNT(*)` counts rows, including rows that have an empty column.
- `WHERE` runs first. `COUNT(*)` then counts the rows that remain.
- `COUNT(DISTINCT customer_id)` counts different values. A customer with two bills is counted once.
- `AS` names the number.

```sql
COUNT(DISTINCT customer_id)
```

---

## LeetCode

The theory above is enough for these four. Write each query yourself, then paste it into LeetCode and choose MySQL.

### 1. 610. Triangle Judgement

Easy. `Triangle(x, y, z)`. Return the three sides, and `Yes` or `No` for whether those sides form a triangle.

```sql
SELECT x,y,z,
    CASE
        WHEN x + y > z AND x + z > y AND y + z > x THEN "Yes"
        ELSE 'No'
    END AS triangle
FROM Triangle

```

### 2. 1873. Calculate Special Bonus

Easy. `Employees(employee_id, name, salary)`. The bonus equals the salary when the id is odd and the name does not start with `M`. Otherwise the bonus is 0. Sort by `employee_id`.

```sql
SELECT employee_id,
    CASE
        WHEN employee_id % 2 = 1 AND name NOT LIKE 'M%' THEN salary
        ELSE 0
    END AS bonus
FROM  Employees
ORDER BY employee_id;
```

### 3. 1795. Rearrange Products Table

Easy. `Products(product_id, store1, store2, store3)`. Turn the three store columns into rows of product id, store, and price. Leave out a store whose price is empty.

```sql
SELECT product_id, 'store1' AS store, store1 as price
FROM Products
WHERE store1 IS NOT NULL

UNION ALL

SELECT product_id, 'store2' AS store, store2 AS price
FROM Products
WHERE store2 IS NOT NULL

UNION ALL

SELECT product_id, 'store3' AS store, store3 AS price
FROM Products
WHERE store3 IS NOT NULL
```
