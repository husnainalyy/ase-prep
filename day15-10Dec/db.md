# Day 15 — DBMS

**Topic:** Subqueries and the Nth salary

---

## 1. What is a subquery?

### Answer

A subquery is a query inside another query. It runs as a value, a list, or a table.

- A scalar subquery returns one value, such as the company-wide max salary.
- A list subquery is used with `IN` or with a comparison.
- A table subquery goes in `FROM` or `JOIN` and must have an alias.
- `WHERE salary < (SELECT MAX(salary) FROM Employee)` uses a scalar subquery to exclude the top salary.
- If a scalar subquery returns no row, the outer select receives `NULL`. That is why the second-highest query is wrapped in a select and returns null for a one-row table.

### Interview

A subquery is a select nested inside another statement. A scalar subquery returns one value and becomes null when it returns nothing. I use that for the second highest salary: distinct salaries, sort descending, skip one with `OFFSET 1`, and wrap the whole thing so a missing second salary is null rather than an empty result.

#### Example

```sql
SELECT (
    SELECT DISTINCT salary
    FROM Employee
    ORDER BY salary DESC
    LIMIT 1 OFFSET 1
) AS SecondHighestSalary;
```

Salaries 300, 200, and 100 return 200. A table with only 100 returns null.

---

## 2. How do you find the highest salary in each department?

### Answer

The maximum is per department, and the name lives on the employee row.

- Group employees by department and take `MAX(salary)`.
- Join that result to the employee rows on department and salary.
- Everyone who ties for the maximum stays.
- Join the department table to print the department name.
- A manager report uses the same `HAVING`: group by `managerId` and keep counts of at least 5, then join back for the name.

### Interview

I compute `MAX(salary)` per department in a subquery and join it back on both the department and the salary. The join keeps every employee who earns that maximum, so ties are not lost. I then join the department table for the name.

#### Example

Sales has two people on 80000 and one on 50000. The subquery says Sales maxes at 80000. The join returns both people on 80000 and drops the one on 50000.
