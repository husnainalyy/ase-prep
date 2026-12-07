# Day 28 — SQL

**Topic:** Pivot and a label from an average

Consecutive empty seats: self join seats whose ids differ by 1 and both are free. Return each id once.

A pivot turns month rows into month columns:

```sql
SUM(CASE WHEN month = 'Jan' THEN revenue END) AS Jan_Revenue
```

One `SUM(CASE ...)` per month, grouped by department id.

Weather in November 2019: average `weather_state` per country. 15 or below is Cold, 25 or above is Hot, otherwise Warm. Use `CASE` on the average.

Counting ranking rows per artist is `COUNT(*)` grouped by artist.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 70 easy, 44 medium.

### 1. 603. Consecutive Available Seats

Easy. `Cinema(seat_id, free)`. `free` is 1 when the seat is empty. Return seat ids that are empty and next to another empty seat. A seat is next to another when the ids differ by 1. Sort the ids.

```sql

```

### 2. 1179. Reformat Department Table

Easy. `Department(id, revenue, month)`. `month` is `Jan` through `Dec`. Return one row per id, with a column per month. `SUM(CASE WHEN month = 'Jan' THEN revenue END)` and the same for the other months.

```sql

```

### 3. 1294. Weather Type in Each Country

Easy. `Countries(country_id, country_name)` and `Weather(country_id, weather_state, day)`. Use November 2019 only. Cold when the average `weather_state` is 15 or less, Hot when it is 25 or more, otherwise Warm.

```sql

```

### 4. 2669. Count Artist Occurrences On Spotify Ranking List

Easy. The ranking table lists artists, and the same artist can appear on many rows. Count the rows per artist and sort by that count descending, then artist.

```sql

```
