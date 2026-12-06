# Day 9 — DSA

**Topic:** Searching and Sorting

---

## 1. Implement Binary Search using recursion.

### Answer

### Explanation

  

 

**Approach**

- The array must be sorted. Each call receives the current `left` and `right`.
- If `left` has passed `right`, the target is absent and the call returns `-1`.
- The middle value is compared with the target. A match returns that index.
- A smaller middle searches the right half with a new call. A larger middle searches the left half.

**Pattern:** Binary search is used.

**Time complexity:** O(log n)

**Space complexity:** O(log n)

### Code

```cpp
#include <iostream>
#include <vector>
using namespace std;

class Solution {
public:
    int binarySearch(vector<int>& nums, int target, int left, int right) {
        if(left>right){
            return -1;
        }

        int middle =(left+right)/2;
        if(nums[middle]==target){
            return middle;
        }
        if(nums[middle]<target){
            return binarySearch(nums, target,middle+1, right );
        }else{
            return binarySearch(nums, target,left, middle-1 );
        }
       
    }
};

int main() {
    Solution obj;

    vector<int> nums = {1, 3, 5, 7, 9};
    int target = 7;

    int ans = obj.binarySearch(nums, target, 0, nums.size() - 1);

    cout << ans;

    return 0;
}
```

---

## 2. Find the first and last occurrence of an element in a sorted array.

### Answer

### Explanation

  

 

**Approach**

- Run binary search once for the leftmost index. When the middle equals the target, keep searching to the left by setting `right` to `middle - 1`.
- After that search, `left` sits on the first match. If that position is outside the array or holds a different value, the target is missing and the answer is `{-1, -1}`.
- Run binary search again for the rightmost index. When the middle equals the target, keep searching to the right by setting `left` to `middle + 1`.
- After that search, `right` sits on the last match. Return the two indexes.

**Pattern:** Binary search is used twice.

**Time complexity:** O(log n)

**Space complexity:** O(1)

### Code

```cpp
#include <iostream>
#include <vector>
using namespace std;

class Solution {
public:
    vector<int> searchRange(vector<int>& nums, int target) {

        int left = 0;
        int right = nums.size() - 1;
        int middle = 0;

        // First occurrence
        while (left <= right) {

            middle = left + (right - left) / 2;

            if (nums[middle] == target) {
                right = middle - 1;
            }
            else if (nums[middle] < target) {
                left = middle + 1;
            }
            else {
                right = middle - 1;
            }
        }

        int start = left;

        // Check if target exists
        if (start >= nums.size() || nums[start] != target) {
            return {-1, -1};
        }

        left = 0;
        right = nums.size() - 1;

        // Last occurrence
        while (left <= right) {

            middle = left + (right - left) / 2;

            if (nums[middle] == target) {
                left = middle + 1;
            }
            else if (nums[middle] > target) {
                right = middle - 1;
            }
            else {
                left = middle + 1;
            }
        }

        int end = right;

        return {start, end};
    }
};

int main() {

    Solution obj;

    vector<int> nums = {1, 2, 2, 2, 3, 4, 5};
    int target = 2;

    vector<int> ans = obj.searchRange(nums, target);

    for (int index : ans) {
        cout << index << " ";
    }

    return 0;
}
```

---
