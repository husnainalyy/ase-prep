# Day 29 — SQL

**Topic:** Lists, matches, and points

The latest time a bike was used is `MAX(end_time)` per bike.

Cities in one cell: `GROUP_CONCAT(city ORDER BY city SEPARATOR ', ')` grouped by state.

A league table is arithmetic plus a sort. A win is 3 points and a draw is 1. Goal difference is goals for minus goals against. Sort by points, goal difference, then goals for.

Every home-and-away match is a self join of teams where the two ids differ. Each pair appears twice, once in each direction.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 74 easy, 44 medium.

### 1. 2687. Bikes Last Time Used

Easy. Each ride has a bike and an end time. Return each bike and the latest time it was used. `MAX(end_time)` grouped by bike.

```sql

```

### 2. 3198. Find Cities in Each State

Easy. Group cities by state. Return the state and the city names in one cell, in alphabetical order. `GROUP_CONCAT(city ORDER BY city SEPARATOR ', ')`.

```sql

```

### 3. 3246. Premier League Table Ranking

Easy. A win is 3 points and a draw is 1. Goal difference is goals for minus goals against. Sort by points, then goal difference, then goals for, all high to low. Read the team-name tie-break on the sample.

```sql

```

### 4. 2339. All the Matches of the League

Easy. `Teams(team_id, team_name)`. Every team plays every other team at home. Pair the table with itself where the two ids differ. Return home team, away team, and the two names.

```sql

```
