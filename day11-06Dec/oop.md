# Day 11 — OOP

**Topic:** Inheritance

---

## 1. What is constructor calling order in inheritance?

### Answer

Constructors run from the base class down to the most derived class. The base part of the object is built before the derived part uses it.

- Creating a `SavingsAccount` calls `Account`'s constructor first, then `SavingsAccount`'s constructor.
- In a longer chain the order follows the chain. `Account`, then `SavingsAccount`, then `StudentSavings`.
- The derived constructor can pass arguments to the base constructor in the initializer list: `SavingsAccount() : Account(0)`.
- Members of a class are constructed before that class's constructor body runs, in the order they are declared.
- With multiple inheritance, base constructors run in the order the bases are listed in the class heading, left to right.

### Interview

The base constructor runs first, then the derived constructor. A savings account prints `Account` and then `Savings`. In a chain of three, the grandparent runs, then the parent, then the child. Arguments for the base go in the initializer list. The derived constructor body can rely on the base part already existing.

#### Example

```cpp
#include <iostream>
using namespace std;

class Account {
public:
    Account() { cout << "Account" << endl; }
};

class Savings : public Account {
public:
    Savings() { cout << "Savings" << endl; }
};

int main() {
    Savings ali;
    return 0;
}
```

The program prints `Account`, then `Savings`. The balance storage from `Account` exists before the `Savings` body runs.

---

## 2. What is destructor calling order in inheritance?

### Answer

Destructors run in the reverse of the constructor order. The derived class is destroyed first, and the base class is destroyed last.

- When `ali` goes out of scope, `~Savings` runs, then `~Account`.
- In a chain, `~StudentSavings` runs, then `~Savings`, then `~Account`.
- The derived destructor can still use the base part, because the base destructor has not run yet.
- A base destructor should be virtual when a derived object is deleted through a base pointer. Then the derived destructor runs first, and the base destructor follows.
- Without a virtual base destructor, deleting through a base pointer runs only the base destructor. The derived cleanup is skipped.

### Interview

Destructors run from the child back to the parent, the opposite of constructors. `~Savings` runs, then `~Account`. I make the base destructor virtual so that `delete` on an `Account*` to a savings object still starts at `~Savings` and then finishes with `~Account`.

#### Example

```cpp
#include <iostream>
using namespace std;

class Account {
public:
    virtual ~Account() { cout << "Account" << endl; }
};

class Savings : public Account {
public:
    ~Savings() { cout << "Savings" << endl; }
};

int main() {
    Account* ali = new Savings();
    delete ali;
    return 0;
}
```

`delete` prints `Savings`, then `Account`. The virtual destructor is what makes the savings cleanup run before the account cleanup.
