# Day 17 — DBMS

**Topic:** The first or latest row in a group

---

## 1. How do you keep only the earliest row of each group?

### Answer

Find the earliest key per group, then join back to the detail.

- `MIN(year)` per product is the first year.
- Join sales to that result on product and year.
- Quantity and price then come from the matching sale, not from the aggregate.
- If two sales share that first year, both stay. Add another rule only when the problem says to break the tie.
- The same pattern with `MIN(order_date)` is each customer's first order. Immediate-delivery percentage is computed only on those rows.

### Interview

I aggregate the earliest key per group, then join back to the original table on the group and that key. The join recovers the columns that `MIN` cannot carry, such as quantity and price. Ties on the earliest key all survive.

#### Example

Product 1 sold in 2019 and again in 2020. `MIN(year)` is 2019. The join returns the 2019 quantity and price and leaves the 2020 row out.

---

## 2. How do you find the value that was in effect on a given date?

### Answer

A price history stores each change with a date. The price on a day is the latest change on or before that day.

- Restrict changes to `change_date <= '2019-08-16'`.
- `MAX(change_date)` per product is the change that applies.
- Join back to read `new_price`.
- A product with no change on or before that day is missing from this result. `UNION` those products with the default price, which this problem sets at 10.
- Putting the date test in the wrong place either uses a future price or drops the default.

### Interview

The effective price is the latest change on or before the target date. I take `MAX(change_date)` per product under that date and join back for the price. Products with no earlier change get the default price through a `UNION`.

#### Example

A product changes to 20 on 1 August and to 30 on 1 September. On 16 August the effective price is 20. The September row is ignored because it is after the target day.
