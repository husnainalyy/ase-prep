# Day 6 — DSA

**Topic:** Strings

---

## 1. Check whether two strings are anagrams.

### Answer

### Explanation

  

 

**Approach**

- Different lengths cannot be anagrams, so return false immediately.
- One way is to sort both strings. Equal sorted strings use the same characters the same number of times.
- The other way counts each character of the first string in a map, then subtracts one for each character of the second. A missing character or a count that is already zero means the strings differ.

**Pattern:** Sorting, and the hash map pattern, are used.

**Time complexity:** O(n log n) for sorting. O(n) for the map.

**Space complexity:** O(1) extra for sorting. O(n) for the map.

### Code

Sort both strings:

```cpp
#include <iostream>
#include <string>
#include <unordered_map>
#include <algorithm>
using namespace std;

class Solution {
public:
    bool isAnagram(string s, string t) {

        if (s.length() != t.length()) {
            return false;
        }
        sort(s.begin(), s.end());
        sort(t.begin(), t.end());

        return s == t;
    }
};

int main() {
    Solution obj;

    string s = "listen";
    string t = "silent";

    bool ans = obj.isAnagram(s, t);

    cout << (ans ? "true" : "false");

    return 0;
}
```

Count characters in a map:

```cpp
#include <iostream>
#include <string>
#include <unordered_map>
#include <algorithm>
using namespace std;

class Solution {
public:
    bool isAnagram(string s, string t) {
        unordered_map<char, int> charCount;
       
        

        if(s.length()!=t.length()){
            return false;
        }

        
        for (char c : s) {
            charCount[c]++;
        }
        for (char c : t) {
            if (charCount.find(c) == charCount.end() || charCount[c] == 0) {
                return false;
            }

            charCount[c]--;
            
        }

        

        return true;
        
    }
};

int main() {
    Solution obj;

    string s = "listen";
    string t = "silsnt";

    bool ans = obj.isAnagram(s, t);

    cout << (ans ? "true" : "false");

    return 0;
}
```

---

## 2. Find the first non-repeating character in a string.

### Answer

### Explanation

  

 

**Approach**

- Walk the string once and count every character in a map.
- Walk the string again, from the left. The first character whose count is 1 is the answer.
- If every character repeats, return the empty character `'\0'`.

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
    char firstUniqChar(string s) {
        unordered_map<char, int> uniqChar;

        for(char c: s){
            uniqChar[c]++;
        }

        for(int i=0; i<s.length(); i++){
            if(uniqChar[s[i]] == 1){
                return s[i];
                
            }
            
        }
       return '\0';
        
    }
};

int main() {
    Solution obj;

    string s = "loveleetcode";

    char ans = obj.firstUniqChar(s);

    cout << ans;

    return 0;
}
```

---
