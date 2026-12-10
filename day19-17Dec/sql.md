# Day 19 — SQL

**Topic:** Rank and a running sum

`DENSE_RANK` gives ties the same rank and does not skip the next number.

```sql
SELECT score, DENSE_RANK() OVER (ORDER BY score DESC) AS `rank`
FROM Scores;
```

A running total keeps the rows and adds a column:

```sql
SUM(games_played) OVER (PARTITION BY player_id ORDER BY event_date)
```

`PARTITION BY` starts the sum over for each player. The window frame for `SUM() OVER (ORDER BY ...)` in MySQL is "everything up to the current row."

The day-after-first-login fraction uses `MIN(event_date)` per player, then checks for a row on that date plus one day. Divide those players by all players.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 58 easy, 20 medium.

### 1. 1907. Count Salary Categories

Med. `Accounts(account_id, income)`. Categories are `Low Salary` under 20000, `Average Salary` from 20000 to 50000, and `High Salary` above 50000. Return all three names and the counts, including a category with 0. Build the three names, `LEFT JOIN` the accounts, and `COUNT` the account id.

```sql

```

### 2. 1532. The Most Recent Three Orders

Med. `Customers` and `Orders`. Return each customer's three latest orders. Rank orders inside each customer by `order_date` descending and `order_id` descending. Keep rank 1, 2, and 3. `ROW_NUMBER` or a correlated count of later orders both work.

```sql

```

### 3. 178. Rank Scores

Med. `Scores(id, score)`. Rank the scores high to low. Ties share a rank and the next rank does not skip: 1, 2, 2, 3. That is `DENSE_RANK() OVER (ORDER BY score DESC)`.

```sql

```

### 4. 534. Game Play Analysis III

Med. `Activity(player_id, device_id, event_date, games_played)`. For each player and date, return the games played so far. That is a running sum: `SUM(games_played) OVER (PARTITION BY player_id ORDER BY event_date)`.

```sql

```
