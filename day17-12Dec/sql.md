# Day 17 — SQL

**Topic:** The first row in each group

The first year of a product is `MIN(year)`. Join the detail rows back to that minimum so quantity and price come from the same year.

```sql
SELECT s.product_id, s.year AS first_year, s.quantity, s.price
FROM Sales s
JOIN (
    SELECT product_id, MIN(year) AS year
    FROM Sales
    GROUP BY product_id
) f ON s.product_id = f.product_id AND s.year = f.year;
```

The same shape finds each customer's first order, then you average a yes-or-no test on those rows only. A price on a given day is the change with `MAX(change_date)` on or before that day. Products with no earlier change use the default price of 10.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 58 easy, 12 medium.

### 1. 1070. Product Sales Analysis III

Med. `Sales(sale_id, product_id, year, quantity, price)`. For each product, return the rows from its first year only. The first year is `MIN(year)` per product. Join the sales to that minimum.

```sql

```

### 2. 1174. Immediate Food Delivery II

Med. `Delivery(delivery_id, customer_id, order_date, customer_pref_delivery_date)`. Look only at each customer's first order. Return the percentage of those first orders that are immediate, rounded to 2 places. The first order is the `MIN(order_date)` per customer.

```sql

```

### 3. 1158. Market Analysis I

Med. `Users`, `Orders`, and `Items`. For every user, count orders in 2019. A user with none shows 0. Join users to the buyer id, restrict the year inside the join so users without a 2019 order remain, then `COUNT` and group.

```sql

```

### 4. 1164. Product Price at a Given Date

Med. `Products(product_id, new_price, change_date)`. On `2019-08-16`, the price is the latest change on or before that date. A product with no earlier change costs 10. Take `MAX(change_date)` per product up to that day, join back for the price, and `UNION` the products that had no change yet.

```sql

```
