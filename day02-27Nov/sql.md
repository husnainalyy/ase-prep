# Day 2 — SQL

**Topic:** Patterns and text

The theory below is the whole toolset for today. The LeetCode problems come after it.

---

## Theory

### LIKE

`LIKE` matches text against a pattern. It belongs in `WHERE`.

- `%` stands for any characters, including none.
- `'B%'` means the text starts with B. The rest can be anything.
- `'%n'` means the text ends with n. The start can be anything.
- `'%Ali%'` means those letters appear anywhere: at the start, in the middle, or at the end.
- A space can be part of the pattern. `'% DIAB1%'` matches a word that starts after a space.
- On a typical MySQL collation the test ignores case, so `B%` matches `bilal`.
- `NOT LIKE` keeps the rows that fail the pattern.

```sql
WHERE name LIKE 'B%'
WHERE conditions LIKE 'DIAB1%' OR conditions LIKE '% DIAB1%'
```

### CHAR_LENGTH

`CHAR_LENGTH` returns how many characters are in a text value. The result is a number, so it can be compared.

- `CHAR_LENGTH(content) > 15` keeps text longer than 15 characters.
- The function wraps the column. The comparison stays in `WHERE`.
- `LENGTH` counts bytes. For plain English letters the two numbers match. A character that takes more than one byte makes `LENGTH` larger.
- A question about letters uses `CHAR_LENGTH`.

```sql
CHAR_LENGTH(content) > 15
```

### Building a string

These functions take text apart and put it back together. They can appear in the `SELECT` list. `AS` names the new column.

- `LEFT(name, 1)` is the first character. The second argument is how many characters to take.
- `SUBSTRING(name, 2)` starts at position 2 and keeps the rest. The first character is position 1.
- `UPPER` makes letters capital. `LOWER` makes them small.
- `CONCAT` joins pieces into one string. It adds nothing between them unless you put a separator in the argument list.
- The usual fix for a name is the first character in upper case, joined to the rest in lower case.

```sql
CONCAT(UPPER(LEFT(name, 1)), LOWER(SUBSTRING(name, 2)))
```

`ORDER BY` still sorts the finished rows. Sorting by `user_id` is independent of the rebuilt name.

---

## LeetCode

The theory above is enough for these. Write each query yourself, then paste it into LeetCode and choose MySQL.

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
