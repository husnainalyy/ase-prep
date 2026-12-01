# Day 6 — DBMS

**Topic:** SQL Fundamentals

---

## 1. Difference between DDL, DML, DQL, DCL, and TCL.

### Answer

The five groups differ by what they are allowed to change.

- **DDL** changes the structure. `CREATE`, `ALTER`, `DROP`, and `TRUNCATE` add, reshape, or remove tables. The rows are not the target. The design is.
- **DML** changes the rows and leaves the structure as it is. `INSERT` adds a row, `UPDATE` edits a row, and `DELETE` removes a row.
- **DQL** only reads. `SELECT` returns data and leaves both the rows and the structure unchanged.
- **DCL** changes permissions. `GRANT` allows a user to run a command. `REVOKE` takes that permission away. The table and its rows stay the same.
- **TCL** decides whether a group of row changes becomes permanent. `COMMIT` saves them. `ROLLBACK` undoes them back to the last commit. `SAVEPOINT` marks a point inside that group.
- Memory line: structure, rows, read, permission, save or undo.

### Interview

DDL changes the design of the database, with commands such as `CREATE`, `ALTER`, `DROP`, and `TRUNCATE`. DML changes the rows, with `INSERT`, `UPDATE`, and `DELETE`. DQL only reads, and its command is `SELECT`. DCL controls who is allowed to do what, with `GRANT` and `REVOKE`. TCL saves or undoes a transaction, with `COMMIT`, `ROLLBACK`, and `SAVEPOINT`. The short test is: structure, rows, read, permission, or save and undo.

#### Example

```sql
CREATE TABLE students (
    student_id INT PRIMARY KEY,
    name VARCHAR(50)
);

INSERT INTO students (student_id, name)
VALUES (1, 'Ali');

SELECT name FROM students;

GRANT SELECT ON students TO 'sara'@'localhost';

COMMIT;
```

`CREATE TABLE` is DDL and builds the table. `INSERT` is DML and adds Ali. `SELECT` is DQL and reads the name. `GRANT` is DCL and lets Sara read the table. `COMMIT` is TCL and makes the insert permanent.

---

## 2. Difference between DELETE, DROP, and TRUNCATE.

### Answer

All three remove something. They remove different things, and they belong to different command groups.

- **DELETE** is DML. It removes rows. A `WHERE` clause can limit which rows go. The table, its columns, and its indexes stay. Each removed row can fire a delete trigger. Inside a transaction, `ROLLBACK` can bring the rows back.
- **DROP** is DDL. It removes the table itself. The rows, the columns, the indexes, and the name are gone. The next query that names that table fails because the table is no longer there.
- **TRUNCATE** is DDL. It removes every row and keeps the empty table. It does not take a `WHERE` clause. It is faster than deleting the rows one by one because it releases the whole storage at once. In MySQL it also resets `AUTO_INCREMENT`, and it commits immediately, so `ROLLBACK` cannot bring those rows back.
- Memory line: `DELETE` removes chosen rows, `TRUNCATE` empties the table, `DROP` removes the table.

### Interview

`DELETE` removes rows and can use `WHERE`, so I can remove one employee and leave the table in place. It is DML, triggers run, and a transaction can roll it back. `TRUNCATE` removes every row, keeps the structure, and does not accept `WHERE`. It is DDL, it is faster, and in MySQL it resets the auto-increment counter and cannot be rolled back. `DROP` removes the table completely, including the structure. After `DROP`, the table name no longer exists.

#### Example

`students` holds Ali and Sara.

```sql
DELETE FROM students WHERE name = 'Ali';
```

Sara remains, and the `students` table still exists.

```sql
TRUNCATE TABLE students;
```

The table is still there, and both rows are gone.

```sql
DROP TABLE students;
```

The table is gone. A later `SELECT` from `students` fails.
