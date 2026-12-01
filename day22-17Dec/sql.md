# Day 22 — SQL

**Topic:** Include the zeros

A department with no students must still appear. `LEFT JOIN` from departments and `COUNT(student_id)`, not `COUNT(*)`.

Bought A and B but not C:

```sql
HAVING SUM(product_name = 'A') > 0
   AND SUM(product_name = 'B') > 0
   AND SUM(product_name = 'C') = 0
```

Odd and even money on one day is two conditional sums, and a missing side is 0. The most experienced employee in a project is `MAX(experience_years)` joined back. Ties stay.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 58 easy, 32 medium.

### 1. 580. Count Student Number in Departments

Med. `Departments(dept_id, dept_name)` and `Student(student_id, student_name, gender, dept_id)`. Return every department and its student count, including 0. `LEFT JOIN` from departments, `COUNT(student_id)`, sort by the count descending, then the department name.

```sql

```

### 2. 1398. Customers Who Bought Products A and B but Not C

Med. `Customers` and `Orders(order_id, customer_id, product_name)`. Return customers who bought A and bought B and never bought C. Group by customer and use `HAVING` with `SUM(product_name = 'A') > 0`, the same for B, and `SUM(product_name = 'C') = 0`.

```sql

```

### 3. 3220. Odd and Even Transactions

Med. Split each day's amount into odd and even transaction amounts. An amount is odd or even with `MOD(amount, 2)`. `SUM(CASE ...)` twice, grouped by the date. A missing side is 0.

```sql

```

### 4. 1077. Project Employees III

Med. `Project` and `Employee`. For each project, return the most experienced employee. Keep ties. Join, and keep rows whose experience equals `MAX(experience_years)` for that project.

```sql

```
