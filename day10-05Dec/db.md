# Day 10 — DBMS

**Topic:** Finding rows that do not match

---

## 1. How do you find rows in one table that have no partner in another?

### Answer

Keep the left table and throw away the rows that did match.

- `LEFT JOIN` the other table.
- In `WHERE`, require the right table's key to be `NULL`.
- Those nulls are the rows the join failed to fill.
- This is the shape for "never ordered", "no transaction", and "no sale to RED".
- Filter the right table inside `ON` when the missing event is only for one year. A year test in `WHERE` would delete the unmatched rows you wanted to keep.

### Interview

I left-join the table that may be missing and keep `WHERE right_id IS NULL`. That returns the left rows with no partner. If the absence is "no order in 2020", I put the year in the `ON` clause so a customer with only a 2019 order still counts as having no 2020 order.

#### Example

```sql
SELECT c.name
FROM Customers c
LEFT JOIN Orders o ON c.id = o.customerId
WHERE o.id IS NULL;
```

A customer who never ordered has a null order id and stays in the result.

---

## 2. Why is NOT IN dangerous when the subquery can return NULL?

### Answer

`NOT IN` compares a value with every value in the list. A null in that list makes the comparison unknown.

- `x NOT IN (1, 2)` is the same as `x <> 1 AND x <> 2`.
- `x NOT IN (1, NULL)` includes `x <> NULL`, which is unknown.
- Unknown inside an `AND` drops the row. The query can return an empty result.
- `NOT EXISTS` and a left join with `IS NULL` do not have this trap.
- Use `NOT IN` only when the selected column is declared not null, or after you filter nulls out of the subquery.

### Interview

`NOT IN` against a subquery that might contain null can return no rows at all, because a comparison with null is unknown. I use `NOT EXISTS` or a left join plus `IS NULL` instead. Those two still return the rows that have no match.

#### Example

A salesperson who never sold to RED is easier as a left join from salesperson to the red orders, keeping null order ids. A `NOT IN` list of seller ids is safe only when that list cannot contain null.
