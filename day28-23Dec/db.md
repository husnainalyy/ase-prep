# Day 28 — DBMS

**Topic:** Pivot and labels

---

## 1. How do you turn row values into columns?

### Answer

Each output column is a conditional sum of the measure.

- Rows store a month name and a revenue.
- `SUM(CASE WHEN month = 'Jan' THEN revenue END)` becomes the January column.
- Repeat for each month. Group by the department id.
- A month with no row sums to null, which is what this report wants. Do not coalesce unless the problem asks for 0.
- This is a pivot. The month values must be known in advance so each one can be written as a column.

### Interview

I pivot a known list of categories with one `SUM(CASE WHEN category = ... THEN value END)` per output column, then group by the row key. Unknown categories cannot be pivoted this way, because SQL needs the column names before it runs.

#### Example

A department with a January revenue of 8000 and no February row shows 8000 under January and null under February.

---

## 2. How do you label a group from its average?

### Answer

Average first, inside the group. Put the label on that average with `CASE`.

- Restrict the rows before grouping. November 2019 is a `WHERE` on the date.
- `AVG(weather_state)` per country.
- 15 or below is Cold. 25 or above is Hot. The middle is Warm.
- The cutoffs belong on the average, not on a single day. One cold day does not make the month cold.
- Join the country table if the report wants the country name rather than the id.

### Interview

I filter the month, average the weather value per country, and wrap that average in `CASE` for Cold, Hot, and Warm. The label describes the month's average. It is not applied to each day and then counted.

#### Example

A country with daily states 10, 20, and 30 averages 20, which is Warm. Labeling each day and then picking the most common label would be a different problem.
