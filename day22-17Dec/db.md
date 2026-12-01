# Day 22 — DBMS

**Topic:** Zeros and set tests

---

## 1. Why does COUNT(*) show 1 for an empty match?

### Answer

The left row exists, so `COUNT(*)` counts it. The match did not.

- `COUNT(*)` counts rows in the group after the join.
- A department with no students still produces one joined row, full of nulls on the student side.
- `COUNT(student_id)` skips that null and returns 0.
- The left table has to be the one that must survive. Starting from students drops the empty departments.
- Sort by the count, and put the name sort second so equal counts stay stable.

### Interview

I count the id from the optional table, not `COUNT(*)`, when a missing match must display as 0. `COUNT(*)` counts the surviving left row and prints 1. The join is a left join from the table that owns the groups, such as departments.

#### Example

The history department has no students. A left join yields one row with a null student id. `COUNT(student_id)` is 0. `COUNT(*)` is 1 and would be wrong.

---

## 2. How do you test that a set contains A and B and not C?

### Answer

Collapse the orders of one customer and test the products with sums.

- `SUM(product_name = 'A') > 0` means A was bought at least once.
- The same test for B.
- `SUM(product_name = 'C') = 0` means C never appears.
- `HAVING` holds all three tests.
- A customer with no orders never enters this group. That is correct, because they did not buy A and B.

### Interview

After grouping by customer, I use `HAVING` with three comparisons: A at least once, B at least once, and C never. A boolean comparison inside `SUM` counts the matching rows. This is safer than three separate joins.

#### Example

A customer ordered A, B, and A again. The A sum is 2, the B sum is 1, and the C sum is 0. The customer is returned. Adding one order of C makes the C sum 1 and removes them.
