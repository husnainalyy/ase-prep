# Day 26 — DBMS

**Topic:** Joining back to one fact

---

## 1. How do you recover a column that was not in the aggregate?

### Answer

`MIN` and `MAX` return a single value. The other columns on that same row have to be joined back.

- The first login date is `MIN(event_date)` per player.
- Join the activity table on player and that date.
- `device_id` on the joined row is the device used that day.
- If two devices share the exact first timestamp, the problem's statement says whether to keep both. Read it before adding `LIMIT`.
- This is the same join-back used for a max salary and a first year.

### Interview

An aggregate throws away the columns it did not aggregate. I join the original table back on the group key and the aggregated value to recover them. The first-login device is the device on the row whose date equals `MIN(event_date)` for that player.

#### Example

Player 1 logged in on 1 March from device 2 and on 2 May from device 3. The minimum date is 1 March, and the join returns device 2.

---

## 2. How do you test that someone bought one named product and not another?

### Answer

Names live on the product table, so the sale must be joined to it first.

- Join sales to products.
- Group by the buyer.
- `HAVING SUM(product_name = 'S8') > 0` means they bought an S8.
- `AND SUM(product_name = 'iPhone') = 0` means they never bought an iPhone.
- A buyer of neither product fails the S8 test and stays out.

### Interview

I join the sales to the product names, group by buyer, and use `HAVING` to require one name and forbid the other. Counting with `SUM(name = ...)` is the same set test as bought-A-and-B-not-C.

#### Example

A buyer of an S8 and a keyboard passes. A buyer of an S8 and an iPhone fails the second test. A buyer of only a keyboard fails the first test.
