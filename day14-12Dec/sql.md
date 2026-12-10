# Day 14 — SQL

**Topic:** Duplicates, delete, and a count joined back

Duplicates are a `GROUP BY` with `HAVING COUNT(*) > 1`.

Deleting them keeps the smallest id:

```sql
DELETE p1
FROM Person p1
JOIN Person p2 ON p1.email = p2.email AND p1.id > p2.id;
```

To show a group's size on every member, aggregate in a subquery and join it back:

```sql
SELECT e.employee_id, t.team_size
FROM Employee e
JOIN (
    SELECT team_id, COUNT(*) AS team_size
    FROM Employee
    GROUP BY team_id
) t ON e.team_id = t.team_id;
```

A date window such as "the 30 days ending on a day" is `activity_date BETWEEN DATE_SUB('2019-07-27', INTERVAL 29 DAY) AND '2019-07-27'`.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 58 easy, 0 medium.

### 1. 182. Duplicate Emails

Easy. `Person(id, email)`. Return emails that appear more than once. `GROUP BY email HAVING COUNT(*) > 1`.

```sql

```

### 2. 196. Delete Duplicate Emails

Easy. `Person(id, email)`. This is a `DELETE`. Keep the smallest id for each email and delete the other rows. Delete a row when another row has the same email and a smaller id.

```sql

```

### 3. 1141. User Activity for the Past 30 Days I

Easy. `Activity(user_id, session_id, activity_date, activity_type)`. From `2019-07-27` back through the 30 days ending that day, count distinct active users per day. Filter the date range, then `GROUP BY activity_date`.

```sql

```

### 4. 1303. Find the Team Size

Easy. `Employee(employee_id, team_id)`. Beside each employee, show how many people share that `team_id`. Count per team, then join that count back to every employee.

```sql

```
