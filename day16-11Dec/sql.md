# Day 16 — SQL

**Topic:** Consecutive rows and CASE

Three logs in a row share a number when you join `id` to `id + 1` and to `id + 2`.

`CASE` labels a tree node:

```sql
CASE
    WHEN p_id IS NULL THEN 'Root'
    WHEN id IN (SELECT p_id FROM Tree) THEN 'Inner'
    ELSE 'Leaf'
END
```

Swapping seats: an odd id takes the next student, unless it is the last seat. An even id takes the previous student. A customer bought every product when `COUNT(DISTINCT product_key)` equals the number of products.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 58 easy, 8 medium.

### 1. 180. Consecutive Numbers

Med. `Logs(id, num)`. The ids are consecutive. Return numbers that appear at least three times in a row. Join the table to itself twice so `id`, `id + 1`, and `id + 2` all hold the same `num`. Use `DISTINCT`.

```sql

```

### 2. 608. Tree Node

Med. `Tree(id, p_id)`. `p_id` null means Root. A node that is someone's parent is Inner. The rest are Leaf. `CASE` on those three tests. A node is Inner when its id appears in the `p_id` column.

```sql

```

### 3. 626. Exchange Seats

Med. `Seat(id, student)`. Swap names of each pair: 1 with 2, 3 with 4. The last seat stays put when the count is odd. For an odd id, take the next id's student if that id exists, otherwise keep its own. For an even id, take the previous id's student.

```sql

```

### 4. 1045. Customers Who Bought All Products

Med. `Customer(customer_id, product_key)` and `Product(product_key)`. Return customers whose distinct products equal the number of rows in Product. `GROUP BY customer_id HAVING COUNT(DISTINCT product_key) = (SELECT COUNT(*) FROM Product)`.

```sql

```
