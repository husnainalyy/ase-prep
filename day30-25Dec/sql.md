# Day 30 — SQL

**Topic:** Database Design and Query Challenges

---

## 1. Write a query using a CTE to find employees earning above their department's average salary.

### Answer



### Code

```sql

```

---

## 2. Write a query using ROW_NUMBER() to remove duplicate records while retaining one record per email.

### Answer



### Code

```sql

```

---

## 3. Write a query using CASE WHEN to categorize employees into low, medium, and high salary groups.

### Answer



### Code

```sql

```

---

---

## Practice

Solve these yourself. Interviewers ask them with a CTE, `ROW_NUMBER`, and `CASE`. Use `Employees(employee_id, name, salary, email, department_id)` and `Orders(order_id, customer_id, order_date)`.

### Task 1. With a CTE, list the employees in departments that have more people than the average department.

```sql

```

### Task 2. With `ROW_NUMBER`, keep only the latest order for each customer.

```sql

```

### Task 3. With `CASE`, label each salary `Below average` or `Average or above`, compared with the company average.

```sql

```
