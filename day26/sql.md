# Day 26 — SQL

**Topic:** Join back to one answer

These are the same joins you already use. The new part is joining back to a single extreme.

The device of the first login: `MIN(event_date)` per player, then join to the activity row with that date and read `device_id`.

Total quantity of a product is `SUM(quantity)` grouped by product. The seller of the highest price is `MAX(price)`, joined back, and ties stay. A buyer who bought S8 and not iPhone is a `HAVING` on the two product names after the join.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 62 easy, 44 medium.

### 1. 512. Game Play Analysis II

Easy. `Activity(player_id, device_id, event_date, games_played)`. Return the device each player used on their first login. The first login is `MIN(event_date)` per player. Join back to pick `device_id`.

```sql

```

### 2. 1069. Product Sales Analysis II

Easy. `Sales(sale_id, product_id, year, quantity, price)`. Return each product and the total quantity sold. `GROUP BY product_id` and `SUM(quantity)`.

```sql

```

### 3. 1082. Sales Analysis I

Easy. `Product` and `Sales(seller_id, product_id, buyer_id, sale_date, quantity, price)`. Return the seller whose prices add up to the most. If several sellers share that total, return all of them.

```sql

```

### 4. 1083. Sales Analysis II

Easy. Return buyers who bought the product named S8 and did not buy the product named iPhone. Join sales to product, group by buyer, and use `HAVING` on the two names.

```sql

```
