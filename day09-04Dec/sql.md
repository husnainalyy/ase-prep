# Day 9 — SQL

**Topic:** INNER JOIN and LEFT JOIN

People:

| person_id | name  |
| --------- | ----- |
| 1         | Ali   |
| 2         | Sara  |
| 3         | Bilal |

Addresses. Bilal has none.

| address_id | person_id | city    | state  |
| ---------- | --------- | ------- | ------ |
| 1          | 1         | Lahore  | Punjab |
| 2          | 2         | Karachi | Sindh  |

Bonuses. Sara has none.

| person_id | bonus |
| --------- | ----- |
| 1         | 500   |
| 3         | 1500  |

---

## 1. Keep only matching rows with INNER JOIN.

### Answer

`INNER JOIN` keeps a row only when the other table has a match. `ON` says which columns have to be equal.

- `ON a.person_id = p.person_id` pairs an address with the person who has the same id.
- Ali matches Lahore. Sara matches Karachi. Bilal has no address, so he is dropped.
- A short name after the table is an alias. `People p` means later lines can write `p.name` instead of `People.name`.
- The columns you want go in the `SELECT`. Here that is the name, the city, and the state.

### Interview

I use `INNER JOIN` when both sides must exist: `FROM People p INNER JOIN Addresses a ON a.person_id = p.person_id`. Bilal has no address, so he is not in the result. Ali and Sara are.

#### Example

```sql
SELECT p.name, a.city, a.state
FROM People p
INNER JOIN Addresses a ON a.person_id = p.person_id;
```

| name | city    | state  |
| ---- | ------- | ------ |
| Ali  | Lahore  | Punjab |
| Sara | Karachi | Sindh  |

---

## 2. Keep every left row with LEFT JOIN.

### Answer

`LEFT JOIN` keeps every row of the left table. When the right table has no match, the right columns are `NULL`.

- People is on the left, so Ali, Sara, and Bilal all stay.
- Bilal’s city and state are `NULL`.
- Put the table you must not lose on the left.
- The match still belongs in `ON`. Ali’s id equals address 1. Sara’s id equals address 2. Bilal’s id equals nothing.

### Interview

I use `LEFT JOIN` when every person must appear, even with no address. People is the left table. Bilal comes back with a null city and a null state. Ali and Sara come back with their cities.

#### Example

```sql
SELECT p.name, a.city, a.state
FROM People p
LEFT JOIN Addresses a ON a.person_id = p.person_id;
```

| name  | city    | state  |
| ----- | ------- | ------ |
| Ali   | Lahore  | Punjab |
| Sara  | Karachi | Sindh  |
| Bilal | NULL    | NULL   |

---

## 3. Filter the right side after a LEFT JOIN.

### Answer

A `WHERE` test on a right-table column runs after the join. A normal comparison drops the unmatched left rows, because `NULL` fails that comparison.

- `bonus < 1000` keeps Ali, whose bonus is 500. Bilal’s 1500 fails. Sara’s bonus is `NULL`, and `NULL < 1000` is unknown, so a `WHERE` of that test alone would drop her too.
- `OR bonus IS NULL` puts the unmatched people back. Sara stays, with a null bonus.
- The join condition stays in `ON`. The bonus test stays in `WHERE`.
- The same pair of tests answers "bonus under 1000, or no bonus row".

### Interview

After a `LEFT JOIN` I keep a small bonus or a missing bonus with `WHERE bonus < 1000 OR bonus IS NULL`. Ali stays at 500. Sara stays because her bonus is null. Bilal is dropped at 1500.

#### Example

```sql
SELECT p.name, b.bonus
FROM People p
LEFT JOIN Bonuses b ON b.person_id = p.person_id
WHERE b.bonus < 1000 OR b.bonus IS NULL;
```

| name | bonus |
| ---- | ----- |
| Ali  | 500   |
| Sara | NULL  |

---

## LeetCode

The words above are enough for these four. Write each query yourself, then paste it into LeetCode and choose MySQL.

### 1. 175. Combine Two Tables

Easy. `Person(personId, lastName, firstName)` and `Address(addressId, personId, city, state)`. Return every person. When the person has no address, city and state stay null.

```sql
SELECT p.firstName, p.lastName, a.city, a.state
FROM Person p
LEFT JOIN Address a ON p.personId = a.personId;
```

### 2. 1068. Product Sales Analysis I

Easy. `Sales(sale_id, product_id, year, quantity, price)` and `Product(product_id, product_name)`. Return the product name, year, and price for each sale.

```sql
SELECT p.product_name, s.year, s.price
FROM Sales s
JOIN Product p ON s.product_id = p.product_id;
```

### 3. 1378. Replace Employee ID With The Unique Identifier

Easy. `Employees(id, name)` and `EmployeeUNI(id, unique_id)`. Return the unique id and the name. An employee with no unique id still appears, with a null unique id.

```sql
SELECT u.unique_id, e.name
FROM Employees e
LEFT JOIN EmployeeUNI u ON e.id = u.id;
```

### 4. 577. Employee Bonus

Easy. `Employee(empId, name, supervisor, salary)` and `Bonus(empId, bonus)`. Return the name and bonus for employees whose bonus is under 1000 or missing.

```sql
SELECT e.name, b.bonus
FROM Employee e
LEFT JOIN Bonus b ON e.empId = b.empId
WHERE b.bonus < 1000 OR b.bonus IS NULL;
```
