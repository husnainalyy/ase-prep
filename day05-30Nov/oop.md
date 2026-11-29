# Day 5 — OOP

**Topic:** Encapsulation and Abstraction

---

## 1. What is encapsulation? Give a real-world example.

### Answer

Encapsulation means the data and the functions that use it live together, and outside code cannot change the data directly.

- The data is kept private inside the class.
- Public functions are the only door. Outside code calls `deposit` or `withdraw` instead of writing the balance itself.
- The class can refuse a bad change. A withdraw larger than the balance can be rejected.
- The rest of the program depends on the functions, so the way the balance is stored can change later.
- This is one of the four pillars. It is the one that protects state.

A bank account is the real-world example. You cannot reach into the vault and take notes. You use deposit and withdraw. The bank checks the amount, then updates the balance.

### Interview

Encapsulation keeps data and the functions that use it inside a class, and it blocks direct access to that data. Other code uses public functions, and those functions can check the change before accepting it. A bank account is the example: the customer deposits and withdraws, and the bank updates the balance. The customer never edits the stored balance by hand.

#### Example

```cpp
#include <iostream>
using namespace std;

class BankAccount {
private:
    int balance = 0;

public:
    void deposit(int amount) {
        if (amount > 0) {
            balance = balance + amount;
        }
    }

    void withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
        }
    }

    int getBalance() {
        return balance;
    }
};

int main() {
    BankAccount ali;
    ali.deposit(1000);
    ali.withdraw(200);
    cout << ali.getBalance() << endl;
    return 0;
}
```

`balance` is private, so `main` cannot write `ali.balance = 5000`. The deposit and withdraw functions are the only way in. The program prints `800`.

---

## 2. How do you achieve encapsulation in C++?

### Answer

Make the data private, and offer public functions to read or change it.

- Declare the variables in a `private` section. A C++ `class` is private by default, so an unmarked member is already hidden.
- Declare the functions in a `public` section. Those functions are the interface.
- A setter can check the new value. A negative mark, or a withdraw bigger than the balance, can be ignored or rejected.
- A getter returns a value without letting the caller overwrite the variable.
- Use a constructor when the object needs a starting value, such as an opening balance.
- `protected` is the middle door: the class and its child classes can use the member, and unrelated code cannot.

### Interview

In C++ I put the data in the private section and the functions in the public section. Callers use getters and setters instead of the variables. The setter is where I validate, so a bad value never gets stored. Class members are private by default, which helps. Protected is available when a child class should see the data and the rest of the program should not.

#### Example

```cpp
#include <iostream>
#include <string>
using namespace std;

class Student {
private:
    string name;
    int marks;

public:
    Student(string n) {
        name = n;
        marks = 0;
    }

    void setMarks(int m) {
        if (m >= 0 && m <= 100) {
            marks = m;
        }
    }

    int getMarks() {
        return marks;
    }
};

int main() {
    Student s("Ali");
    s.setMarks(90);
    s.setMarks(150); // rejected: above 100
    cout << s.getMarks() << endl;
    return 0;
}
```

Ali's marks become 90. The call with 150 fails the check, so the stored marks stay 90. `main` cannot write `s.marks` directly.
