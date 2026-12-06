# Day 8 — DSA

**Topic:** Searching and Sorting

---

## 1. Implement Linear Search.

### Answer

### Explanation

  

 

**Approach**

- Start at the first element and compare it with the target.
- If it matches, return that index. Otherwise move one step to the right.
- If the loop ends with no match, return `-1`.

**Pattern:** A linear scan is used.

**Time complexity:** O(n)

**Space complexity:** O(1)

### Code

```cpp
#include <iostream>
#include <vector>
using namespace std;

class Solution {
public:
    int linearSearch(vector<int>& nums, int target) {

        for(int i =0; i<nums.size(); i++){
            if(nums[i]==target){
                return i;
            }
        }
        return -1;
    }
};

int main() {
    Solution obj;

    vector<int> nums = {10, 20, 30, 40, 50};
    int target = 30;

    cout << obj.linearSearch(nums, target);

    return 0;
}
```

---

## 2. Implement Binary Search using iteration.

### Answer

### Explanation

  

 

**Approach**

- The array must be sorted. `left` starts at the first index and `right` starts at the last.
- Each step looks at the middle. A match returns that index.
- If the middle value is smaller than the target, the target can only be to the right, so `left` becomes `middle + 1`. Otherwise `right` becomes `middle - 1`.
- When `left` passes `right`, the target is absent and the function returns `-1`.

**Pattern:** Binary search is used.

**Time complexity:** O(log n)

**Space complexity:** O(1)

### Code

```cpp
#include <iostream>
#include <vector>
using namespace std;

class Solution {
public:
    int binarySearch(vector<int>& nums, int target) {
        int middle=0;
        int left=0;
        int right=nums.size()-1;
        while(left<=right){
            middle=(left+right)/2;

            if(nums[middle]==target){
                return middle;
            }else if (nums[middle]<target){
                left=middle+1;
            }else{
                right=middle-1;
            }
        }
        return -1;

    }
};

int main() {
    Solution obj;

    vector<int> nums = {1, 3, 5, 7, 9, 11};
    int target = 9;

    cout << obj.binarySearch(nums, target);

    return 0;
}
```

---
