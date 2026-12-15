# Day 12 — DSA

**Topic:** Linked Lists

---

## 1. Implement a singly linked list with insertion, deletion, searching and updating.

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

class Node {
public:
    int data;
    Node* next;

    Node(int val) {
        data = val;
        next = nullptr;
    }
};

class SinglyLinkedList {
private:
    Node* head;
    Node* tail;

public:

    // Constructor
    SinglyLinkedList() {
        head = tail = nullptr;
    }

    // 1. Insert at beginning
    void insertAtBeginning(int value) {
        Node* newNode = new Node(value);

        if (head == nullptr) {
            head = tail = newNode;
        } else {
            newNode->next = head;
            head = newNode;
        }
    }

    // 2. Insert at end
    void insertAtEnd(int value) {
        Node* newNode = new Node(value);

        if (head == nullptr) {
            head = tail = newNode;
        } else {
            tail->next = newNode;
            tail = newNode;
        }
    }

    // 3. Insert at a specific position (0-based)
    void insertAtPosition(int value, int position) {

        if (position < 0) return;

        if (position == 0) {
            insertAtBeginning(value);
            return;
        }

        Node* temp = head;

        for (int i = 0; i < position - 1 && temp != nullptr; i++) {
            temp = temp->next;
        }

        if (temp == nullptr) return;

        Node* newNode = new Node(value);

        newNode->next = temp->next;
        temp->next = newNode;

        if (temp == tail) {
            tail = newNode;
        }
    }

    // 4. Delete from beginning
    void deleteFromBeginning() {

        if (head == nullptr) return;

        Node* temp = head;

        head = head->next;

        delete temp;

        if (head == nullptr) {
            tail = nullptr;
        }
    }

    // 5. Delete from end
    void deleteFromEnd() {

        if (head == nullptr) return;

        if (head == tail) {
            delete head;
            head = tail = nullptr;
            return;
        }

        Node* temp = head;

        while (temp->next != tail) {
            temp = temp->next;
        }

        delete tail;

        tail = temp;
        tail->next = nullptr;
    }

    // 6. Delete at a specific position (0-based)
    void deleteAtPosition(int position) {

        if (head == nullptr || position < 0) return;

        if (position == 0) {
            deleteFromBeginning();
            return;
        }

        Node* temp = head;

        for (int i = 0; i < position - 1; i++) {

            if (temp->next == nullptr) return;

            temp = temp->next;
        }

        if (temp->next == nullptr) return;

        Node* nodeToDelete = temp->next;

        temp->next = nodeToDelete->next;

        if (nodeToDelete == tail) {
            tail = temp;
        }

        delete nodeToDelete;
    }

    // 7. Search for a value
    bool search(int value) {

        Node* temp = head;

        while (temp != nullptr) {

            if (temp->data == value) {
                return true;
            }

            temp = temp->next;
        }

        return false;
    }

    // 8. Update a value
    void update(int oldValue, int newValue) {

        Node* temp = head;

        while (temp != nullptr) {

            if (temp->data == oldValue) {
                temp->data = newValue;
                return;
            }

            temp = temp->next;
        }

        cout << "Value not found!" << endl;
    }

    // 9. Display linked list
    void display() {

        Node* temp = head;

        while (temp != nullptr) {

            cout << temp->data << " -> ";

            temp = temp->next;
        }

        cout << "NULL" << endl;
    }

    // 10. Destructor
    ~SinglyLinkedList() {

        Node* temp = head;

        while (temp != nullptr) {

            Node* nextNode = temp->next;

            delete temp;

            temp = nextNode;
        }

        head = tail = nullptr;
    }
};

// Main function
int main() {

    SinglyLinkedList list;

    // Insertion
    list.insertAtEnd(10);
    list.insertAtEnd(20);
    list.insertAtEnd(30);

    list.display();

    list.insertAtBeginning(5);
    list.display();

    list.insertAtPosition(15, 2);
    list.display();

    // Searching
    cout << "Search 20: "
         << (list.search(20) ? "Found" : "Not Found")
         << endl;

    // Updating
    list.update(20, 25);
    list.display();

    // Deletion
    list.deleteFromBeginning();
    list.display();

    list.deleteFromEnd();
    list.display();

    list.deleteAtPosition(1);
    list.display();

    return 0;
}

```

---

## 2. Reverse a singly linked list.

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

class Node {
public:
    int data;
    Node* next;

    Node(int value) {
        data = value;
        next = nullptr;
    }
};

class SinglyLinkedList {
private:
    Node* head;
    Node* tail;

public:

    // Constructor
    SinglyLinkedList() {
        head = tail = nullptr;
    }

    // Insert at end
    void insertAtEnd(int value) {
        Node* newNode = new Node(value);

        if (head == nullptr) {
            head = tail = newNode;
        } else {
            tail->next = newNode;
            tail = newNode;
        }
    }

    // Display linked list
    void display() {
        Node* temp = head;

        while (temp != nullptr) {
            cout << temp->data << " -> ";
            temp = temp->next;
        }

        cout << "NULL" << endl;
    }

    // Reverse a singly linked list
    void reverse() {
        if(head==nullptr){
            return;
        }
        Node* prev = nullptr;
        Node* current = head;
        Node* nextNode = nullptr;
        Node* oldHead = head;


        while(current != nullptr){

            nextNode = current->next;
            current->next=prev;
            prev=current;
            current=nextNode;
        }



         head = prev;
    tail = oldHead;

    }

    // Destructor
    ~SinglyLinkedList() {
        Node* temp = head;

        while (temp != nullptr) {
            Node* nextNode = temp->next;
            delete temp;
            temp = nextNode;
        }
    }
};

int main() {

    SinglyLinkedList list;

    list.insertAtEnd(10);
    list.insertAtEnd(20);
    list.insertAtEnd(30);
    list.insertAtEnd(40);
    list.insertAtEnd(50);

    cout << "Original List: ";
    list.display();

    list.reverse();

    cout << "Reversed List: ";
    list.display();

    return 0;
}

```

---
