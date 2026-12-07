# Day 13 — SQL

**Topic:** Three tables and a cross join

A `CROSS JOIN` pairs every row of one table with every row of another. Use it when the zero groups matter, then `LEFT JOIN` the facts and `COUNT` only the matched id. `COUNT(*)` would count the zero rows too. `COUNT(exam_id)` does not.

```sql
SELECT s.student_id, s.student_name, sub.subject_name, COUNT(e.subject_name) AS attended_exams
FROM Students s
CROSS JOIN Subjects sub
LEFT JOIN Examinations e
  ON s.student_id = e.student_id AND sub.subject_name = e.subject_name
GROUP BY s.student_id, s.student_name, sub.subject_name;
```

`UNION` stacks two anti-joins when a row can be missing from either table.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 54 easy, 0 medium.

### 1. 1280. Students and Examinations

Easy. `Students`, `Subjects`, and `Examinations`. Every student pairs with every subject. Then count how many times that pair sat the exam, including zero. `CROSS JOIN` students and subjects, `LEFT JOIN` exams, `COUNT(exam row)`, group by student and subject. Sort by student id and subject name.

```sql

```

### 2. 1731. The Number of Employees Which Report to Each Employee

Easy. `Employees(employee_id, name, reports_to, age)`. For each manager, count the people who report to them and the average of those ages, rounded to 0 places. Self join. Sort by manager id.

```sql

```

### 3. 1965. Employees With Missing Information

Easy. `Employees(employee_id, name)` and `Salaries(employee_id, salary)`. Return ids that are missing a name or missing a salary. One `UNION` of the two anti-joins. Sort by `employee_id`.

```sql

```

### 4. 1789. Primary Department for Each Employee

Easy. `Employee(employee_id, department_id, primary_flag)`. `primary_flag` is `Y` or `N`. Return each employee's primary department. An employee in only one department has that department as primary even when the flag is `N`.

```sql

```
