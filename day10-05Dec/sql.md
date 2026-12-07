# Day 10 — SQL

**Topic:** Rows that do not match

Customers:

| id | name   |
| -- | ------ |
| 1  | Ali    |
| 2  | Bilal  |
| 3  | Sara   |
| 4  | Hassan |

Orders. Bilal and Hassan have none.

| id | customer_id |
| -- | ----------- |
| 1  | 1           |
| 2  | 3           |

Visits:

| visit_id | customer_id |
| -------- | ----------- |
| 1        | 1           |
| 2        | 1           |
| 3        | 2           |
| 4        | 3           |

Transactions. Visits 2 and 3 have none.

| transaction_id | visit_id |
| -------------- | -------- |
| 10             | 1        |
| 11             | 4        |

Sellers:

| seller_id | name  |
| --------- | ----- |
| 1         | Ali   |
| 2         | Bilal |
| 3         | Sara  |

Sales:

| order_id | seller_id | sale_date  |
| -------- | --------- | ---------- |
| 1        | 1         | 2020-05-01 |
| 2        | 2         | 2019-05-01 |

---

## 1. Find left rows with no match.

### Answer

An anti-join starts as a `LEFT JOIN`, then keeps the rows where the right side is `NULL`.

- Every customer stays after the join. Ali and Sara have an order id. Bilal and Hassan have a null order id.
- `WHERE o.id IS NULL` drops the customers who matched. Bilal and Hassan remain.
- The match belongs in `ON`. The null test belongs in `WHERE`.
- `NOT IN` with a subquery can list the same customers: ids that are not among the customer ids in Orders. That works on this table.
- If the subquery can return `NULL`, `NOT IN` becomes unknown for every row and the query returns nothing. The `LEFT JOIN` plus `IS NULL` shape still returns Bilal and Hassan.

### Interview

I find customers with no order by left-joining Orders and keeping `WHERE o.id IS NULL`. Ali and Sara matched an order, so they drop. Bilal and Hassan stay. I use this shape when the other table might contain a null id.

#### Example

```sql
SELECT c.name
FROM Customers c
LEFT JOIN Orders o ON c.id = o.customer_id
WHERE o.id IS NULL;
```

| name   |
| ------ |
| Bilal  |
| Hassan |

---

## 2. Count the unmatched rows per customer.

### Answer

The same anti-join can be counted. `WHERE` keeps the unmatched visits, and `GROUP BY` counts them per customer.

- Visit 1 has transaction 10. Visit 4 has transaction 11. Those two fail `transaction_id IS NULL`.
- Visit 2 belongs to customer 1 and has no transaction. Visit 3 belongs to customer 2 and has no transaction.
- `COUNT(*)` after that filter is 1 for customer 1 and 1 for customer 2. Customer 3 has only visit 4, which was paid, so customer 3 is absent.

### Interview

I count visits with no transaction by left-joining Transactions, keeping a null transaction id, then `COUNT(*)` grouped by `customer_id`. Customer 1 and customer 2 each have one unpaid visit.

#### Example

```sql
SELECT v.customer_id, COUNT(*) AS visits_without_pay
FROM Visits v
LEFT JOIN Transactions t ON v.visit_id = t.visit_id
WHERE t.transaction_id IS NULL
GROUP BY v.customer_id;
```

| customer_id | visits_without_pay |
| ----------- | ------------------ |
| 1           | 1                  |
| 2           | 1                  |

---

## 3. Put a year test in ON, and exclude a named match.

### Answer

A filter on the right table belongs in `ON` when unmatched left rows must survive.

- Ali sold in 2020. Bilal sold in 2019. Sara has no sale.
- `AND YEAR(o.sale_date) = 2020` inside `ON` looks only for a 2020 sale. Ali matches. Bilal’s 2019 row does not match, so his order columns are `NULL`. Sara’s are `NULL` too.
- `WHERE o.order_id IS NULL` then keeps Bilal and Sara.
- If that year test were in `WHERE`, Bilal’s 2019 match would be thrown out after the join, and Sara’s null year would fail the year test too. Both would disappear.
- A named exclusion uses the same idea. Find the people who match the forbidden name, then keep everyone whose match is null. A salesperson with no order to the company `RED` is the person left unmatched after that company filter.

### Interview

For "no sale in 2020" I put the year in the `ON` clause: join where the seller matches and `YEAR(sale_date) = 2020`, then keep a null order id. Ali sold in 2020, so he drops. Bilal sold only in 2019, and Sara never sold, so both stay. The same unmatched shape excludes people tied to one named company.

#### Example

```sql
SELECT s.name
FROM Sellers s
LEFT JOIN Sales o
  ON s.seller_id = o.seller_id
 AND YEAR(o.sale_date) = 2020
WHERE o.order_id IS NULL;
```

| name  |
| ----- |
| Bilal |
| Sara  |

---

## LeetCode

The words above are enough for these four. Write each query yourself, then paste it into LeetCode and choose MySQL.

### 1. 1581. Customer Who Visited but Did Not Make Any Transactions

Easy. `Visits(visit_id, customer_id)` and `Transactions(transaction_id, visit_id, amount)`. For each customer, count the visits that have no transaction.

```sql
SELECT v.customer_id, COUNT(*) AS count_no_trans
FROM Visits v
LEFT JOIN Transactions t ON v.visit_id = t.visit_id
WHERE t.transaction_id IS NULL
GROUP BY v.customer_id;
```

### 2. 183. Customers Who Never Order

Easy. `Customers(id, name)` and `Orders(id, customerId)`. Return the customers who have no order.

```sql
SELECT c.name AS Customers
FROM Customers c
LEFT JOIN Orders o ON c.id = o.customerId
WHERE o.id IS NULL;
```

### 3. 607. Sales Person

Easy. `SalesPerson`, `Company`, and `Orders`. Return salespeople who have no order with the company named `RED`.

```sql
SELECT s.name
FROM SalesPerson s
WHERE s.sales_id NOT IN (
    SELECT o.sales_id
    FROM Orders o
    JOIN Company c ON o.com_id = c.com_id
    WHERE c.name = 'RED'
);
```

### 4. 1607. Sellers With No Sales

Easy. `Seller(seller_id, seller_name)` and `Orders(order_id, sale_date, seller_id, ...)`. Return sellers who have no order in 2020. Sort by seller name.

```sql
SELECT s.seller_name
FROM Seller s
LEFT JOIN Orders o
  ON s.seller_id = o.seller_id
 AND YEAR(o.sale_date) = 2020
WHERE o.order_id IS NULL
ORDER BY s.seller_name;
```
