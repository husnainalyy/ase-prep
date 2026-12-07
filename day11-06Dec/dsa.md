# Day 11 — DSA

**Topic:** Searching and Sorting

---

## 1. Implement Merge Sort and Quick Sort.

### Answer

### Explanation

  

 

**Approach**

- Merge sort splits the range in half until each piece has one element, then merges the pieces back in order. The merge walks two sorted halves and always takes the smaller front value.
- Quick sort picks the last value as the pivot. It moves every smaller value to the pivot's left and every larger value to its right, then sorts those two sides the same way.
- Merge sort always splits evenly. Quick sort's split depends on the pivot, so a pivot that is always the smallest or largest value makes one side empty.

**Pattern:** Divide and conquer is used.

**Time complexity:** Merge sort is O(n log n). Quick sort is O(n log n) on average and O(n²) in the worst case.

**Space complexity:** Merge sort is O(n). Quick sort is O(log n) for the calls.

### Code

Merge sort:

```cpp
#include <iostream>
#include <vector>
using namespace std;

class Solution {
public:
    void merge(vector<int>& nums, int left, int middle, int right) {
        vector<int> temp;
        int i=left;
        int j=middle+1;

        while(i<=middle && j<=right){
            if(nums[i]<=nums[j]){
                temp.push_back(nums[i]);
                i++;
            }else{
                temp.push_back(nums[j]);
                j++;
            }
        }
        while(i<=middle){
            temp.push_back(nums[i]);
            i++;
        }

        while(j<=right){
            temp.push_back(nums[j]);
            j++;
        }
        for(int idx=0; idx<temp.size(); idx++){
            nums[idx+left]=temp[idx];
        }
        
        
    }

    void mergeSort(vector<int>& nums, int left, int right) {
        if(left<right){
            int mid=left+(right-left)/2;
            mergeSort(nums,left,mid);
            mergeSort(nums,mid+1,right);
            merge(nums,left,mid,right);
        }
    }
};

int main() {
    vector<int> nums = {5, 3, 8, 1, 2};

    Solution obj;
    obj.mergeSort(nums, 0, nums.size() - 1);

    for (int x : nums) {
        cout << x << " ";
    }

    return 0;
}
```

Quick sort:

```cpp
#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

class Solution {
public:
    int partition(vector<int>& nums, int left, int right) {
        int pivot = nums[right];

        int i = left - 1;

        for (int j = left; j < right; j++) {
            if (nums[j] < pivot) {
                i++;
                swap(nums[i], nums[j]);
            }
        }

        swap(nums[i + 1], nums[right]);

        return i + 1;
    }

    void quickSort(vector<int>& nums, int left, int right) {
        if (left < right) {
            int pivotIndex = partition(nums, left, right);

            quickSort(nums, left, pivotIndex - 1);
            quickSort(nums, pivotIndex + 1, right);
        }
    }
};

int main() {
    vector<int> nums = {5, 3, 8, 1, 2};

    Solution obj;
    obj.quickSort(nums, 0, nums.size() - 1);

    for (int x : nums) {
        cout << x << " ";
    }

    return 0;
}
```

---
