# Day 11 — SQL

**Topic:** Join, then aggregate

The theory below is the whole toolset for today. The LeetCode problems come after it.

---

## Theory

### Join, then group

An aggregate often needs a column that lives on another table. The join puts both columns on the same row. `GROUP BY` then collapses those rows.

- `Project` stores an employee id. The years of experience live on `Employee`.
- The join makes one row per assignment, with the years attached.
- `GROUP BY project_id` with `AVG(experience_years)` is the average for that project.
- `ROUND(value, 2)` keeps two decimal places.
- Every selected column is either in the `GROUP BY` or inside an aggregate.

```sql
SELECT project_id, ROUND(AVG(experience_years), 2) AS average_years
FROM Project
JOIN Employee USING (employee_id)
GROUP BY project_id;
```

### A weighted average

`AVG(price)` treats every row as equal. A price used for more units should weigh more.

- Money on a row is `price * units`.
- The average selling price is `SUM(price * units) / SUM(units)`.
- Round that division when the result is money.

### A price that depends on the date

A price belongs to a start date and an end date. The sale joins the price row that covers the purchase date.

- The product ids match, and `purchase_date BETWEEN start_date AND end_date`.
- That date test belongs in `ON`, beside the product match.
- A product with no sales disappears from an inner join.

```sql
ON p.product_id = u.product_id
AND u.purchase_date BETWEEN p.start_date AND p.end_date
```

### Zero for a missing group

`SUM` of no rows is `NULL`. A person with no rides should show 0.

- `LEFT JOIN` keeps every user.
- `COALESCE(SUM(distance), 0)` turns the null sum into 0.
- `GROUP BY` the user. Sort with `ORDER BY` on the summed distance, then on the name.

### WHERE, then HAVING

`WHERE` drops rows before the groups exist. `HAVING` drops groups after the aggregate.

- A month limit is a row test, so it goes in `WHERE`.
- "Total units at least 100" and "balance over 10000" are tests on a sum, so they go in `HAVING`.
- A product sold only inside one season can be tested with `HAVING MIN(sale_date)` and `HAVING MAX(sale_date)`, both inside that season. One sale outside the season pushes the minimum or the maximum outside it.

---

## LeetCode

The theory above is enough for these six. Write each query yourself, then paste it into LeetCode and choose MySQL.

### 1. 1075. Project Employees I

Easy. `Project(project_id, employee_id)` and `Employee(employee_id, name, experience_years)`. For each project, return the average experience, rounded to 2 places.

```sql
SELECT p.project_id, ROUND(AVG(e.experience_years), 2) AS average_years
FROM Project p
JOIN Employee e ON p.employee_id = e.employee_id
GROUP BY p.project_id;
```

### 2. 1251. Average Selling Price

Easy. `Prices(product_id, start_date, end_date, price)` and `UnitsSold(product_id, purchase_date, units)`. Return each product's average selling price, rounded to 2 places. The average is total money divided by total units. A sale uses the price whose date range contains the purchase date.

```sql
SELECT p.product_id,
       IFNULL(ROUND(SUM(u.units * p.price) / SUM(u.units), 2), 0) AS average_price
FROM Prices p
LEFT JOIN UnitsSold u
  ON p.product_id = u.product_id
 AND u.purchase_date BETWEEN p.start_date AND p.end_date
GROUP BY p.product_id;
```

### 3. 1407. Top Travellers

Easy. `Users(id, name)` and `Rides(id, user_id, distance)`. Return every user and the total distance they travelled. A user with no rides has distance 0. Sort by distance from high to low, then by name.

```sql
SELECT u.name, IFNULL(SUM(r.distance), 0) AS travelled_distance
FROM Users u
LEFT JOIN Rides r ON u.id = r.user_id
GROUP BY u.id, u.name
ORDER BY travelled_distance DESC, u.name;
```

### 4. 1327. List the Products Ordered in a Period

Easy. `Products` and `Orders`. Return products ordered in February 2020 whose units add up to at least 100.

```sql
SELECT p.product_name, SUM(o.unit) AS unit
FROM Products p
JOIN Orders o ON p.product_id = o.product_id
WHERE o.order_date BETWEEN '2020-02-01' AND '2020-02-29'
GROUP BY p.product_id, p.product_name
HAVING SUM(o.unit) >= 100;
```

### 5. 1587. Bank Account Summary II

Easy. `Users(account, name)` and `Transactions(trans_id, account, amount)`. Return the names whose balance is strictly more than 10000.

```sql
SELECT u.name, SUM(t.amount) AS balance
FROM Users u
JOIN Transactions t ON u.account = t.account
GROUP BY u.account, u.name
HAVING SUM(t.amount) > 10000;
```

### 6. 1084. Sales Analysis III

Easy. `Product` and `Sales`. Return products that were sold in spring 2019, from 1 January through 31 March, and that have no sale outside that season.

```sql
SELECT p.product_id, p.product_name
FROM Product p
JOIN Sales s ON p.product_id = s.product_id
GROUP BY p.product_id, p.product_name
HAVING MIN(s.sale_date) >= '2019-01-01'
   AND MAX(s.sale_date) <= '2019-03-31';
```
