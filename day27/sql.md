# Day 27 — SQL

**Topic:** A total beside each group

Warehouse volume is `units * Width * Length * Height`, summed per warehouse.

The shortest gap on a line is `MIN(ABS(p1.x - p2.x))` from a self join where the two points differ.

Contest percentage divides the contest's users by every user in `Users`, not by the users who registered. That denominator is a scalar subquery: `(SELECT COUNT(*) FROM Users)`.

The project with the most employees is a count per project, kept where the count equals the maximum of those counts.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 66 easy, 44 medium.

### 1. 1571. Warehouse Manager

Easy. `Warehouse(name, product_id, units)` and `Products(product_id, product_name, Width, Length, Height)`. Volume of one product is `Width * Length * Height`. A warehouse total is `SUM(units * that volume)`.

```sql

```

### 2. 613. Shortest Distance in a Line

Easy. `Point(x)`. Each x is unique. Return the smallest distance between two points. Join the table to itself where the two x values differ, then `MIN(ABS(p1.x - p2.x))`.

```sql

```

### 3. 1633. Percentage of Users Attended a Contest

Easy. `Users(user_id, user_name)` and `Register(contest_id, user_id)`. For each contest, the percentage is its users divided by all users in `Users`, times 100. Round to 2 places. Sort by percentage descending, then `contest_id`.

```sql

```

### 4. 1076. Project Employees II

Easy. `Project(project_id, employee_id)`. Return the project or projects with the most employees. Count per project, then keep the counts equal to the maximum count.

```sql

```
