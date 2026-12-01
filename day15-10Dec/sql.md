# Day 15 — SQL

**Topic:** Second highest and Nth salary

`LIMIT 1 OFFSET 1` after a distinct descending sort is the second value. Wrapping it as a scalar subquery returns `NULL` when the offset falls off the end.

```sql
SELECT (
    SELECT DISTINCT salary
    FROM Employee
    ORDER BY salary DESC
    LIMIT 1 OFFSET 1
) AS SecondHighestSalary;
```

For the Nth salary, set `N = N - 1` before the offset. MySQL then accepts `OFFSET N`.

The highest salary in each department is `MAX(salary)` grouped by department, joined back to the employees who earn that maximum. Ties stay. A manager with five reports is `GROUP BY managerId HAVING COUNT(*) >= 5`.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 58 easy, 4 medium.

### 1. 176. Second Highest Salary

Med. `Employee(id, salary)`. Return the second distinct salary in a column named `SecondHighestSalary`. When it does not exist, return `NULL`. Select one value: `(SELECT DISTINCT salary FROM Employee ORDER BY salary DESC LIMIT 1 OFFSET 1)`.

```sql

```

### 2. 177. Nth Highest Salary

Med. Fill the function body. `SET N = N - 1` first, because older MySQL rejects an expression in `OFFSET`. Then `SELECT DISTINCT salary FROM Employee ORDER BY salary DESC LIMIT 1 OFFSET N`. An empty result becomes `NULL`.

```sql

```

### 3. 184. Department Highest Salary

Med. `Employee(id, name, salary, departmentId)` and `Department(id, name)`. Return the department name and the employee name for the highest salary in that department. Ties stay. Join, and compare the salary with `MAX(salary)` grouped by department.

```sql

```

### 4. 570. Managers with at Least 5 Direct Reports

Med. `Employee(id, name, department, managerId)`. Return the names of managers who have at least five people reporting to them. `GROUP BY managerId HAVING COUNT(*) >= 5`, then join back for the name.

```sql

```
