# Day 11 — DBMS

**Topic:** Aggregate after a join

---

## 1. Why do you join before you group?

### Answer

The aggregate needs the columns of both tables on the same row.

- A project row holds an employee id. The years of experience live on the employee row.
- The join produces one row per assignment, with the years attached.
- `GROUP BY project_id` then averages those years.
- `WHERE` on the joined rows, such as a month, runs before the group.
- `HAVING` on the sum runs after the group. That is how "units in February at least 100" and "balance over 10000" are written.

### Interview

I join so each row carries every column the aggregate needs, then I group. Filters on a single sale, such as the month, go in `WHERE`. Filters on the total, such as a balance over 10000, go in `HAVING`. The average of a joined column is `AVG` of that column after the join.

#### Example

```sql
SELECT project_id, ROUND(AVG(experience_years), 2) AS average_years
FROM Project
JOIN Employee USING (employee_id)
GROUP BY project_id;
```

Each project shows the mean experience of the people assigned to it.

---

## 2. How do you average a price that changes over time?

### Answer

A product's price belongs to a date range. A sale must join the price row that covers the sale date.

- The join condition is the product id and `purchase_date BETWEEN start_date AND end_date`.
- Money for a sale is `price * units`.
- The average price is `SUM(price * units) / SUM(units)`, not `AVG(price)`, because a price used for more units weighs more.
- Round to 2 places when the problem asks for a currency figure.
- Products that never sold do not appear in an inner join. Use a left join and coalesce when they must show 0.

### Interview

I join a sale to the price period that contains its date. The average selling price is total revenue divided by total units, which is `SUM(price * units) / SUM(units)`. A plain `AVG(price)` would treat a one-unit sale and a thousand-unit sale as equal.

#### Example

A unit sold on 15 March picks the price row whose start is on or before 15 March and whose end is on or after 15 March. Two such units at 10 and one unit at 20 average to `40 / 3`, not `(10 + 20) / 2`.
