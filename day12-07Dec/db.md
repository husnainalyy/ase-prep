# Day 12 — DBMS

**Topic:** Self join

---

## 1. What is a self join?

### Answer

A self join matches a table to itself. Each copy gets its own alias.

- One alias is the employee and the other is the manager. The link is `employee.managerId = manager.id`.
- The same shape compares a day with the previous day: `DATEDIFF(today, yesterday) = 1`.
- It also pairs a start event with an end event on the same machine and process.
- Without aliases the column names are ambiguous and the query is rejected.
- A self join is still an inner or a left join. The left form keeps employees whose manager id is null.

### Interview

A self join reads one table twice under two aliases. I use it when a row points at another row in the same table, such as an employee and a manager, or a day and the day before it. `DATEDIFF(a.date, b.date) = 1` is the test for the next calendar day.

#### Example

```sql
SELECT e.name
FROM Employee e
JOIN Employee m ON e.managerId = m.id
WHERE e.salary > m.salary;
```

`e` is the employee and `m` is the manager. The salary test happens after the two copies are side by side.

---

## 2. How do you measure a duration that is stored as two rows?

### Answer

A start row and an end row are two events. The duration is the difference of their timestamps.

- Join the activity table to itself on `machine_id` and `process_id`.
- One side has `activity_type = 'start'`. The other has `activity_type = 'end'`.
- Subtract the timestamps.
- Average that difference per machine.
- Round only at the end. Rounding each process and then averaging is a different number.

### Interview

When start and end are separate rows, I self-join them on the machine and the process, subtract the timestamps, and average per machine. The join condition includes the activity type so a start is never paired with another start.

#### Example

Machine 0 runs process 0 from timestamp 0.7 to 1.5. The duration is 0.8. The reported figure is the average of those durations for that machine, rounded to 3 places.
