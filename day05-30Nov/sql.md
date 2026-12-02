# Day 5 — SQL

**Topic:** Aggregate functions

The theory below is the whole toolset for today. The LeetCode problems come after it.

---

## Theory

### COUNT

`COUNT` returns how many rows match. The result is one number.

- `COUNT(*)` counts every row. A row is counted even when some of its columns are empty.
- `COUNT(salary)` counts rows where that column is not `NULL`. An empty salary is skipped.
- `WHERE` runs first. The count then sees only the rows that passed.
- `COUNT(DISTINCT column)` counts different values. A repeated value is counted once.

```sql
COUNT(*)
COUNT(DISTINCT lead_id)
```

### SUM

`SUM` adds the values in a column and returns one number.

- `SUM` skips `NULL`. An empty value is left out. It is not added as 0.
- `SUM(item_count * order_occurrences)` adds a product from each row. That product is the items represented by that row.
- One `SUM` divided by another `SUM` is a weighted mean: total items divided by total orders.

```sql
SUM(item_count * order_occurrences) / SUM(order_occurrences)
```

### AVG

`AVG` adds the values and divides by how many values it used.

- `AVG` skips `NULL`. A missing value is left out of the sum and left out of the count. It is not treated as 0.
- The result is one number for the rows that reached the function.
- `AVG` of an expression is allowed. `AVG(rating / position)` averages that division once per row.

### A comparison used as a number

In MySQL a comparison used as a number is 1 when it is true and 0 when it is false.

- `AVG` of those ones and zeros is the share of rows that passed.
- Multiply by 100 to get a percentage.
- `AVG(order_date = customer_pref_delivery_date)` is the share of rows whose two dates are equal.
- `AVG(rating < 3)` is the share of rows whose rating is under 3.

### ROUND

`ROUND` shortens a number. The second argument is how many digits stay after the decimal point.

- `ROUND(number, 2)` keeps two digits.
- `ROUND(number, 0)` keeps no decimal digits.
- A percentage is rounded after the multiply: `ROUND(100 * AVG(...), 2)`.

### GROUP BY

`GROUP BY` collapses rows that share a value into one result row. The aggregates then run once per group.

- `GROUP BY query_name` makes one row per name. `AVG` and a percentage inside that query belong to that name only.
- Two columns make one row per pair. `GROUP BY date_id, make_name` is one row for each date and make.
- Every column in the `SELECT` is either in the `GROUP BY` or inside an aggregate.
- `WHERE` drops rows before the groups are built. `ORDER BY` sorts the finished groups.

```sql
GROUP BY date_id, make_name
```

---

## LeetCode

The theory above is enough for these four. Write each query yourself, then paste it into LeetCode and choose MySQL.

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
