# Day 9 — OOP

**Topic:** Inheritance

---

## 1. What is inheritance, and why do we use it?

### Answer

Inheritance lets a new class take the members of an existing class and then add or change behavior. The existing class is the base. The new class is the derived class.

- The relationship is "is a." A savings account is an account. A circle is a shape.
- Shared data and functions live once, in the base. `deposit` belongs to `Account`. `SavingsAccount` receives it and adds interest.
- A derived object can be used where the base type is expected. A list of `Account` pointers can hold a savings account.
- The derived class may override a function when its own rule differs. Interest is the savings account's rule. The plain account has none.
- Inheritance is for a real "is a" link. A class that only needs a helper uses a member object, which is "has a."

### Interview

Inheritance is a derived class built from a base class so the shared code is written once. I use it when the new type is a kind of the old type, such as a savings account being an account. The child keeps the parent's functions, can add its own, and can override a function whose rule changes. Callers can hold the child through a base pointer.

#### Example

```cpp
#include <iostream>
using namespace std;

class Account {
protected:
    int balance = 0;

public:
    void deposit(int amount) {
        if (amount > 0) {
            balance = balance + amount;
        }
    }

    int getBalance() {
        return balance;
    }
};

class SavingsAccount : public Account {
public:
    void addInterest() {
        balance = balance + balance / 10;
    }
};

int main() {
    SavingsAccount ali;
    ali.deposit(1000);
    ali.addInterest();
    cout << ali.getBalance() << endl;
    return 0;
}
```

`deposit` is written only in `Account`. `SavingsAccount` uses it, then adds 10 percent. The program prints `1100`.

---

## 2. What are the different types of inheritance in C++?

### Answer

C++ describes inheritance by how many base classes are involved and how they are chained.

- **Single:** one derived class, one base. `SavingsAccount` inherits from `Account`. This is the common case.
- **Multilevel:** the chain is three or more classes. `Account` is the base of `SavingsAccount`, and `SavingsAccount` is the base of `StudentSavings`. The last class receives both levels.
- **Hierarchical:** one base, several derived classes. `SavingsAccount` and `CurrentAccount` both inherit from `Account`.
- **Multiple:** one derived class, two or more bases. `TeachingAssistant` inherits from `Student` and from `Teacher`. C++ allows this. The same function name in both bases has to be named clearly.
- **Hybrid:** a mix of the forms above, such as hierarchical plus multiple. The diamond appears when two paths lead to the same base. `virtual` inheritance keeps one copy of that base.
- The keyword in front of the base name sets access. `public` keeps public members public in the child. That is the form interviews expect. `protected` and `private` inheritance tighten what callers of the child can see.

### Interview

The five forms are single, multilevel, hierarchical, multiple, and hybrid. Single is one child and one parent. Multilevel is a chain. Hierarchical is several children of one parent. Multiple is one child with two parents, which C++ allows. Hybrid mixes those forms, and a repeated grandparent is handled with virtual inheritance. I write `: public Base` so the public interface stays public.

#### Example

`Account` is the parent of both `SavingsAccount` and `CurrentAccount`. That is hierarchical. `StudentSavings` then inherits from `SavingsAccount`, so Ali's student account is multilevel: account, then savings, then student savings. A `TeachingAssistant` that inherits from `Student` and `Teacher` is multiple inheritance.
