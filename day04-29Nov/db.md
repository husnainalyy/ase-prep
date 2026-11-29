# Day 4 — DBMS

**Topic:** Fundamentals

---

## 1. Difference between SQL and MySQL.

### Answer

SQL is the language you write. MySQL is the software that stores the database and runs that language.

- SQL stands for Structured Query Language. It is the standard way to ask a relational database for data.
- `SELECT`, `INSERT`, `UPDATE`, and `DELETE` are SQL statements.
- MySQL is a DBMS product. It keeps the tables and carries out the SQL you send it.
- MySQL is one product that understands SQL. PostgreSQL, Oracle, and SQL Server understand SQL too.
- You can write SQL for any of those products. The sentence is SQL. The program that answers it is MySQL.

### Interview

SQL is the language used to work with a relational database. MySQL is a database management system that stores the data and runs SQL. The same kind of SQL also runs on PostgreSQL, Oracle, and SQL Server. SQL is the language. MySQL is one product that speaks it.

#### Example

```sql
SELECT name
FROM students
WHERE student_id = 1;
```

That sentence is SQL. If the `students` table lives in MySQL, MySQL is the program that reads the sentence and returns Ali.

---

## 2. What are the different types of databases?

### Answer

Databases are grouped by the shape they use to store data. Interviews expect the relational type and the four common NoSQL types.

- **Relational:** data sits in tables of rows and columns, linked by keys. MySQL and PostgreSQL are relational.
- **Document:** one record is a document, usually JSON, and documents in a collection need not share the same fields. MongoDB is a document database.
- **Key-value:** one key leads to one value, like a dictionary. Redis is a key-value store. It is used for fast lookups such as a login session.
- **Column-family:** values are stored in column groups, which suits very wide tables and huge amounts of data. Cassandra is a column-family database.
- **Graph:** items are nodes and the relationships are edges. Neo4j is a graph database. It fits data where the links matter most, such as friends of friends.
- Memory line: tables, documents, keys, columns, graphs.

### Interview

A relational database stores tables linked by keys, such as MySQL. The other common group is NoSQL, which has four shapes. A document database such as MongoDB stores JSON-like records. A key-value store such as Redis maps one key to one value. A column-family database such as Cassandra stores data in column groups for very large tables. A graph database such as Neo4j stores items and the links between them.

#### Example

A school fits a relational database: students, classes, and fees are regular tables. A product catalog, where one product has a color and another has three sizes and a video, fits documents. A session id that points at the logged-in user fits a key-value store. A social app that must find friends of friends fits a graph.

---

## 3. Difference between SQL and NoSQL databases.

### Answer

A SQL database stores related tables with a fixed plan. A NoSQL database stores data in another shape, and that shape can change from one record to the next.

- A SQL database is relational. The schema names the tables and columns before the rows go in.
- Every row in a table has the same columns. Tables point at each other with keys.
- SQL is the usual choice when the data is regular and each update must stay correct, such as fees, orders, and bank balances. A transfer finishes fully or it does not happen.
- NoSQL is a group name, not one product. Document, key-value, column-family, and graph databases are NoSQL.
- In a document database, one record can have a field that the next record does not have. You can add that field without rewriting every old record.
- NoSQL is often chosen when the records change shape, the data is very large, or it must spread across many servers.
- MySQL is a SQL database. MongoDB is a NoSQL database.

### Interview

A SQL database keeps data in related tables with a fixed schema, and we query it with SQL. It is the usual choice for regular data that must stay correct, such as accounts and orders. A NoSQL database uses another shape, such as documents, key-value pairs, columns, or graphs. The records can differ from each other, and the data can spread across many servers. MySQL is SQL. MongoDB is NoSQL.

#### Example

A bank stores accounts in a SQL table. Every account has an id, a customer id, and a balance, and a transfer must not lose money. A user profile can live in MongoDB: Ali's document has a nickname and one address, and Sara's document has three addresses and a photo list. Those two documents do not need the same fields.
