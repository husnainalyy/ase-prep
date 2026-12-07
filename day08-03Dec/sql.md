# Day 8 — SQL

**Topic:** HAVING

Use this table for the queries below.

| employee_id | name   | salary | department_id |
| ----------- | ------ | ------ | ------------- |
| 1           | Ali    | 40000  | 10            |
| 2           | Bilal  | 60000  | 20            |
| 3           | Alina  | 75000  | 10            |
| 4           | Hassan | 30000  | 30            |
| 5           | Sara   | 90000  | 20            |
| 6           | Usman  | 55000  | 10            |
| 7           | Hina   | 48000  | 40            |

---

## 1. Keep a group with HAVING.

### Answer

`HAVING` filters groups. `WHERE` filters rows, and it runs before the groups exist, so it cannot use `COUNT` or `SUM`.

- The usual order is `WHERE`, then `GROUP BY`, then `HAVING`, then `ORDER BY`, then `LIMIT`.
- `HAVING COUNT(*) >= 2` keeps departments with at least two people. Department 10 has 3. Department 20 has 2. Hassan’s department and Hina’s department have 1, so they drop.
- The same test on a class list keeps a class whose student count is at least 5.
- Two columns in the `GROUP BY` make one group per pair. `GROUP BY actor_id, director_id` with `HAVING COUNT(*) >= 3` keeps pairs who appear at least three times.

### Interview

I filter groups with `HAVING`: `GROUP BY department_id HAVING COUNT(*) >= 2`. That keeps department 10 and department 20. `WHERE` would have to test a person’s own row. It cannot test the size of the group.

#### Example

```sql
SELECT department_id, COUNT(*) AS people
FROM Employees
GROUP BY department_id
HAVING COUNT(*) >= 2;
```

| department_id | people |
| ------------- | ------ |
| 10            | 3      |
| 20            | 2      |

---

## 2. Take the largest value that appears once.

### Answer

A value that appears once is a group whose `COUNT(*)` is 1. `HAVING` keeps those groups. `MAX` of that result is the largest of them.

- Wrap the grouped query and take `MAX` on the outside. The inner query returns the values. The outer query returns one number.
- On this table every salary is different, so every salary passes `HAVING COUNT(*) = 1`. The largest is 90000.
- If Ali and Usman both earned 40000, that salary would have a count of 2 and would drop. The `MAX` would then be taken from the salaries that remained.
- When every value repeats, the inner query returns no rows. `MAX` of no rows is `NULL`.

### Interview

I find values that appear once with `GROUP BY salary HAVING COUNT(*) = 1`. I wrap that query and take `MAX`. On this table every salary is unique, so the result is 90000. If every salary were repeated, the result would be `NULL`.

#### Example

```sql
SELECT MAX(salary) AS biggest_once
FROM (
    SELECT salary
    FROM Employees
    GROUP BY salary
    HAVING COUNT(*) = 1
) singles;
```

| biggest_once |
| ------------ |
| 90000        |

---

## 3. A rate inside each group.

### Answer

A rate inside a group is an average of a yes-or-no test, then times 100. `ROUND(..., 2)` keeps two decimal places.

- `salary > 50000` is 1 or 0 on each row. `AVG` of that, inside a department, is the share of people above 50000.
- Department 10 is Ali no, Alina yes, Usman yes. That is 2 out of 3, so 66.67.
- Department 20 is Bilal and Sara, both yes, so 100.00. Department 30 and department 40 are 0.00.
- `ORDER BY high_pay_rate DESC, department_id` puts the highest rate first. The two zeros tie, so the department id breaks that tie: 30 then 40.
- `HAVING` can drop a group that has nothing to measure. A click rate ignores an ad that was never clicked or viewed by keeping groups whose click-or-view count is above 0.

### Interview

Inside each group I average a yes-or-no test and round it: `ROUND(100 * AVG(salary > 50000), 2)` grouped by `department_id`. Department 20 is 100.00 and department 10 is 66.67. I sort the rate high to low, and I use `HAVING` when a group with no measured rows should disappear.

#### Example

```sql
SELECT department_id,
       ROUND(100 * AVG(salary > 50000), 2) AS high_pay_rate
FROM Employees
GROUP BY department_id
ORDER BY high_pay_rate DESC, department_id;
```

| department_id | high_pay_rate |
| ------------- | ------------- |
| 20            | 100.00        |
| 10            | 66.67         |
| 30            | 0.00          |
| 40            | 0.00          |

---

## LeetCode

The words above are enough for these four. Write each query yourself, then paste it into LeetCode and choose MySQL.

### 1. 596. Classes With at Least 5 Students

Easy. `Courses(student, class)`. Return classes that have at least 5 students.

```sql
SELECT class
FROM Courses
GROUP BY class
HAVING COUNT(DISTINCT student) >= 5;
```

### 2. 619. Biggest Single Number

Easy. `MyNumbers(num)`. A single number appears once. Return the largest one, or `NULL` when every number repeats.

```sql
SELECT MAX(num) AS num
FROM (
    SELECT num
    FROM MyNumbers
    GROUP BY num
    HAVING COUNT(*) = 1
) singles;
```

### 3. 1050. Actors and Directors Who Cooperated At Least Three Times

Easy. `ActorDirector(actor_id, director_id, timestamp)`. Return actor and director pairs who worked together at least three times.

```sql
SELECT actor_id, director_id
FROM ActorDirector
GROUP BY actor_id, director_id
HAVING COUNT(*) >= 3;
```

### 4. 1322. Ads Performance

Easy. `Ads(ad_id, user_id, action)`. `action` is `Clicked` or `Viewed`. CTR is clicks divided by clicks plus views, times 100. An ad that was never clicked or viewed has a CTR of 0. Round to 2 places. Sort by CTR from high to low, then by `ad_id`.

```sql
SELECT ad_id,
       IFNULL(ROUND(SUM(action = 'Clicked') / SUM(action IN ('Clicked', 'Viewed')) * 100, 2), 0) AS ctr
FROM Ads
GROUP BY ad_id
ORDER BY ctr DESC, ad_id;
```
