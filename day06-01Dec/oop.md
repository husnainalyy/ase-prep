# Day 6 — OOP

**Topic:** Encapsulation and Abstraction

---

## 1. Why should class data members generally be declared private?

### Answer

Private data can be changed only by the class itself. That keeps the object in a valid state.

- Outside code cannot write a bad value straight into the variable. A mark of 150, or a negative balance, has to pass through a function that can reject it.
- Every change goes through a known function, so the rule for that data lives in one place.
- The rest of the program depends on those functions. The class can later store the data in a different way, and the callers stay the same.
- A bug is easier to find because the assignment happened in a setter, not in some distant line that touched the variable directly.
- Public data is still reasonable for a plain group of values with no rule to protect, such as a point with `x` and `y`. A class that has a rule should keep the data private.

### Interview

Data members should be private so outside code cannot change them directly. The class then controls every update, checks the new value, and keeps the object valid. Callers use public functions, so the class can change how the data is stored later without breaking them. Public data fits a simple struct that has no rule to enforce.

#### Example

```cpp
#include <iostream>
using namespace std;

class Student {
private:
    int marks = 0;

public:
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
    Student s;
    s.setMarks(90);
    s.setMarks(-5); // rejected
    cout << s.getMarks() << endl;
    return 0;
}
```

`main` cannot write `s.marks = -5`. The setter rejects it, and the printed marks stay 90.

---

## 2. What are getters and setters? Why do we use them?

### Answer

A getter returns a private value. A setter changes a private value. They are the public door to private data.

- A getter only reads. `getMarks()` returns the mark and does not change it.
- A setter writes. `setMarks(90)` is the place where the class can accept or reject the new value.
- Use both when the outside world may read and change the data. Skip the setter when the value should stay fixed after construction, such as an id.
- The check lives in the setter, so every caller gets the same rule. No caller has to remember the limit on its own.
- A getter can also return a calculated value, such as a grade letter derived from the stored mark, without storing that letter separately.

### Interview

A getter is a public function that returns a private member. A setter is a public function that changes it. We use them so other code can work with the data while the class keeps control. The setter validates the new value, and the getter can return the value or something calculated from it. If a field should never change, I provide a getter and leave out the setter.

#### Example

```cpp
#include <iostream>
#include <string>
using namespace std;

class Student {
private:
    int id;
    int marks;

public:
    Student(int studentId) {
        id = studentId;
        marks = 0;
    }

    int getId() {
        return id;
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
    Student s(12);
    s.setMarks(90);
    cout << s.getId() << " " << s.getMarks() << endl;
    return 0;
}
```

`getId` lets `main` read the id. There is no `setId`, so the id stays 12. `setMarks` is the only way to change the mark, and it still rejects a value outside 0 to 100. The program prints `12 90`.
