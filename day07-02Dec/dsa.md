# Day 7 — DSA

**Topic:** Strings

---

## 1. Count the frequency of each character in a string.

### Answer

### Explanation

  

 

**Approach**

- Walk the string once. Each character is a key in a map, and its value is how many times it has appeared.
- After the walk, print each key with its count.
- A map of characters holds one entry per distinct character.

**Pattern:** The hash map pattern is used.

**Time complexity:** O(n)

**Space complexity:** O(n)

### Code

```cpp
#include <iostream>
#include <string>
#include <unordered_map>
using namespace std;

class Solution {
public:
    void countFrequency(string s) {
        unordered_map<char, int> countFreq;

        for(char c: s){
            countFreq[c]++;
        }

        for (auto it : countFreq) {
            cout << "The frequency of "
                 << it.first << " is "
                 << it.second << endl;
        }
      
        
    }
};

int main() {
    Solution obj;

    string s = "banana";

    obj.countFrequency(s);

    return 0;

    
}
```

---

## 2. Find the longest substring without repeating characters.

### Answer

### Explanation

  

 

**Approach**

- A window runs from `left` to `right`. A set stores the characters currently inside that window.
- Move `right` one character at a time. If that character is already in the set, erase `s[left]` and move `left` forward until the duplicate is gone.
- Insert the new character, then keep the larger of the old maximum and the current window length, `right - left + 1`.

**Pattern:** The sliding-window pattern is used.

**Time complexity:** O(n)

**Space complexity:** O(n)

### Code

```cpp
#include <iostream>
#include <string>
#include <unordered_set>
#include <algorithm>
using namespace std;

class Solution {
public:
    int lengthOfLongestSubstring(string s) {
        int left = 0;
        int right = 0;
        int maxLength = 0;
        unordered_set<char> subStr;
       
        for (int right = 0; right < s.length(); right++) {
             while (subStr.find(s[right]) != subStr.end()) {
                subStr.erase(s[left]);
                left++;
            }
            subStr.insert(s[right]);
            maxLength = max(maxLength, right - left + 1);
        }

        
        return maxLength;
        
    }
};

int main() {
    Solution obj;

    string s = "abcabcbb";

    int ans = obj.lengthOfLongestSubstring(s);

    cout << ans;

    return 0;
}
```

---

## 3. Check whether two strings are rotations of each other.

### Answer

### Explanation

  

 

**Approach**

- Different lengths cannot be rotations, so return false immediately.
- Join the second string to itself. Every rotation of that string appears as a block inside the doubled string.
- Slide a window of the original length across the doubled string. If any window equals the first string, the two strings are rotations.

**Pattern:** String concatenation with a sliding window is used.

**Time complexity:** O(n²)

**Space complexity:** O(n)

### Code

```cpp
#include <iostream>
#include <string>
using namespace std;

class Solution {
public:
    bool areRotations(string s1, string s2) {
        if (s1.length() != s2.length())
            return false;
        
        string final=s2+s2;
        int left;
        int right=s2.length();
        int n = s2.length();
        
        for(left=0; left<=final.length()-n; left++){
            string window=final.substr(left, n); 
            if (window == s1) {
                return true;
            }

        }
        return false;

        
    }
};

int main() {
    Solution obj;

    string s1 = "abcd";
    string s2 = "cdab";

    bool ans = obj.areRotations(s1, s2);

    cout << boolalpha << ans;

    return 0;
}
```

---
