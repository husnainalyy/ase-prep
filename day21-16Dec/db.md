# Day 21 — DBMS

**Topic:** Ties and "more than one"

---

## 1. How do you break a tie the way the problem asks?

### Answer

The extreme value is found first. The tie-break is a second aggregate or a second sort column.

- Highest grade per student: keep rows equal to `MAX(grade)` for that student.
- If two courses share that grade, the smallest `course_id` wins. That is `MIN(course_id)` on the surviving rows.
- A most-frequent product keeps every product whose count equals the customer's max count. This problem wants the ties, so do not add `LIMIT 1`.
- Read the sentence "if there is a tie" before choosing `LIMIT` or a second aggregate.
- `ORDER BY grade DESC, course_id LIMIT 1` also breaks this tie, inside a correlated query or a window of `ROW_NUMBER`.

### Interview

I find the extreme per group, then apply the tie-break the problem names. Highest grade and then smallest course id is a max followed by a min on the tied rows. When the problem says to keep ties, I join back to the max and I do not use `LIMIT 1`.

#### Example

A student scored 99 in courses 2 and 5. Both match the max grade. The smaller course id is 2, so the result is course 2.

---

## 2. What does "more than one" look like in HAVING?

### Answer

"More than one" is a distinct count of at least 2 inside the group.

- Same author, same viewer, same day, two articles: `HAVING COUNT(DISTINCT article_id) > 1`.
- The columns in `GROUP BY` define what "the same" means. Leave a column out and different days get merged.
- A shared 2015 investment value is the opposite test on a different column: that value's count is at least 2.
- A unique location is a count of 1 on `(lat, lon)`.
- The row passes only when both tests pass. One `WHERE` cannot express a count, so both tests are joins or `IN` lists built from grouped subqueries.

### Interview

I group by the columns that must be the same, and I use `HAVING COUNT(DISTINCT ...) > 1` for "more than one". A second condition, such as a unique location, is a separate grouped subquery. The final row has to satisfy both.

#### Example

A viewer reads two articles by author 7 on Monday and one article by author 7 on Tuesday. Only Monday passes, because Tuesday's distinct article count is 1.
