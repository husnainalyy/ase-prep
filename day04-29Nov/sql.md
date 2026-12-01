# Day 4 — SQL

**Topic:** Basic SELECT Queries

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

## 1. Retrieve employees whose department IDs are in a given list.

### Answer

`IN` keeps a row when the column matches any value in a list. It is the short form of several `OR` tests.

- `WHERE department_id IN (10, 20)` keeps department 10 and department 20.
- The same test written out is `department_id = 10 OR department_id = 20`.
- A department that is not in the list is dropped. Here 30 and 40 are dropped.
- The list goes inside parentheses, and the values are separated by commas.
- On this table Ali, Bilal, Alina, Sara, and Usman pass. Hassan and Hina do not.

### Interview

I use `IN` for a list of allowed values: `SELECT * FROM Employees WHERE department_id IN (10, 20)`. That is the same as checking 10 or 20. The result is Ali, Bilal, Alina, Sara, and Usman.

#### Example

```sql
SELECT *
FROM Employees
WHERE department_id IN (10, 20);
```

| employee_id | name  | salary | department_id |
| ----------- | ----- | ------ | ------------- |
| 1           | Ali   | 40000  | 10            |
| 2           | Bilal | 60000  | 20            |
| 3           | Alina | 75000  | 10            |
| 5           | Sara  | 90000  | 20            |
| 6           | Usman | 55000  | 10            |

---

## 2. Retrieve the first six records from a table.

### Answer

`LIMIT` stops the result after a set number of rows. `LIMIT 6` returns six rows and leaves the rest out.

- `LIMIT` comes at the end of the query, after `WHERE` and `ORDER BY` if those are present.
- There is no `WHERE` here, so every row is eligible, and only the first six are returned.
- On this table Hina is the seventh row, so she is left out.
- Without `ORDER BY`, the database chooses which rows count as first. Add `ORDER BY` when "first" must mean a real order, such as the six highest salaries.
- `LIMIT` is the MySQL form. SQL Server writes `SELECT TOP 6`, and standard SQL can write `FETCH FIRST 6 ROWS ONLY`.

### Interview

In MySQL I cap the result with `LIMIT`: `SELECT * FROM Employees LIMIT 6`. That returns six rows. If I need a defined order, I add `ORDER BY` before `LIMIT`. On this table the seventh employee, Hina, is left out.

#### Example

```sql
SELECT *
FROM Employees
LIMIT 6;
```

| employee_id | name   | salary | department_id |
| ----------- | ------ | ------ | ------------- |
| 1           | Ali    | 40000  | 10            |
| 2           | Bilal  | 60000  | 20            |
| 3           | Alina  | 75000  | 10            |
| 4           | Hassan | 30000  | 30            |
| 5           | Sara   | 90000  | 20            |
| 6           | Usman  | 55000  | 10            |

---

## 3. Retrieve employees in descending order of salary.

### Answer

`ORDER BY` sorts the rows. `DESC` sorts from high to low.

- `ORDER BY salary DESC` puts the largest salary first.
- `ASC` sorts from low to high. If you write neither word, the sort is ascending, so say `DESC` when you want the largest first.
- Sorting does not remove rows. Every employee is still in the result.
- The sort is applied to the rows that passed `WHERE`. This query has no `WHERE`, so all seven are sorted.
- On this table Sara is first at 90000 and Hassan is last at 30000.

### Interview

I sort with `ORDER BY` and use `DESC` for high to low: `SELECT * FROM Employees ORDER BY salary DESC`. Sara comes first and Hassan comes last. Leaving out `DESC` would put the smallest salary first.

#### Example

```sql
SELECT *
FROM Employees
ORDER BY salary DESC;
```

| employee_id | name   | salary | department_id |
| ----------- | ------ | ------ | ------------- |
| 5           | Sara   | 90000  | 20            |
| 3           | Alina  | 75000  | 10            |
| 2           | Bilal  | 60000  | 20            |
| 6           | Usman  | 55000  | 10            |
| 7           | Hina   | 48000  | 40            |
| 1           | Ali    | 40000  | 10            |
| 4           | Hassan | 30000  | 30            |

---

## 4. Sort by a second column when the first one ties.

### Answer

`ORDER BY` can list more than one column. The first column sorts the rows. The next column sorts only the rows that tied on the first.

- `ORDER BY department_id, salary DESC` groups the departments from low id to high id. Inside one department the larger salary comes first.
- Department 10 ties on the first column. Alina is 75000, Usman is 55000, and Ali is 40000, so that is the order inside department 10.
- A word written after one column applies to that column only. `DESC` on salary does not change the department sort. The department sort stays low to high because no word is written after it.
- The same shape sorts medals: gold high to low, then silver, then bronze, and a last column for the country name from A to Z.

### Interview

