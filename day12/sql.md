# Day 12 — SQL

**Topic:** Self join

A self join uses one table twice. Give each copy an alias.

```sql
SELECT e.name AS employee
FROM Employee e
JOIN Employee m ON e.managerId = m.id
WHERE e.salary > m.salary;
```

For dates, `DATEDIFF(a.recordDate, b.recordDate) = 1` means `a` is the next calendar day after `b`. Join a start row to an end row on the same machine and process when you need a duration.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 50 easy, 0 medium.

### 1. 181. Employees Earning More Than Their Managers

Easy. `Employee(id, name, salary, managerId)`. Join the table to itself so each row sits beside its manager. Keep employees whose salary is higher than that manager's salary.

```sql

```

### 2. 197. Rising Temperature

Easy. `Weather(id, recordDate, temperature)`. Return ids where the temperature is higher than the previous calendar day. Join the table to itself on `DATEDIFF(w1.recordDate, w2.recordDate) = 1`.

```sql

```

### 3. 1978. Employees Whose Manager Left the Company

Easy. `Employees(employee_id, name, manager_id, salary)`. Return employees whose salary is under 30000 and whose manager is not in the table. A null manager means the person has no manager, so do not treat that as a missing manager. Sort by `employee_id`.

```sql

```

### 4. 1661. Average Time of Process per Machine

Easy. `Activity(machine_id, process_id, activity_type, timestamp)`. `activity_type` is `start` or `end`. The time of a process is end minus start. Average that per machine. Join the table to itself on machine and process, one side start and the other end. Round to 3 places.

```sql

```
