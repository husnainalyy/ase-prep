# Day 5 — DBMS

**Topic:** SQL Fundamentals

---

## 1. What is SQL, and why is it used?

### Answer

SQL is the language used to talk to a relational database. You describe the data you want, and the DBMS does the work of finding it.

- SQL stands for Structured Query Language.
- It creates and changes the structure, and it reads and changes the rows.
- `SELECT` reads rows. `INSERT`, `UPDATE`, and `DELETE` change rows. `CREATE TABLE` defines a table.
- One language works across products. The same idea of `SELECT` runs on MySQL, PostgreSQL, Oracle, and SQL Server.
- You say what you want, such as every employee in department 10. You do not write the steps the disk must take.
- A precise query is safer than opening the storage files and editing them by hand.

### Interview

SQL is Structured Query Language, the language we use with a relational database. We use it to create tables and to insert, read, update, and delete rows. It is used because the same language works on MySQL, PostgreSQL, and the other relational products, and because we describe the result we want instead of editing the stored files ourselves.

#### Example

```sql
SELECT name
FROM students
WHERE city = 'Lahore';
```

That one sentence asks for the names of students who live in Lahore. The DBMS chooses how to search the table and returns the names.

---

## 2. What are the different categories of SQL commands?

### Answer

SQL commands are grouped by the job they do. Interviews expect five groups.

- **DDL, Data Definition Language:** defines or changes the structure. `CREATE` makes a table. `ALTER` changes it. `DROP` removes it. `TRUNCATE` empties it and keeps the table.
- **DML, Data Manipulation Language:** changes the rows. `INSERT` adds a row. `UPDATE` changes a row. `DELETE` removes a row.
- **DQL, Data Query Language:** reads data. `SELECT` is the command. Some books place `SELECT` inside DML. In an interview, name it as DQL, then say it is sometimes grouped with DML.
- **DCL, Data Control Language:** decides who may do what. `GRANT` gives a permission. `REVOKE` takes it back.
- **TCL, Transaction Control Language:** finishes or cancels a group of changes. `COMMIT` saves them. `ROLLBACK` undoes them. `SAVEPOINT` marks a point you can return to.
- Memory line: define, change rows, query, control access, control the transaction.

### Interview

There are five categories. DDL defines the structure, with `CREATE`, `ALTER`, `DROP`, and `TRUNCATE`. DML changes rows, with `INSERT`, `UPDATE`, and `DELETE`. DQL reads data with `SELECT`. DCL controls permissions with `GRANT` and `REVOKE`. TCL controls a transaction with `COMMIT`, `ROLLBACK`, and `SAVEPOINT`. Some people count `SELECT` as part of DML, so DQL is the name to mention and then explain.

#### Example

```sql
CREATE TABLE students (
    student_id INT PRIMARY KEY,
    name VARCHAR(50)
);

INSERT INTO students (student_id, name)
VALUES (1, 'Ali');

SELECT name FROM students WHERE student_id = 1;

GRANT SELECT ON students TO 'sara'@'localhost';

COMMIT;
```

`CREATE TABLE` is DDL. `INSERT` is DML. `SELECT` is DQL. `GRANT` is DCL. `COMMIT` is TCL.
