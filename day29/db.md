# Day 29 — DBMS

**Topic:** Strings of values and a self join of a dimension

---

## 1. What is GROUP_CONCAT?

### Answer

`GROUP_CONCAT` folds the values of a group into one string.

- `GROUP_CONCAT(city ORDER BY city SEPARATOR ', ')` lists cities alphabetically.
- `GROUP BY state` makes one row per state.
- `DISTINCT` inside it drops a repeated city.
- There is a length limit, `group_concat_max_len`. Interview answers rarely hit it. A huge list can be cut off silently.
- Sort inside `GROUP_CONCAT`. An outside `ORDER BY` sorts the states, not the cities inside the cell.

### Interview

`GROUP_CONCAT` returns the values of a group as one string. I put `ORDER BY` inside it when the problem wants the names alphabetically, and I set the separator the sample shows. The `GROUP BY` is still required. It decides how many result rows exist.

#### Example

Punjab contains Lahore and Multan. One row comes back for Punjab, and the cell reads `Lahore, Multan` when the cities are sorted.

---

## 2. How do you build every ordered pair from one team list?

### Answer

A team plays every other team at home. That is a self join that refuses a team against itself.

- Alias the team table as home and away.
- `ON home.team_id <> away.team_id`.
- Each pair appears twice in the output, once in each direction. That is the home-and-away season.
- Adding `home.team_id < away.team_id` would keep each matchup once and would be wrong for this problem.
- Points and goal difference are separate arithmetic on a results table. A win is 3 and a draw is 1. Sort by points, then goal difference, then goals scored.

### Interview

All home matches are a self join of teams where the ids differ. Both directions must remain, because each team hosts the other. I only add a less-than condition when the problem wants each unordered pair once.

#### Example

Teams A, B, and C produce six rows: A hosts B, A hosts C, B hosts A, B hosts C, C hosts A, and C hosts B.
