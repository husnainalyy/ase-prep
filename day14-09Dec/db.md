# Day 14 — DBMS

**Topic:** Duplicates and DELETE

---

## 1. How do you find duplicate values, and how do you delete the extra copies?

### Answer

A duplicate is a value whose group has more than one row.

- `GROUP BY email HAVING COUNT(*) > 1` lists the emails.
- Deleting them is a different statement. LeetCode 196 wants `DELETE`, and it checks the table afterward.
- Keep the smallest id. Delete a row when another row has the same email and a smaller id.
- That is a self join in the `DELETE`.
- `DELETE` removes rows and leaves the table. `DROP` would remove the table. `TRUNCATE` would empty every row, including the copies you meant to keep.

### Interview

I find duplicates with `GROUP BY` and `HAVING COUNT(*) > 1`. I delete them by joining the table to itself and removing the row with the larger id. The smallest id for each email remains. This must be a `DELETE`, not a `SELECT` that merely shows the keepers.

#### Example

```sql
DELETE p1
FROM Person p1
JOIN Person p2 ON p1.email = p2.email AND p1.id > p2.id;
```

john@example.com on ids 1 and 3 keeps id 1. The row with id 3 is deleted.

---

## 2. How do you attach a group's size to every member of the group?

### Answer

The count is one number per group. The report wants that number repeated on every member.

- Compute the count in a subquery, grouped by the team.
- Join it back to the original table on the team id.
- Each employee then has a `team_size` beside their own id.
- Selecting the count without the join would return one row per team, not one row per employee.
- The same shape puts a department's max salary back on each employee who earns it.

### Interview

I aggregate in a subquery, then join that result to the detail rows. The subquery has one row per group. The join repeats that row onto every member. That is how each employee sees the size of their own team.

#### Example

Team 8 has three people. The subquery returns `(8, 3)`. Joining it back gives three employee rows, each showing 3.