I break a tie with a second column: `SELECT * FROM Employees ORDER BY department_id, salary DESC`. The department decides the big order. Salary decides the order inside one department. Each column gets its own `ASC` or `DESC`.

#### Example

```sql
SELECT name, salary, department_id
FROM Employees
ORDER BY department_id, salary DESC;
```

| name   | salary | department_id |
| ------ | ------ | ------------- |
| Alina  | 75000  | 10            |
| Usman  | 55000  | 10            |
| Ali    | 40000  | 10            |
| Sara   | 90000  | 20            |
| Bilal  | 60000  | 20            |
| Hassan | 30000  | 30            |
| Hina   | 48000  | 40            |

---

## 5. Match text with REGEXP.

### Answer

`REGEXP` keeps a row when the text matches a pattern. `LIKE` has `%` and `_`. `REGEXP` has a larger set of marks.

- `^` means the start of the text. `$` means the end.
- `name REGEXP '^A'` keeps names that start with A. On this table that is Ali and Alina.
- `[A-Za-z]` means one letter. `[0-9]` means one digit. A list inside `[]` means one character from that list.
- `*` means the piece just before it can repeat, including zero times. `[A-Za-z0-9_.-]*` means letters, digits, `_`, `.`, or `-`, any number of them.
- A plain `.` in a pattern means any one character. A real dot is written `\\.`.
- On a typical MySQL collation the test ignores case, so `^A` matches `ali` too.
- A mail that starts with a letter, then only those characters, and ends with `@leetcode.com`, is one pattern built from these marks: `'^[A-Za-z][A-Za-z0-9_.-]*@leetcode\\.com$'`.

### Interview

I use `REGEXP` when `LIKE` is too small for the rule. `^` is the start and `$` is the end. Brackets list the allowed characters, and `*` lets that list repeat. A real dot in the pattern is written `\\.`.

#### Example

```sql
SELECT name
FROM Employees
WHERE name REGEXP '^A';
```

| name  |
| ----- |
| Ali   |
| Alina |

---

## 6. Change stored rows with UPDATE and IF.

### Answer

`UPDATE` writes new values into the table. `SELECT` only reads.

- `SET` names the column and the new value.
- `IF` has three parts: a test, the value when the test is true, and the value when it is false. `IF(sex = 'm', 'f', 'm')` turns `m` into `f` and every other value into `m`.
- `WHERE` limits which rows change. With no `WHERE`, every row is updated.
- A `SELECT` with `IF` shows the new value and leaves the table as it is. Run that first when you want to see the swap.

Use this small table for the swap.

| id | name  | sex |
| -- | ----- | --- |
| 1  | Ali   | m   |
| 2  | Sara  | f   |
| 3  | Bilal | m   |

### Interview

I swap two stored values with `UPDATE` and `IF`: `UPDATE Staff SET sex = IF(sex = 'm', 'f', 'm')`. `IF` picks `f` when the current value is `m`, and `m` otherwise. I check the swap with a `SELECT` before I write it.

#### Example

```sql
SELECT name, IF(sex = 'm', 'f', 'm') AS swapped
FROM Staff;
```

| name  | swapped |
| ----- | ------- |
| Ali   | f       |
| Sara  | m       |
| Bilal | f       |

```sql
UPDATE Staff
SET sex = IF(sex = 'm', 'f', 'm');
```

---

## Practice

Solve these yourself on the table above. Interviewers ask them with `WHERE`, `IN`, `LIKE`, `ORDER BY`, and `LIMIT`.

### Task 1. Employees in department 10 or department 30 who earn more than 50,000.

```sql
SELECT *
FROM employees
WHERE salary > 50000
   AND department_id IN (10,30);
```

### Task 2. Employees whose names start with A, highest salary first.

```sql
SELECT *
FROM employees
WHERE name LIKE "A%"
   ORDER BY salary DESC;
```

### Task 3. The three lowest-paid employees.

```sql
SELECT *
FROM employees
ORDER BY salary
LIMIT 3;
```

---

## LeetCode

The words above are enough for these four. Write each query yourself, then paste it into LeetCode and choose MySQL.

### 1. 2377. Sort the Olympic Table

Easy. `Olympic` has the country and its gold, silver, and bronze counts. Sort by gold, then silver, then bronze, all high to low. Break a remaining tie by country name from A to Z.

```sql

```

### 2. 620. Not Boring Movies

Easy. `Cinema(id, movie, description, rating)`. Keep rows with an odd id whose description is not `boring`. Sort by rating from high to low.

```sql

```

### 3. 1517. Find Users With Valid E-Mails

Easy. `Users(user_id, name, mail)`. Keep users whose mail starts with a letter, then contains only letters, digits, `_`, `.`, or `-`, and ends with `@leetcode.com`.

```sql

```

### 4. 627. Swap Sex of Employees

Easy. `Salary(id, name, sex, salary)`. Swap `m` and `f` in the stored sex column.

```sql

```
