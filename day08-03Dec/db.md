# Day 8 — DBMS

**Topic:** HAVING and NULL

---

## 1. Why do aggregates ignore NULL, and when does that change the answer?

### Answer

`COUNT`, `SUM`, `AVG`, `MIN`, and `MAX` skip `NULL`. They do not treat it as zero.

- `COUNT(*)` counts rows. `COUNT(bonus)` counts rows where bonus is not null.
- `AVG(bonus)` divides by the number of known bonuses. A missing bonus does not pull the average down.
- `SUM` of an empty set of numbers is `NULL`, not 0. Wrap it in `COALESCE(SUM(distance), 0)` when a missing group should show 0.
- `NULL = NULL` is not true. `NULL <> 2` is not true either. Test a missing value with `IS NULL`.
- A yes-or-no average uses the comparison itself: `AVG(order_date = pref_date)` is the fraction of immediate orders, because true counts as 1 and false as 0.

### Interview

Aggregates skip nulls. `COUNT(*)` counts rows and `COUNT(column)` skips nulls in that column, so those two numbers differ when the column has gaps. `SUM` of no rows is null, so I wrap it in `COALESCE` when the report should show 0. Equality never matches null. I use `IS NULL`.

#### Example

A user with no rides has a null sum of distance. `COALESCE(SUM(distance), 0)` prints 0 for that user. Leaving the coalesce off prints null, and the sort then treats that user differently from a user who rode zero.

---

## 2. What is the clause order that HAVING depends on?

### Answer

The clauses run in a fixed order. Writing them in another order is a syntax error, and thinking about them in another order produces the wrong filter.

- `FROM` and `JOIN` build the working rows.
- `WHERE` drops rows.
- `GROUP BY` builds the groups.
- `HAVING` drops groups.
- `SELECT` computes the output columns.
- `ORDER BY` sorts, and `LIMIT` keeps the first rows of that sort.
- A condition on a single salary belongs in `WHERE`. A condition on a count belongs in `HAVING`.

### Interview

`WHERE` runs before the groups exist, and `HAVING` runs after. I never put `COUNT(*)` in the `WHERE` clause. The written order is `WHERE`, `GROUP BY`, `HAVING`, `ORDER BY`, `LIMIT`.

#### Example

```sql
SELECT class
FROM Courses
GROUP BY class
HAVING COUNT(*) >= 5;
```

Classes with fewer than five students are groups that `HAVING` throws away.
