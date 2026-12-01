# Day 7 — SQL

**Topic:** GROUP BY

Use this table for the first two queries.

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

## 1. One row per group, sorted.

### Answer

`GROUP BY` collapses matching rows into one result row. `COUNT` then counts inside that group.

- `GROUP BY department_id` makes four rows: 10, 20, 30, and 40.
- Department 10 has Ali, Alina, and Usman, so `COUNT(*)` is 3.
- `ORDER BY department_id` sorts those finished groups from low id to high id.
- `WHERE` would drop people before the groups are built. This query has no `WHERE`, so all seven people are counted.
- A column in the `SELECT` is either in the `GROUP BY` or inside an aggregate.

### Interview

I count per group with `GROUP BY`: `SELECT department_id, COUNT(*) FROM Employees GROUP BY department_id ORDER BY department_id`. Department 10 has 3 people. The sort comes after the groups are built.

#### Example

```sql
SELECT department_id, COUNT(*) AS people
FROM Employees
GROUP BY department_id
ORDER BY department_id;
```

| department_id | people |
| ------------- | ------ |
| 10            | 3      |
| 20            | 2      |
| 30            | 1      |
| 40            | 1      |

---

## 2. Keep the group with the most rows.

### Answer

`ORDER BY COUNT(*) DESC` sorts groups from the largest count to the smallest. `LIMIT 1` keeps the first of those groups.

- Department 10 has 3 people. Department 20 has 2. The other two have 1. So department 10 is the largest.
- `LIMIT 1` returns one row. If two departments shared the largest count, this query would return one of them.
- The count in `ORDER BY` can be the same `COUNT(*)` used in the `SELECT`.

### Interview

The biggest group is `GROUP BY`, then `ORDER BY COUNT(*) DESC`, then `LIMIT 1`. On this table that is department 10, with 3 people.

#### Example

```sql
SELECT department_id, COUNT(*) AS people
FROM Employees
GROUP BY department_id
ORDER BY COUNT(*) DESC
LIMIT 1;
```

| department_id | people |
| ------------- | ------ |
| 10            | 3      |

---

## 3. Group dates by month with DATE_FORMAT.

### Answer

`DATE_FORMAT` turns a date into text. `'%Y-%m'` is the four-digit year, a hyphen, and the two-digit month. `2020-01-15` becomes `2020-01`.

- Group by that text and each month is one row.
- `COUNT(DISTINCT order_id)` counts different orders in the month. `COUNT(DISTINCT customer_id)` counts different customers.
- The same expression belongs in the `SELECT` and in the `GROUP BY`.
- January has orders 1 and 2, both for customer 1, so the month has 2 orders and 1 customer. February has orders 3 and 4 for customers 2 and 1, so 2 orders and 2 customers.

Orders:

| order_id | customer_id | order_date |
| -------- | ----------- | ---------- |
| 1        | 1           | 2020-01-15 |
| 2        | 1           | 2020-01-20 |
| 3        | 2           | 2020-02-01 |
| 4        | 1           | 2020-02-03 |

### Interview

I group a date by month with `DATE_FORMAT(order_date, '%Y-%m')`. `%Y` is the year and `%m` is the month. I put that expression in the `SELECT` and in the `GROUP BY`, then count the different orders and the different customers.

#### Example

```sql
SELECT DATE_FORMAT(order_date, '%Y-%m') AS month,
       COUNT(DISTINCT order_id) AS orders,
       COUNT(DISTINCT customer_id) AS customers
FROM Orders
GROUP BY DATE_FORMAT(order_date, '%Y-%m');
```

| month   | orders | customers |
| ------- | ------ | --------- |
| 2020-01 | 2      | 1         |
| 2020-02 | 2      | 2         |

---

## 4. Put a group's values into one cell with GROUP_CONCAT.

### Answer

`GROUP_CONCAT` joins the values of a group into one text cell.

- `DISTINCT` drops a repeated product before the join.
- `ORDER BY product` sorts the names inside the cell.
- `SEPARATOR ','` puts a comma between names. With no separator, MySQL uses a comma anyway.
- On 30 May the products are Headphone and Keyboard. Sorted, the cell is `Headphone,Keyboard`.
- On 1 June the only product is Book, and the second Book row is removed by `DISTINCT`. `COUNT(DISTINCT product)` is 2 on 30 May and 1 on 1 June.

Activities:

| sell_date  | product   |
| ---------- | --------- |
| 2020-05-30 | Keyboard  |
| 2020-05-30 | Headphone |
| 2020-06-01 | Book      |
| 2020-06-01 | Book      |

### Interview

I list a group's values in one cell with `GROUP_CONCAT(DISTINCT product ORDER BY product SEPARATOR ',')`. `DISTINCT` drops repeats, `ORDER BY` sorts inside the cell, and the separator is the comma. I pair it with `COUNT(DISTINCT product)` when the question also wants the count.

#### Example

```sql
SELECT sell_date,
       COUNT(DISTINCT product) AS num_sold,
       GROUP_CONCAT(DISTINCT product ORDER BY product SEPARATOR ',') AS products
FROM Activities
GROUP BY sell_date;
```

| sell_date  | num_sold | products           |
| ---------- | -------- | ------------------ |
| 2020-05-30 | 2        | Headphone,Keyboard |
| 2020-06-01 | 1        | Book               |

---

## LeetCode

The words above are enough for these four. Write each query yourself, then paste it into LeetCode and choose MySQL.

### 1. 1729. Find Followers Count

Easy. `Followers(user_id, follower_id)`. Count the followers of each user and sort by `user_id`.

```sql

```

### 2. 586. Customer Placing the Largest Number of Orders

Easy. `Orders(order_number, customer_number)`. Return the customer who placed the most orders.

```sql

```

### 3. 1565. Unique Orders and Customers Per Month

Easy. For each month, count the different order ids and the different customer ids.

```sql

```

### 4. 1484. Group Sold Products By The Date

Easy. `Activities(sell_date, product)`. For each date, count the different products and list their names in one cell, in alphabetical order.

```sql

```
