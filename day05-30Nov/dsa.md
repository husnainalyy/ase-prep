# Day 5 — DSA

**Topic:** Strings

---

## 1. Reverse a string without using a built-in reverse function.

### Answer

### Explanation

  

 

**Approach**

- One pointer starts at the first character. The other starts at the last.
- Swap the two characters, then move the pointers toward the middle.
- Stop when the pointers meet. Every character has been swapped once.

**Pattern:** The two-pointer pattern is used.

**Time complexity:** O(n)

**Space complexity:** O(1)

### Code

```cpp
#include <iostream>
#include <string>
using namespace std;

class Solution {
public:
    string reverseString(string s) {

        int i=0;
        int j=s.length()-1;
        while(i<j){
            char left=s[i];

            s[i]=s[j];
            s[j]=left;

            j--;
            i++;
            
        }
        return s;
    }
};

int main() {
    Solution obj;

    string s = "hello";

    string ans = obj.reverseString(s);

    cout << ans;

    return 0;
}
```

---

## 2. Check whether a string is a palindrome.

### Answer

### Explanation

  

 

**Approach**

- One pointer starts at the first character. The other starts at the last.
- If the two characters differ, the string is not a palindrome.
- Move both pointers inward. If they meet with no mismatch, the string reads the same both ways.

**Pattern:** The two-pointer pattern is used.

**Time complexity:** O(n)

**Space complexity:** O(1)

### Code

```cpp
#include <iostream>
#include <string>
using namespace std;

class Solution {
public:
    bool isPalindrome(string s) {
        
         int i=0;
        int j=s.length()-1;
        while(i<j){
            if(s[i]!=s[j]){
                return false;
            }
            i++;
            j--;
            
        }
        
        return true;
        
    

    }
};

int main() {
    Solution obj;

    string s = "madam";

    bool ans = obj.isPalindrome(s);

    cout << (ans ? "true" : "false");

    return 0;
}
```

---
