# Day 23 — SQL

**Topic:** Compare a row with its own group

An order whose biggest item is above that order's own average:

```sql
GROUP BY order_id
HAVING MAX(quantity) > AVG(quantity)
```

The latest order of a product is `MAX(order_date)`, joined back. If two orders share that date, both stay.

A student who improved has every next score higher than the previous one. `LAG(score) OVER (PARTITION BY student_id ORDER BY exam_date)` is the previous score. Keep a student only when no step goes down.

The second salary inside a department is `DENSE_RANK` of distinct salaries inside that department. One salary means there is no second, so return `NULL`.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 58 easy, 36 medium.

### 1. 1867. Orders With Maximum Quantity Above Average

Med. An order has several item quantities. Keep the order when its largest quantity is strictly above the average quantity of that same order. `GROUP BY` the order and compare `MAX(quantity)` with `AVG(quantity)`.

```sql

```

### 2. 1549. The Most Recent Orders for Each Product

Med. For each product, return the order with the latest order date. If several orders share that date, keep all of them. `MAX(order_date)` per product, then join back.

```sql

```

### 3. 3421. Find Students Who Improved

Med. A student improved when their score goes up across every later exam, or when each next score is higher than the one before. Read the date column on LeetCode. Compare each score with the previous score for that student. `LAG(score) OVER (PARTITION BY student ORDER BY exam date)`.

```sql

```

### 4. 3338. Second Highest Salary II

Med. Same idea as 176, inside each department. Read the table on LeetCode. Rank distinct salaries inside the department and keep the second. Return `NULL` for a department that has only one salary.

```sql

```
