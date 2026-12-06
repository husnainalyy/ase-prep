# Day 8 — OOP

**Topic:** Encapsulation and Abstraction

---

## 1. Give a practical example of abstraction from a banking or payment system.

### Answer

A payment screen shows one action, `pay`. The bank steps stay inside the payment class.

- Ali taps Pay on a bill of 2000. His code calls `pay(2000)`. It does not talk to the card network itself.
- Inside `pay`, the class checks that the amount is positive, asks the bank to authorize the card, records the payment, and returns a receipt number.
- The caller depends on `pay` and the receipt. The bank call can later move to a different provider, and `main` stays the same.
- The card number and the authorization code are private. The screen receives the receipt, not those details.
- This is abstraction because the outside view is "pay a bill." The sequence of checks and messages is hidden behind that one function.

### Interview

In a payment system, abstraction is a single `pay` action. The caller passes the amount and receives a receipt. Authorization, the ledger entry, and the bank message stay inside the class. The screen never sees the card network. If the bank provider changes, only the inside of `pay` changes.

#### Example

```cpp
#include <iostream>
#include <string>
using namespace std;

class Payment {
private:
    string card = "4242";

    bool authorize(int amount) {
        return amount > 0 && amount <= 50000;
    }

    void record(int amount) {}

public:
    string pay(int amount) {
        if (!authorize(amount)) {
            return "declined";
        }
        record(amount);
        return "receipt-18";
    }
};

int main() {
    Payment bill;
    cout << bill.pay(2000) << endl;
    return 0;
}
```

`main` asks for a payment of 2000 and prints `receipt-18`. It cannot read `card` or call `authorize`. A payment of 0 returns `declined` because `authorize` rejects it.
