# Day 27 — DBMS

**Topic:** A scalar total next to each group

---

## 1. When is the denominator a subquery instead of a column?

### Answer

Sometimes the bottom of a percentage is the whole table, not the group.

- Contest percentage is people in that contest divided by all people in `Users`.
- The numerator is `COUNT(DISTINCT user_id)` per contest.
- The denominator is `(SELECT COUNT(*) FROM Users)`, one number, the same for every contest.
- Dividing by the people who registered would inflate every percentage.
- Round to 2, then sort by the percentage descending and the contest id ascending.

### Interview

When the percentage is "out of everyone", the denominator is a scalar subquery of the whole parent table, not the count of the current group. Contest attendance is registered users in that contest divided by every user. I round to 2 and sort by the percentage, then the id.

#### Example

Three users exist. Two of them registered for contest 1. The percentage is `200 / 3`, rounded to 66.67, not 100.

---

## 2. How do you return every group that ties for the maximum size?

### Answer

`ORDER BY COUNT(*) DESC LIMIT 1` returns one group and hides a tie.

- Count employees per project.
- The maximum of those counts is a scalar subquery.
- Keep projects whose count equals that maximum.
- Two projects with the same winning size both come back.
- Use `LIMIT 1` only when the problem promises a unique winner or tells you the tie-break.

### Interview

I compare each group's count with the maximum count, instead of using `LIMIT 1`, whenever a tie must be kept. The maximum is a subquery over the grouped counts. Projects that equal it are all returned.

#### Example

Projects A and B each have 4 employees, and project C has 2. The maximum is 4. A and B are both returned.
