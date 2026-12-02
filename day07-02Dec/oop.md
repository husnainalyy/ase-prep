# Day 7 — OOP

**Topic:** Encapsulation and Abstraction

---

## 1. What is abstraction in OOP?

### Answer

Abstraction shows what an object can do and hides the steps it uses to do it.

- The caller sees a small set of public actions. The class keeps the detailed steps private.
- Ali calls `makeCoffee()`. The machine heats the water, grinds the beans, and brews. Those three steps are inside the class.
- The caller depends on the action, so the class can change the steps later and the call stays the same.
- Abstraction is about the outside view. A coffee machine is "something that makes coffee," and the wiring stays out of that description.
- Private helper functions are one way to hide those steps. Abstract classes and interfaces are the other way, when several classes must share the same actions.

### Interview

Abstraction means showing only the essential actions and hiding how they are carried out. The caller uses a simple public function, and the class keeps the detailed steps private. `makeCoffee()` is the action Ali sees. Heating, grinding, and brewing stay inside the class, so those steps can change without changing the call.

#### Example

```cpp
#include <iostream>
using namespace std;

class CoffeeMachine {
public:
    void makeCoffee() {
        heatWater();
        grindBeans();
        brew();
        cout << "Coffee is ready" << endl;
    }

private:
    void heatWater() {}
    void grindBeans() {}
    void brew() {}
};

int main() {
    CoffeeMachine machine;
    machine.makeCoffee();
    return 0;
}
```

`main` can ask for coffee. It cannot call `heatWater`, `grindBeans`, or `brew`, because those functions are private.

---

## 2. Difference between abstraction and encapsulation.

### Answer

Encapsulation bundles the data with the functions that use it, and it keeps that data private. Abstraction decides which actions the outside world is allowed to see.

- Encapsulation protects state. `balance` is private, and `deposit` is the only way to change it. A negative deposit can be rejected in that one function.
- Abstraction protects the caller from complexity. `transfer` is the one action Ali calls. Withdrawing, depositing, and writing the record happen inside the function.
- Encapsulation is built with access specifiers: `private` data and `public` functions.
- Abstraction is built by a small public surface, and also by abstract classes and interfaces when many classes share the same actions.
- A class usually uses both. The data is private, and the public functions are the simple actions.

### Interview

Encapsulation keeps the data and the functions that change it inside one class, with the data private. Abstraction hides the working details and shows a simple action. In a bank account, a private `balance` with `deposit` is encapsulation. A `transfer` function that does several steps inside one call is abstraction. Most classes use both: private data, and a small set of public actions.

#### Example

```cpp
class BankAccount {
private:
    int balance = 0;

    void record(int amount) {}

public:
    void deposit(int amount) {
        if (amount > 0) {
            balance = balance + amount;
        }
    }

    void transfer(BankAccount& other, int amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            other.deposit(amount);
            record(amount);
        }
    }
};
```

`balance` stays private, so outside code goes through `deposit`. That is encapsulation. `transfer` hides the withdraw, the deposit, and the record. That is abstraction.

---

## 3. How can you achieve abstraction using abstract classes and interfaces?

### Answer

An abstract class defines an action that every child must supply. The caller uses the base type and never needs the child type's details.

- In C++, a function ending in `= 0` is pure virtual. A class with one pure virtual function is abstract.
- You can make a `Circle`. You cannot make a `Shape`, because `area` has no body in `Shape`.
- A `Shape*` can point at a `Circle`. Calling `area()` runs the `Circle` version. The caller asked a shape for its area and did not mention the circle formula.
- An abstract class may also contain normal functions and data. Children reuse that shared code and fill in the pure virtual functions.
- C++ has no `interface` keyword. An interface is an abstract class whose functions are all pure virtual and which holds no data. Java writes that idea with the word `interface`.
- The base destructor is virtual, so deleting a `Circle` through a `Shape*` runs the `Circle` destructor.

### Interview

I get abstraction with an abstract class: at least one pure virtual function, written as `virtual double area() = 0`. The base class names the action, and each child supplies the body. Callers keep a base pointer and call `area()` without knowing whether the object is a circle or a rectangle. An interface is the stricter form, an abstract class with only pure virtual functions and no data. C++ expresses that as a class. Java has an `interface` keyword for it.

#### Example

```cpp
#include <iostream>
using namespace std;

class Shape {
public:
    virtual double area() = 0;
    virtual ~Shape() {}
};

class Circle : public Shape {
private:
    double radius;

public:
    Circle(double r) {
        radius = r;
    }

    double area() override {
        return 3.14 * radius * radius;
    }
};

int main() {
    Shape* shape = new Circle(2);
    cout << shape->area() << endl;
    delete shape;
    return 0;
}
```

`Shape` cannot be created on its own. `main` asks the `Shape` pointer for the area, and `Circle` answers with `12.56`. The formula stays inside `Circle`.
