# Day 30 — DBMS

**Topic:** Choosing the tool

---

## 1. How do you choose the tool for a new problem?

### Answer

Name the shape of the answer before you write the query.

- One row per group, with a total: `GROUP BY` and an aggregate.
- Groups thrown away by a total: `HAVING`.
- Every left row, null when the right side is missing: `LEFT JOIN`.
- Left rows that have no match: left join and `IS NULL`.
- The detail of the earliest or latest row: aggregate the key, then join back.
- A column that accumulates down the sorted rows: `SUM() OVER (ORDER BY ...)`.
- A rank that does not skip after a tie: `DENSE_RANK`.
- A fixed list of categories turned into columns: one `CASE` per column.
- A pattern the problem describes character by character: `REGEXP`, not `LIKE`.

### Interview

I start from the shape of the result. One row per group is `GROUP BY`. Keeping unmatched left rows is a left join. Recovering the rest of an extreme row is aggregate-then-join-back. A running total or a rank is a window. A described text pattern is `REGEXP`. Choosing that shape first stops me from grouping away a column I still need.

#### Example

"The device used on the first login" is not a `MIN(device_id)`. The minimum applies to the date. The device is recovered by joining back to that date. Naming the shape saves the wrong aggregate.

---

## 2. What is an index, and when does it help a query like these?

### Answer

An index is a side structure that lets the database find rows without reading the whole table.

- A primary key is indexed automatically.
- An extra index helps a query that filters or joins on that column, such as `customer_id` or `event_date`.
- It also helps an `ORDER BY` on the indexed column when the index order matches.
- Every insert and update must maintain the index, so a table that is written constantly should not be indexed on every column.
- An index does not change the answer. It changes the time. A wrong query is still wrong, only faster. Write the result first, then think about indexes.

### Interview

An index speeds up filters, joins, and sorts on its column. The primary key already has one. I add an index for a foreign key or a date that queries constantly use. Indexes slow writes, because each write updates the index too. They never fix a wrong `WHERE` or a wrong join.

#### Example

A login table of millions of rows, queried by `player_id` and `event_date`, benefits from an index on `(player_id, event_date)`. The first-login query can then find one player's rows together instead of scanning every login in the system.
