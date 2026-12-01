# Day 11 — SQL

**Topic:** Join, then aggregate

Join first so each fact sits on one row. Then group.

```sql
SELECT p.project_id, ROUND(AVG(e.experience_years), 2) AS average_years
FROM Project p
JOIN Employee e ON p.employee_id = e.employee_id
GROUP BY p.project_id;
```

`SUM(units * price)` is the total money. `HAVING SUM(amount) > 10000` keeps groups after the sum. A date filter goes in `WHERE` before the grouping. For a price that depends on a date range, put `purchase_date BETWEEN start_date AND end_date` in the `ON` clause.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 46 easy, 0 medium.

### 1. 1075. Project Employees I

Easy. `Project(project_id, employee_id)` and `Employee(employee_id, name, experience_years)`. For each project, return the average experience, rounded to 2 places. Join, then `GROUP BY project_id`.

```sql

```

### 2. 1251. Average Selling Price

Easy. `Prices(product_id, start_date, end_date, price)` and `UnitsSold(product_id, purchase_date, units)`. Average price is total money divided by total units. Join a sale to the price row whose date range contains `purchase_date`. Round to 2 places.

```sql

```

### 3. 1407. Top Travellers

Easy. `Users(id, name)` and `Rides(id, user_id, distance)`. Return every user and the distance they travelled. A user with no rides has distance 0. `LEFT JOIN`, `COALESCE(SUM(distance), 0)`, group by user. Sort by distance descending, then name.

```sql

```

### 4. 1327. List the Products Ordered in a Period

Easy. `Products` and `Orders`. In February 2020, return products whose total unit is at least 100. Join, filter the month, `GROUP BY` product, `HAVING SUM(unit) >= 100`.

```sql

```

### 5. 1587. Bank Account Summary II

Easy. `Users(account, name)` and `Transactions(trans_id, account, amount)`. Return names whose balance is strictly more than 10000. Join, `GROUP BY account`, `HAVING SUM(amount) > 10000`.

```sql

```

### 6. 1084. Sales Analysis III

Easy. `Product` and `Sales`. Return products that were sold in spring 2019 and in no other season. `GROUP BY` product and use `HAVING MIN(sale_date)` and `MAX(sale_date)` both inside `2019-01-01` to `2019-03-31`.

```sql

```
