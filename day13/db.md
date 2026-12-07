# Day 13 — DBMS

**Topic:** Many tables and optional matches

---

## 1. What is a CROSS JOIN, and when is it the right tool?

### Answer

A cross join pairs every row of the first table with every row of the second. It does not need a key.

- Ten students and five subjects produce 50 pairs.
- That grid is what you want when every pair must appear, including pairs that never happened.
- After the cross join, left-join the exam rows and `COUNT` the exam id. The count is 0 for a pair that never sat the exam.
- `COUNT(*)` is wrong there. It would count the empty pair as 1.
- A cross join of two large tables explodes. Use it only when both sides are small dimensions, such as students and subjects.

### Interview

A cross join builds every combination of two tables. I use it to force a zero into the report, then left-join the real events and count the event id so a missing event stays 0. `COUNT(*)` would hide those zeros.

#### Example

Every student is paired with Math even when that student never took Math. The left join finds no exam row, `COUNT(exam_id)` is 0, and the report still shows the student and Math.

---

## 2. How do you report rows that are missing from either of two tables?

### Answer

Each table can contain an id the other does not. One anti-join is not enough.

- Employees with no salary: left-join salaries and keep a null salary.
- Salaries with no employee: left-join employees and keep a null name.
- Stack the two results with `UNION`.
- `UNION` also removes a duplicate id. Use it when an id should appear once.
- Sort the combined result at the outside.

### Interview

When a row can be missing on either side, I write two anti-joins and stack them with `UNION`. One left join only sees gaps in the right table. The second left join, with the tables swapped, sees gaps in the other direction.

#### Example

Employee 2 has no salary row. Salary row 3 has no employee. The union returns both ids. A single left join from employees would have returned only employee 2.
