# Day 9 — DBMS

**Topic:** Joins

---

## 1. What is a JOIN, and how is it different from storing everything in one table?

### Answer

A join reads two tables at once by matching a key. Each table keeps one kind of fact.

- The match is usually a foreign key to a primary key, such as `personId`.
- `INNER JOIN` returns a row only when both tables have the match.
- `LEFT JOIN` returns every row from the left table. The right side is null when the match is missing.
- The condition goes in `ON`. Putting a right-table test in `WHERE` silently turns a left join into an inner join.
- One person can have no address. The person table is the left side when that person must still appear.

### Interview

A join combines tables through a shared key so a fact is stored once. An inner join keeps matches only. A left join keeps the left table and fills nulls on the right when there is no match. I put the table I must not lose on the left, and I put the match in `ON`.

#### Example

```sql
SELECT p.firstName, p.lastName, a.city, a.state
FROM Person p
LEFT JOIN Address a ON p.personId = a.personId;
```

Allen has no address, so his city and state are null. Bob matches New York. An inner join would have dropped Allen.

---

## 2. Difference between a primary key and a foreign key.

### Answer

A primary key identifies a row inside its own table. A foreign key points at a primary key in another table.

- `personId` in Person is a primary key. Two people do not share it.
- `personId` in Address is a foreign key. It says which person lives there.
- The primary key is unique and not null. A foreign key may repeat, because two addresses can belong to one person, and it may be null when the relationship is optional.
- Joins use this pair: `ON Address.personId = Person.personId`.
- The database can reject an address whose person id does not exist. That rule is the foreign key constraint.

### Interview

A primary key identifies one row and cannot be null or repeated. A foreign key is a copy of that key in another table, used to point back. Joins match the foreign key to the primary key. The foreign key may repeat and, when the link is optional, may be null n.

#### Example

Person 2 is Bob. Address rows with `personId` 2 are Bob's addresses. Address `personId` 3 points at nobody in the example, so a left join from Person never uses that address.
