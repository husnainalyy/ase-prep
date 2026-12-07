# Day 10 — DSA

**Topic:** Searching and Sorting

---

## 1. Search for an element in a rotated sorted array.

### Answer

### Explanation

  

 

**Approach**

- The array was sorted, then rotated, so one half of every range is still in order.
- Look at the middle. A match returns that index.
- If the left half is the ordered one, and the target sits between `nums[left]` and `nums[mid]`, search left. Otherwise search right.
- If the right half is the ordered one, and the target sits between `nums[mid]` and `nums[right]`, search right. Otherwise search left.
- When the range is empty, the target is absent and the function returns `-1`.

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
    int search(vector<int>& nums, int target) {

        int left=0;
        int right=nums.size()-1;

        int mid;

        while(left<=right){
            int mid = left + (right - left) / 2;

            if(nums[mid]==target){
                return mid;
            }

            if(nums[left]<=nums[mid]){
                if(target>=nums[left]&&target<nums[mid]){
                    right=mid-1;
                }
                else{
                    left=mid+1;
                }  
            }else{
                if(target>nums[mid]&&target<=nums[right]){
                    left=mid+1;
                }else{
                    right=mid-1;
                }
                
            }
        }
        return -1;

    }
};

int main() {
    Solution obj;

    vector<int> nums = {4, 5, 6, 7, 0, 1, 2};
    int target = 0;

    cout << obj.search(nums, target);

    return 0;
}
```

---

## 2. Implement Bubble Sort.

### Answer

### Explanation

  

 

**Approach**

- Walk the array and compare each pair of neighbors.
- When the left value is larger, swap the two.
- Repeat the walk once for every element. Each pass moves a larger value toward the end.
- After the passes, the array is sorted from low to high.

**Pattern:** Bubble sort is used.

**Time complexity:** O(n²)

**Space complexity:** O(1)

### Code

```cpp
#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;
// 5, 3, 8, 1, 2
class Solution {
public:
    void bubbleSort(vector<int>& nums) {
        int n=nums.size();

        for(int i=0; i<n; i++){
            
            for(int j=0; j<n-1; j++){

                if(nums[j]>nums[j+1]){
                    swap(nums[j],nums[j+1]);  
                }
               
            }
        }
        

    }
};

int main() {
    Solution obj;

    vector<int> nums = {5, 3, 8, 1, 2};

    obj.bubbleSort(nums);

    for (int num : nums) {
        cout << num << " ";
    }

    return 0;
}
```

---

## 3. Implement Selection Sort and Insertion Sort.

### Answer

### Explanation

  

 

**Approach**

- Selection sort treats the left side as the finished part. For each position it scans the rest, finds the smallest remaining value, and swaps it into that position.
- Insertion sort treats the left side as a sorted part. It takes the next value and shifts larger values one step right until the hole is the right place for that value.
- Both rewrite the same array. Selection does one swap per outer step. Insertion may shift several values per outer step.

**Pattern:** Selection sort and insertion sort are used.

**Time complexity:** O(n²)

**Space complexity:** O(1)

### Code

Selection sort:

```cpp
#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

class Solution {
public:
    void selectionSort(vector<int>& nums) {
        int n = nums.size();

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (nums[j] < nums[minIndex]) {
                    minIndex = j;
                }
            }

            swap(nums[i], nums[minIndex]);
        }
    }
};

int main() {
    vector<int> nums = {5, 3, 8, 1, 2};

    Solution obj;
    obj.selectionSort(nums);

    for (int x : nums) {
        cout << x << " ";
    }

    return 0;
}
```

Insertion sort:

```cpp
#include <iostream>
#include <vector>
using namespace std;

class Solution {
public:
    void insertionSort(vector<int>& nums) {
        int n = nums.size();

        for (int i = 1; i < n; i++) {
            int key = nums[i];
            int j = i - 1;

            while (j >= 0 && nums[j] > key) {
                nums[j + 1] = nums[j];
                j--;
            }

            nums[j + 1] = key;
        }
    }
};

int main() {
    vector<int> nums = {5, 3, 8, 1, 2};

    Solution obj;
    obj.insertionSort(nums);

    for (int x : nums) {
        cout << x << " ";
    }

    return 0;
}
```

---
