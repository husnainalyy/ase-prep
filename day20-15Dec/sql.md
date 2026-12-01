# Day 20 — SQL

**Topic:** Windows that look backward

The last person who fits is a running weight. Keep running totals at or under 1000 and take the last of those rows.

```sql
SUM(weight) OVER (ORDER BY turn) AS total
```

A 7-day restaurant window sums the amount of today and the six days before it. Only start reporting once a day has six earlier days in the table.

Friend counts count both ends of an accepted request. `UNION ALL` the requester id and the accepter id, then `COUNT(*)`. The id with the largest count is the answer. `ORDER BY COUNT(*) DESC LIMIT 1`.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 58 easy, 24 medium.

### 1. 550. Game Play Analysis IV

Med. `Activity(player_id, device_id, event_date, games_played)`. A player counts when they log in again on the day after their first login. Divide those players by the number of players. Round to 2. First find `MIN(event_date)` per player, then look for `first + 1 day`.

```sql

```

### 2. 1204. Last Person to Fit in the Bus

Med. `Queue(person_id, person_name, weight, turn)`. People board in `turn` order. The limit is 1000. Return the last person whose running weight is still at most 1000. `SUM(weight) OVER (ORDER BY turn)`, then keep rows at or under 1000 and take the highest turn.

```sql

```

### 3. 1321. Restaurant Growth

Med. `Customer(customer_id, name, visited_on)`. Sum the amount per day. For each day that has a full 7-day window, return that day, the 7-day amount, and the average rounded to 2. A window of the 6 days before the current day plus today.

```sql

```

### 4. 602. Friend Requests II: Who Has the Most Friends

Med. `RequestAccepted(requester_id, accepter_id, accept_date)`. A friend count adds both directions. Stack requester and accepter with `UNION ALL`, count per id, and return the id with the largest count.

```sql

```
