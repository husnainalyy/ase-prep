# Day 4 — DSA

**Topic:** Arrays

---

## 1. Find the maximum subarray sum using Kadane's Algorithm.

### Answer

### Explanation

  

 

**Approach**

- Keep a running sum of the current piece of the array.
- After each number, save the running sum if it is the largest seen so far.
- When the running sum drops below zero, throw it away and start again from zero. A negative piece cannot help a later sum.

**Pattern:** Kadane's algorithm is used.

**Time complexity:** O(n)

**Space complexity:** O(1)

### Code

```cpp
#include <algorithm>
#include <climits>
#include <vector>
using namespace std;

class Solution {
public:
    int maxSubArray(vector<int>& nums) {
        int max_sum = INT_MIN;
        int curr_sum = 0;
        for (int i : nums) {
            curr_sum += i;
            max_sum = max(curr_sum, max_sum);
            if (curr_sum < 0) {
                curr_sum = 0;
            }
        }
        return max_sum;
    }
};
```

---

## 2. Solve the Two Sum problem.

### Answer

### Explanation

  

 

**Approach**

- Store each number with its index as you walk through the array.
- For the current number, the partner is `target` minus that number.
- If the partner is already in the map, the two indexes are the answer. Otherwise save the current number and keep going.

**Pattern:** The hash map pattern is used.

**Time complexity:** O(n)

**Space complexity:** O(n)

### Code

```cpp
#include <unordered_map>
#include <vector>
using namespace std;

class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        unordered_map<int, int> m;
        vector<int> ans;

        for (int i = 0; i < nums.size(); i++) {
            int first = nums[i];
            int second = target - first;

            if (m.find(second) != m.end()) {
                ans.push_back(i);
                ans.push_back(m[second]);
                break;
            }
            m[first] = i;
        }
        return ans;
    }
};
```

---

## 3. Merge two sorted arrays.

### Answer

### Explanation

  

 

**Approach**

- Keep one pointer on each sorted array.
- Compare the two current numbers and append the smaller one, then move that pointer forward.
- When one array runs out, append whatever is left in the other array.

**Pattern:** The two pointers pattern is used.

**Time complexity:** O(n + m)

**Space complexity:** O(n + m)

### Code

```cpp
#include <vector>
using namespace std;

class Solution {
public:
    vector<int> mergeArrays(vector<int>& arr1, vector<int>& arr2) {

        vector<int> ans;

        int i = 0;
        int j = 0;

        while (i < arr1.size() && j < arr2.size()) {

            if (arr1[i] < arr2[j]) {
                ans.push_back(arr1[i]);
                i++;
            }
            else {
                ans.push_back(arr2[j]);
                j++;
            }
        }

        while (i < arr1.size()) {
            ans.push_back(arr1[i]);
            i++;
        }

        while (j < arr2.size()) {
            ans.push_back(arr2[j]);
            j++;
        }

        return ans;
    }
};
```

---
