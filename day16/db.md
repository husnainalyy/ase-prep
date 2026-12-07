# Day 16 — DBMS

**Topic:** CASE and consecutive rows

---

## 1. What does CASE do in a SELECT?

### Answer

`CASE` picks a value from conditions. It does not filter rows. Every input row still comes out, with a new label.

- `WHEN` tests are checked from top to bottom. The first true test wins.
- `ELSE` covers whatever remains.
- A tree uses three labels. A null parent is Root. An id that appears as someone else's parent is Inner. The rest are Leaf.
- The same expression belongs in `ORDER BY` or inside `SUM` when you need a conditional total.
- `CASE` is an expression. It is not a statement like `IF` in a programming language, though MySQL also has the `IF` function for two branches.

### Interview

`CASE` turns conditions into a value on each row. I use it to label a node as Root, Inner, or Leaf. The order of the `WHEN` branches matters because the first match wins. It filters nothing. `WHERE` does that.

#### Example

Node 1 has a null parent, so it is Root. Node 2's id appears in someone else's `p_id`, so it is Inner. Node 4 is nobody's parent, so it is Leaf.

---

## 2. How do you detect N identical values in a row?

### Answer

When the row ids are consecutive, a value repeats in a row if the next ids hold the same value.

- Join the table to itself on `id + 1`, and again on `id + 2`.
- Require all three copies to have the same `num`.
- `DISTINCT` the number, because a run of four produces two overlapping triples.
- This needs consecutive ids. A gap in the id breaks the chain even when the value repeats later.
- Seat swaps and consecutive free seats are the same neighborhood idea: look at `id + 1`.

### Interview

I self-join a log to the next id and the id after that, and I keep numbers that are equal on all three rows. `DISTINCT` stops a longer run from appearing twice. This works because the problem's ids increase by 1 with no gaps.

#### Example

Logs 1, 1, 1, 2 produce the number 1 once. The rows at positions 1-2-3 match. Positions 2-3-4 do not, because the last value is 2.
