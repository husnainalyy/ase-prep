# Day 18 — SQL

**Topic:** Conditional sums

`CASE` inside `SUM` splits one column into two totals.

```sql
SUM(CASE WHEN state = 'approved' THEN amount ELSE 0 END)
```

A buy subtracts and a sell adds: `SUM(CASE WHEN operation = 'Sell' THEN price ELSE -price END)`.

A rate is `AVG(action = 'confirmed')` after a left join, so a person with no rows becomes 0 rather than disappearing. Two different questions stacked with `UNION ALL` can be two separate selects, each ending in `LIMIT 1`.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 58 easy, 16 medium.

### 1. 1193. Monthly Transactions I

Med. `Transactions(id, country, state, amount, trans_date)`. `state` is `approved` or `declined`. Per month and country, return the count and sum of all rows, plus the count and sum of approved rows. Group by `DATE_FORMAT(trans_date, '%Y-%m')` and country. A declined amount adds 0 to the approved sum.

```sql

```

### 2. 1341. Movie Rating

Med. `Movies`, `Users`, and `MovieRating`. Return two rows. The first is the user who rated the most movies, with the name as the tie-break. The second is the highest average movie in February 2020, with the title as the tie-break. `UNION` the two one-row selects.

```sql

```

### 3. 1393. Capital Gain/Loss

Med. `Stocks(stock_name, operation, operation_day, price)`. `operation` is `Buy` or `Sell`. Gain for a stock is sell prices minus buy prices. `SUM(CASE WHEN operation = 'Sell' THEN price ELSE -price END)`, grouped by stock.

```sql

```

### 4. 1934. Confirmation Rate

Med. `Signups(user_id, time_stamp)` and `Confirmations(user_id, time_stamp, action)`. `action` is `confirmed` or `timeout`. The rate is confirmed messages divided by all messages. A user with no messages has rate 0. `LEFT JOIN`, then `AVG(action = 'confirmed')`, rounded to 2.

```sql

```
