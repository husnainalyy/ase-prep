# Day 7 — SQL

**Topic:** GROUP BY

The theory below is the whole toolset for today. The LeetCode problems come after it.

---

## Theory

### GROUP BY

`GROUP BY` collapses rows that share a value into one result row.

- `GROUP BY department_id` makes one row for each department.
- `GROUP BY user_id` makes one row for each user.
- Two columns make one row per pair. `GROUP BY date_id, make_name` is one row for each date-and-make combination.
- Without `GROUP BY`, `COUNT`, `SUM`, `AVG`, `MIN`, and `MAX` return one number for the whole table.

### Aggregates inside a group

An aggregate is a function that turns many values into one value. After `GROUP BY`, it runs once per group.

- `COUNT(*)` counts the rows in the group.
- `COUNT(column)` counts rows where that column is not `NULL`.
- `COUNT(DISTINCT column)` counts different values. A repeated value is counted once.
- `SUM(column)` adds the values. `AVG(column)` averages them. Both skip `NULL`.
- `MIN(column)` is the smallest value in the group. `MAX(column)` is the largest.
- `AS` names the result, so the header can be `followers` instead of `COUNT(*)`.

### What a grouped SELECT may contain

Every column in the `SELECT` is either in the `GROUP BY` or inside an aggregate.

- `SELECT department_id, COUNT(*)` is valid. The id is grouped, and the count is an aggregate.
- `SELECT name, COUNT(*)` with `GROUP BY department_id` is rejected. `name` is neither grouped nor aggregated, and one department can hold many names.

### Clause order

The clauses run in a fixed order.

1. `FROM` chooses the table.
2. `WHERE` drops rows. This happens before any group exists, so `WHERE` cannot use `COUNT` or `SUM`.
3. `GROUP BY` builds the groups from the rows that remain.
4. `HAVING` drops groups. Tomorrow's topic. It is the filter that is allowed to use an aggregate.
5. `SELECT` computes the aggregates and the output columns.
6. `ORDER BY` sorts the finished groups.
7. `LIMIT` keeps the first of those sorted groups.

### Sorting groups

`ORDER BY` comes after `GROUP BY`. It sorts groups, and it may sort by an aggregate.

- `ORDER BY user_id` sorts the groups from low id to high id. That direction is the default.
- `ORDER BY COUNT(*) DESC` sorts from the largest group to the smallest.
- `DESC` applies to the item it follows. A second item breaks ties: `ORDER BY COUNT(*) DESC, user_id`.
- `LIMIT 1` after a descending count keeps the single largest group. If two groups share that count, one of them is returned.

### DATE_FORMAT

`DATE_FORMAT` turns a date into text. The second argument is a pattern of marks.

- `%Y` is the four-digit year. `%m` is the month from `01` to `12`. `%d` is the day from `01` to `31`.
- `'%Y-%m'` turns `2020-01-15` into the text `2020-01`.
- Grouping by that text makes one group per month. The same expression goes in the `SELECT` and in the `GROUP BY`.
- `YEAR(order_date)` returns the year as a number. `MONTH(order_date)` returns the month as a number. `DATE_FORMAT` is the one that builds a single text key such as `2020-01`.

```sql
DATE_FORMAT(order_date, '%Y-%m')
```

### GROUP_CONCAT

`GROUP_CONCAT` joins the values of one group into a single text cell.

- `DISTINCT` drops a repeated value before the join.
- `ORDER BY` inside the function sorts the values inside the cell. This sort is separate from the `ORDER BY` that sorts the result rows.
- `SEPARATOR ','` puts a comma between the values. A comma is also the default when no separator is written.
- `COUNT(DISTINCT column)` can sit beside it when the question wants both the count and the list.

```sql
GROUP_CONCAT(DISTINCT product ORDER BY product SEPARATOR ',')
```

---

## LeetCode

The theory above is enough for these four. Write each query yourself, then paste it into LeetCode and choose MySQL.

### 1. 1729. Find Followers Count

Easy. `Followers(user_id, follower_id)`. Count the followers of each user and sort by `user_id`.

```sql
SELECT
    user_id,
    COUNT(follower_id) AS followers_count
FROM Followers
GROUP BY user_id
ORDER BY user_id ASC;
```

### 2. 586. Customer Placing the Largest Number of Orders

Easy. `Orders(order_number, customer_number)`. Return the customer who placed the most orders.

```sql
SELECT
    customer_number
FROM Orders
GROUP BY customer_number
ORDER BY COUNT(order_number) DESC
LIMIT 1;
```

### 4. 1484. Group Sold Products By The Date

Easy. `Activities(sell_date, product)`. For each date, count the different products and list their names in one cell, in alphabetical order.

```sql
SELECT
    sell_date,
    COUNT(DISTINCT product) AS num_sold,
    GROUP_CONCAT(DISTINCT product ORDER BY product ASC) AS products
FROM Activities
GROUP BY sell_date;
```
