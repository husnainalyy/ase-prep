# Day 10 — OOP

**Topic:** Inheritance

---

## 1. Difference between single, multiple, multilevel, hierarchical, and hybrid inheritance.

### Answer

The five names describe how many classes are linked and in what shape.

- **Single:** one derived class takes one base. `SavingsAccount` inherits from `Account`.
- **Multilevel:** the chain continues. `StudentSavings` inherits from `SavingsAccount`, which inherits from `Account`. The last class receives both levels.
- **Hierarchical:** several derived classes share one base. `SavingsAccount` and `CurrentAccount` both inherit from `Account`.
- **Multiple:** one derived class takes two or more bases. `TeachingAssistant` inherits from `Student` and from `Teacher`. C++ allows this.
- **Hybrid:** the forms are mixed. A diamond appears when two paths lead back to the same base. `virtual` inheritance keeps one copy of that shared base.
- Single, multilevel, and hierarchical stay easy to read. Multiple inheritance needs care when both bases declare the same function name.

### Interview

Single is one child and one parent. Multilevel is a chain of three or more. Hierarchical is several children of one parent. Multiple is one child with two parents. Hybrid mixes those, and a repeated grandparent is kept once with virtual inheritance. I use single inheritance unless the type truly is both of two existing types.

#### Example

Ali's student savings account is multilevel: `Account`, then `SavingsAccount`, then `StudentSavings`. The office also has a current account, so `SavingsAccount` and `CurrentAccount` are hierarchical under `Account`. A teaching assistant who is both a student and a teacher is multiple inheritance.

---

## 2. Difference between public, private, and protected inheritance.

### Answer

The word in front of the base name decides how the base members appear to the outside of the derived class.

- **Public inheritance:** public members stay public, and protected members stay protected. Callers can use the base's public functions on a derived object. This is the "is a" form.
- **Protected inheritance:** the base's public and protected members become protected in the derived class. A further child can use them. Code outside the family cannot.
- **Private inheritance:** the base's public and protected members become private. Only the derived class's own functions can use them. A grandchild does not receive them.
- Private members of the base stay private to the base in every form. The child never reaches them directly.
- Public inheritance is the interview default. Private inheritance means "built from," and a member object is usually clearer for that job.

### Interview

Public inheritance keeps the base interface public, so a savings account can be used as an account. Protected inheritance hides that interface from outsiders and still shares it with further children. Private inheritance hides it from both outsiders and grandchildren. I write `: public Account` when the child is a kind of the parent.

#### Example

```cpp
class Account {
public:
    void deposit(int amount) {}
};

class Savings : public Account {};
class Hidden : private Account {};

int main() {
    Savings ali;
    ali.deposit(1000); // allowed

    Hidden box;
    // box.deposit(1000); // not allowed from main
    return 0;
}
```

`Savings` publishes `deposit`. `Hidden` can call `deposit` only from its own member functions.

---

## 3. Difference between a base class and a derived class.

### Answer

The base class is the one that already exists. The derived class is the new class built from it.

- The base holds the shared data and functions. `Account` holds `balance` and `deposit`.
- The derived class names the base after a colon: `class SavingsAccount : public Account`.
- A derived object contains a base part plus its own members. `addInterest` belongs only to the savings account.
- The derived class can use the base's public and protected members. It cannot use the base's private members.
- The derived class can override a base function when its own rule differs. The base function stays available for other children.
- A base pointer can point at a derived object. The call then uses the derived version when the function is virtual.

### Interview

The base class is the parent and holds the shared code. The derived class is the child: it lists the base, keeps those members, and adds or overrides its own. A savings account is the derived class. Account is the base. Outside code can treat the savings account as an account.

#### Example

`Account` is the base, with `deposit`. `SavingsAccount` is derived from it and adds `addInterest`. Ali's object can deposit because that function came from the base, and it can add interest because that function was written in the derived class. A plain `Account` object has no `addInterest`.
