# Day 4 — SQL

**Topic:** Lists, limits, patterns, and updates

The theory below is the whole toolset for today. The LeetCode problems come after it.

---

## Theory

### IN

`IN` keeps a row when the column matches any value in a list. The list sits in parentheses, and the values are separated by commas.

- `department_id IN (10, 20)` is the short form of `department_id = 10 OR department_id = 20`.
- A value that is absent from the list fails the test.
- `NOT IN` keeps the rows that match none of the listed values.

```sql
WHERE department_id IN (10, 20)
```

### ORDER BY with several columns

`ORDER BY` can list more than one column. The first column sorts the rows. Each later column sorts only the rows that tied on the columns before it.

- A direction word applies to the column it follows. `ORDER BY gold DESC, silver DESC, bronze DESC, country` sorts the three medal columns high to low, then the country from A to Z.
- With no direction word, that column sorts low to high.
- Sorting does not drop rows.

### LIMIT

`LIMIT` stops the result after a set number of rows. It is the last clause, after `WHERE` and `ORDER BY`.

- `LIMIT 6` returns six rows.
- With no `ORDER BY`, the database chooses which rows count as first.
- Put `ORDER BY` first when "first" has to mean a real order, such as the lowest salaries or the highest rating.

```sql
ORDER BY salary
LIMIT 3;
```

### REGEXP

`REGEXP` matches text against a pattern. It belongs in `WHERE`. `LIKE` has `%` and `_`. `REGEXP` has a larger set of marks.

- `^` means the start of the text. `$` means the end.
- `[A-Za-z]` means one letter. `[0-9]` means one digit. A list inside `[]` means one character from that list.
- `*` means the piece just before it can repeat, including zero times.
- A plain `.` means any one character. A real dot is written `\\.`.
- On a typical MySQL collation the test ignores case.
- A mail rule is one pattern built from these marks: start with a letter, then any run of letters, digits, `_`, `.`, or `-`, then the exact ending `@leetcode.com`.

```sql
'^[A-Za-z][A-Za-z0-9_.-]*@leetcode\\.com$'
```

### UPDATE and IF

`UPDATE` writes new values into the stored table. `SELECT` only reads.

- `SET` names the column and the new value.
- `WHERE` limits which rows change. With no `WHERE`, every row is updated.
- `IF` has three parts: a test, the value when the test is true, and the value when it is false.
- `IF(sex = 'm', 'f', 'm')` turns `m` into `f` and every other stored value into `m`.
- A `SELECT` that uses `IF` shows the new value and leaves the table unchanged.

```sql
UPDATE Salary
SET sex = IF(sex = 'm', 'f', 'm');
```

---

## LeetCode

The theory above is enough for these four. Write each query yourself, then paste it into LeetCode and choose MySQL.

### 1. 620. Not Boring Movies

Easy. `Cinema(id, movie, description, rating)`. Keep rows with an odd id whose description is not `boring`. Sort by rating from high to low.

```sql
SELECT *
FROM Cinema
WHERE MOD(id,2)=1 AND description NOT LIKE 'boring'
ORDER BY rating DESC;
```

### 2. 1517. Find Users With Valid E-Mails

Easy. `Users(user_id, name, mail)`. Keep users whose mail starts with a letter, then contains only letters, digits, `_`, `.`, or `-`, and ends with `@leetcode.com`.

```sql
SELECT
    user_id, name, mail
FROM Users
WHERE
mail COLLATE utf8mb3_bin REGEXP '^[A-Za-z][A-Za-z0-9_.-]*@leetcode\\.com$'
```

### 3. 627. Swap Sex of Employees

Easy. `Salary(id, name, sex, salary)`. Swap `m` and `f` in the stored sex column.

```sql
UPDATE Salary
SET sex = IF(sex = 'm', 'f', 'm');
```
