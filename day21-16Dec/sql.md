# Day 21 — SQL

**Topic:** The best row inside a group

Ties must follow the problem's rule. Highest grade, then smallest course id: filter to `MAX(grade)` for that student, then take `MIN(course_id)` among those rows.

A most-frequent product is the same shape with `COUNT(*)` instead of `MAX(grade)`. Keep every product that matches the customer's maximum count.

"More than one article by the same author on the same day" is `GROUP BY viewer_id, view_date, author_id HAVING COUNT(DISTINCT article_id) > 1`.

Shared value plus a unique location is two tests: `tiv_2015` appears on another row, and the `(lat, lon)` pair appears once.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 58 easy, 28 medium.

### 1. 1112. Highest Grade For Each Student

Med. `Enrollments(student_id, course_id, grade)`. Return each student's highest grade. If several courses share it, take the smallest `course_id`. Compare the grade with `MAX(grade)` for that student, then take `MIN(course_id)` among those rows.

```sql

```

### 2. 1596. The Most Frequently Ordered Products for Each Customer

Med. `Customers`, `Orders`, and `OrderItems` or `Products`. For each customer, return the product they ordered most often. Ties stay. Count per customer and product, then keep the counts that equal that customer's maximum.

```sql

```

### 3. 1149. Article Views II

Med. `Views(article_id, author_id, viewer_id, view_date)`. Return viewers who, on one day, viewed more than one article by the same author. Group by viewer, view date, and author, and keep groups with at least two distinct articles.

```sql

```

### 4. 585. Investments in 2016

Med. `Insurance(pid, tiv_2015, tiv_2016, lat, lon)`. Sum `tiv_2016` for people who share a 2015 value with someone else and whose location is unique. Round to 2. Two locations match when both `lat` and `lon` match.

```sql

```
