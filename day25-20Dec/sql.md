# Day 25 — SQL

**Topic:** One more window, then a harder group

A running total per gender:

```sql
SUM(score_points) OVER (PARTITION BY gender ORDER BY day)
```

A second-degree follower appears both as someone who follows and as someone who is followed. Count the people who follow that user.

An active business beats the average of an event type, and it does so for more than one event type. Average `occurences` per `event_type` first. Then count, per business, how many of its rows beat that average.

An activity that is neither the busiest nor the quietest: count participants, compute the max and min of those counts, and keep the activities strictly between them.

---

## LeetCode

Write the query in the block. Paste it into LeetCode, choose MySQL, and submit.
After today: 58 easy, 44 medium.

### 1. 1308. Running Total for Different Genders

Med. `Scores(player_name, gender, day, score_points)`. For each gender, in date order, return the running total of points. `SUM(score_points) OVER (PARTITION BY gender ORDER BY day)`.

```sql

```

### 2. 614. Second Degree Follower

Med. `Follow(followee, follower)`. A user is a second-degree follower when they follow someone and at least one person follows them. That user appears in both columns. Count how many people follow them. Sort by follower.

```sql

```

### 3. 1126. Active Businesses

Med. `Events(business_id, event_type, occurences)`. The average of an event type is the average `occurences` of that type. A business is active when more than one of its event types beats that type's average.

```sql

```

### 4. 1355. Activity Participants

Med. Count people per activity. Return the activity names that are neither the largest count nor the smallest count. If every activity has the same count, the result is empty.

```sql

```
