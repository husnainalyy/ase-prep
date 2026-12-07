# Day 30 — SQL

**Topic:** Mix the tools

Today's four problems each use a tool you already have. Read the tool, then write the query without looking back at an old solution.

A name plus an initial is `CONCAT` and `LEFT`. A cutoff is the score sitting in position `capacity` after a descending sort. More seats than students means `-1`. The latest salary row is `MAX` of the date, joined back. A serial check is one `REGEXP` taken from the problem's own shape.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 77 easy, 45 medium.

### 1. 2504. Concatenate the Name and the Profession

Easy. `Person` has a name and a profession. Return the name with the first letter of the profession in parentheses, such as `Alex(S)`. `CONCAT(name, '(', LEFT(profession, 1), ')')`. Sort by that result descending.

```sql

```

### 2. 1988. Find Cutoff Score for Each School

Med. `Schools(school_id, capacity)` and `Exam(student_id, score)`. The same scores apply to every school. The cutoff is the score in position `capacity` when scores are sorted high to low. When the school has more seats than students, the cutoff is `-1`.

```sql

```

### 3. 2668. Find Latest Salaries

Easy. An employee can appear on more than one row. Keep one row per employee: the latest one. If the table has a date, that is `MAX(date)`. Join back so the name and salary come from that same row.

```sql

```

### 4. 3465. Find Products with Valid Serial Numbers

Easy. Read the serial shape on the problem page and write it as one `REGEXP`. A serial that fails the pattern is left out. Do not use `LIKE` for a pattern this specific.

```sql

```
