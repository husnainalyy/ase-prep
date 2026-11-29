# Day 4 — OOP

**Topic:** Fundamentals

---

## 1. Difference between a structure (struct) and a class in C++.

### Answer

In C++ a struct and a class can both hold data and functions. The difference is the default access, and the default when one inherits from the other.

- Members of a `struct` are public unless you mark them private. Any code that has the object can use them.
- Members of a `class` are private unless you mark them public. Outside code cannot touch them until you open a door with `public`.
- Inheritance follows the same default. `struct Child : Parent` inherits publicly. `class Child : Parent` inherits privately.
- A struct is the usual choice for a plain group of data, such as a point with `x` and `y`.
- A class is the usual choice when data should stay hidden and change only through functions.
- The compiler treats them as the same kind of type apart from those defaults. You can put functions in a struct and public data in a class.

### Interview

In C++ a struct and a class can both contain data and functions. A struct is public by default, and a class is private by default. Inheritance is public by default for a struct and private by default for a class. We use a struct for simple data and a class when we want encapsulation.

#### Example

```cpp
#include <iostream>
#include <string>
using namespace std;

struct Point {
    int x; // public by default
    int y;
};

class Student {
    int marks; // private by default

public:
    string name;

    void setMarks(int m) { marks = m; }
    int getMarks() { return marks; }
};

int main() {
    Point p;
    p.x = 3;
    p.y = 4;

    Student s;
    s.name = "Ali";
    s.setMarks(90);
    cout << s.name << " " << s.getMarks() << endl;
    return 0;
}
```

`p.x = 3` is allowed because a struct member is public. `s.marks = 90` would not compile. Marks stay private, so `main` goes through `setMarks`.

---

## 2. Difference between an object and an instance.

### Answer

An object is the real item in memory. An instance is that object named as belonging to a class. In daily speech the two words mean the same thing.

- Creating a class does not create an object. `Student s1;` creates an object from the `Student` class.
- `s1` is an object. Saying "s1 is an instance of Student" adds which class it came from.
- Every instance is an object. The word instance points at the class.
- One class can have many instances. Each instance is its own object and keeps its own data.
- In an interview, say they are used for the same idea, then give the precise line: an instance is an object of a particular class.

### Interview

An object and an instance refer to the same thing in practice. An object is the real item created in memory. An instance means that object belongs to a particular class. If `s1` is created from `Student`, then `s1` is an object and it is an instance of `Student`. One class can have many instances, and each one holds its own data.

#### Example

```cpp
#include <iostream>
#include <string>
using namespace std;

class Student {
public:
    string name;
};

int main() {
    Student s1;
    s1.name = "Ali";

    Student s2;
    s2.name = "Sara";
    return 0;
}
```

`s1` and `s2` are two objects. `s1` is an instance of `Student` holding Ali. `s2` is another instance of the same class, holding Sara.

---

## 3. Difference between a local variable, instance variable, and static variable.

### Answer

The three differ by who owns the variable and how long it lives.

- A **local variable** is declared inside a function. It is created when the function starts and destroyed when the function returns. A new call gets a new one.
- An **instance variable** belongs to one object. Each object has its own copy. It lives as long as that object lives.
- A **static variable** belongs to the class. There is one copy, shared by every object. It lives for the whole program.
- In C++ a static data member is declared inside the class and defined once outside it.
- A local variable cannot be used after the function returns. An instance variable is reached through an object. A static variable can be reached through the class name.

### Interview

A local variable is declared inside a function, lives only for that call, and each call gets its own. An instance variable belongs to one object, so each object has a separate copy. A static variable belongs to the class, so every object shares the single copy, and it lives for the whole program. In C++ the static member is declared in the class and defined once outside it.

#### Example

```cpp
#include <iostream>
using namespace std;

class Counter {
public:
    int own = 0;        // instance: each object has its own
    static int shared;  // static: one copy for the whole class

    void tick() {
        int step = 1; // local: exists only during this call
        own = own + step;
        shared = shared + step;
    }
};

int Counter::shared = 0;

int main() {
    Counter a;
    Counter b;

    a.tick();
    a.tick();
    b.tick();

    cout << a.own << endl;            // 2
    cout << b.own << endl;            // 1
    cout << Counter::shared << endl;  // 3
    return 0;
}
```

`step` disappears when `tick` returns. `a.own` is 2 and `b.own` is 1 because each object has its own copy. `shared` is 3 because both objects updated the same class variable.
