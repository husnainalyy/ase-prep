# Day 2 — SQL

**Topic:** Basic SELECT Queries

Use this table for the queries below.

| employee_id | name   | salary |
| ----------- | ------ | ------ |
| 1           | Ali    | 40000  |
| 2           | Bilal  | 60000  |
| 3           | Sara   | 55000  |
| 4           | Hassan | 30000  |

---

## 1. Find employees whose names start with the letter B.

### Answer

`LIKE` matches a pattern in text. `B%` means the name starts with B, and the rest can be anything.

- `WHERE name LIKE 'B%'` is the filter.
- `%` stands for any number of characters, including none.
- The letter before `%` is fixed, so the name must begin with B.
- In MySQL the usual collation ignores case, so `B%` also matches `bilal`.
- On this table only Bilal matches. Ali, Sara, and Hassan do not.

### Interview

I use `LIKE` with a percent sign: `SELECT * FROM Employees WHERE name LIKE 'B%'`. `B%` means the name starts with B. The result on this table is Bilal.

#### Example

```sql
SELECT *
FROM Employees
WHERE name LIKE 'B%';
```

| employee_id | name  | salary |
| ----------- | ----- | ------ |
| 2           | Bilal | 60000  |

---

## 2. Find employees whose names end with n.

### Answer

Put the percent sign first. `%n` means any characters, then an n at the end.

- `WHERE name LIKE '%n'` keeps names that end with n.
- `%` can be empty, so a name that is only `n` would also match.
- The pattern is case-insensitive on a typical MySQL collation, so `N` at the end matches too.
- On this table Hassan matches. Ali, Bilal, and Sara do not.
- A name such as `Noman` would not match, because it ends with m. A name such as `Ahsan` would match.

### Interview

The percent sign goes in front when the ending is fixed: `SELECT * FROM Employees WHERE name LIKE '%n'`. That keeps names ending in n. On this table the result is Hassan.

#### Example

```sql
SELECT *
FROM Employees
WHERE name LIKE '%n';
```

| employee_id | name   | salary |
| ----------- | ------ | ------ |
| 4           | Hassan | 30000  |

---

## 3. Count characters with CHAR_LENGTH.

### Answer

`CHAR_LENGTH` returns how many characters are in a text value. The result is a number, so it can be compared with `>`.

- `CHAR_LENGTH(name) > 4` keeps names longer than 4 letters.
- Bilal has 5 letters. Hassan has 6. Ali has 3 and Sara has 4, so those two fail a test of greater than 4.
- `LENGTH` counts bytes. For plain English letters the two functions match. For a letter that takes more than one byte, `LENGTH` is larger. Use `CHAR_LENGTH` when the question is about letters.
- The function wraps the column: `CHAR_LENGTH(name)`. The comparison stays in `WHERE`.

### Interview

I measure text with `CHAR_LENGTH`: `SELECT * FROM Employees WHERE CHAR_LENGTH(name) > 4`. That keeps Bilal and Hassan. I use `CHAR_LENGTH` rather than `LENGTH` because the question is about characters.

#### Example

```sql
SELECT *
FROM Employees
WHERE CHAR_LENGTH(name) > 4;
```

| employee_id | name   | salary |
| ----------- | ------ | ------ |
| 2           | Bilal  | 60000  |
| 4           | Hassan | 30000  |

---

## 4. Rebuild a name with UPPER, LOWER, LEFT, SUBSTRING, and CONCAT.

### Answer

These five functions take text apart and put it back together.

- `LEFT(name, 1)` is the first character. `LEFT('bilal', 1)` is `b`.
- `SUBSTRING(name, 2)` starts at the second character and keeps the rest. `SUBSTRING('bilal', 2)` is `ilal`.
- `UPPER` makes letters capital. `LOWER` makes them small. `UPPER('b')` is `B`. `LOWER('ILAL')` is `ilal`.
- `CONCAT` joins pieces into one string, with nothing added between them unless you put it there.
- `CONCAT(UPPER(LEFT(name, 1)), LOWER(SUBSTRING(name, 2)))` makes the first letter capital and the rest small. `bilal` becomes `Bilal`.
- The names in this table are already in that form, so the result looks unchanged. A stored value of `bILAL` would come back as `Bilal`.
- `AS` names the new column. `ORDER BY user_id` or `ORDER BY employee_id` sorts after the name is built.

### Interview

I rebuild the name with `CONCAT(UPPER(LEFT(name, 1)), LOWER(SUBSTRING(name, 2)))`. `LEFT` and `SUBSTRING` split it. `UPPER` and `LOWER` fix the case. `CONCAT` joins the two pieces. I sort with `ORDER BY` on the id.

#### Example

```sql
SELECT employee_id,
       CONCAT(UPPER(LEFT(name, 1)), LOWER(SUBSTRING(name, 2))) AS name
FROM Employees
ORDER BY employee_id;
```

| employee_id | name   |
| ----------- | ------ |
| 1           | Ali    |
| 2           | Bilal  |
| 3           | Sara   |
| 4           | Hassan |

---

## LeetCode

The words above are enough for these. Write each query yourself, then paste it into LeetCode and choose MySQL.

### 1. 1527. Patients With a Condition

Easy. `Patients(patient_id, patient_name, conditions)`. The conditions are words separated by spaces. Keep a patient who has a word that starts with `DIAB1`.

```sql
SELECT *
FROM Patients
WHERE conditions LIKE "DIAB1%"
   OR conditions LIKE "% DIAB1%";
```

### 2. 1683. Invalid Tweets

Easy. `Tweets(tweet_id, content)`. Return the ids of tweets whose content is longer than 15 characters.

```sql
SELECT tweet_id
FROM Tweets
WHERE CHAR_LENGTH(content) > 15;
```

### 3. 1667. Fix Names in a Table

Easy. `Users(user_id, name)`. Return each user id and the name with the first letter uppercase and the rest lowercase. Sort by `user_id`.

```sql
SELECT user_id,
    CONCAT(UPPER(LEFT(name,1)) , LOWER(SUBSTRING(name,2))) AS name
FROM Users
ORDER BY user_id;
```
