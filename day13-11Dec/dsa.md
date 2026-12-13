# Day 13 — DSA

**Topic:** Linked Lists

---

## 1. Find the middle element of a linked list.

### Answer

### Explanation

  

 

**Approach**

-
-
-  

  **Pattern:**

  **Time complexity:**

  **Space complexity:**

### Code

```cpp
 int findMiddle() {
        if (head == nullptr) {
            return -1;
        }

        Node* slow = head;
        Node* fast = head;

       while (fast != nullptr && fast->next != nullptr) {

            slow=slow->next;
            fast=fast->next->next;

        }

         cout << "Middle element: " << slow->data << endl;

        return slow->data;
    }

```

---

## 2. Detect a cycle in a linked list using Floyd's Algorithm.

### Answer

### Explanation

  

 

**Approach**

-
-
-  

  **Pattern:**

  **Time complexity:**

  **Space complexity:**

### Code

```cpp
bool detectCycle() {

    Node* slow = head;
    Node* fast = head;

    while (fast != nullptr && fast->next != nullptr) {

        slow = slow->next;
        fast = fast->next->next;

        if (slow == fast) {
            return true;  // Cycle exists
        }
    }

    return false; // No cycle
}
```

---

## 3. Merge two sorted linked lists.

### Answer

### Explanation

  

 

**Approach**

-
-
-  

  **Pattern:**

  **Time complexity:**

  **Space complexity:**

### Code

```cpp

#include <iostream>
using namespace std;

struct ListNode {
    int val;
    ListNode *next;

    ListNode() : val(0), next(nullptr) {}
    ListNode(int x) : val(x), next(nullptr) {}
    ListNode(int x, ListNode *next) : val(x), next(next) {}
};

class Solution {
public:
    ListNode* mergeTwoLists(ListNode* list1, ListNode* list2) {

        ListNode* head = nullptr;
        ListNode* tail = nullptr;

        while (list1 != nullptr && list2 != nullptr) {

            ListNode* selectedNode;

            if (list1->val <= list2->val) {
                selectedNode = list1;
                list1 = list1->next;
            }
            else {
                selectedNode = list2;
                list2 = list2->next;
            }

            if (head == nullptr) {
                head = selectedNode;
                tail = selectedNode;
            }
            else {
                tail->next = selectedNode;
                tail = selectedNode;
            }
        }

        if (list1 != nullptr) {
            tail->next = list1;
        }

        if (list2 != nullptr) {
            tail->next = list2;
        }

        return head;
    }
};

int main() {

    return 0;
}

```

---
