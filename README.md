# DCIT 201: Programming I - Assignment 1

* **Full Name:** Abel Amissah
* **Student ID:** 22457571
 * **GitHub Repository:** https://github.com/Belykhim/dcit201-assignment1-java-22457571

---

## How to Run Each Question

### Question 1: Encapsulation
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2: Inheritance
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3: Polymorphism
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4: Abstraction
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

---

## Question 1: Encapsulation (Mobile Money Wallet)

### Explanation
* **Why there is no `setBalance()`:** Balance changes must go through `deposit()` and `withdraw()` so the class can enforce rules like checking for negative amounts, verifying the PIN, and applying the GHS 5,000 daily limit.
* **Why there is no `getPin()`:** Keeping the PIN completely private prevents outside classes from reading or exposing the user's secret code.
* **What could go wrong if `balance` were `public`:** Any external code could directly change the balance to an invalid or fraudulent amount (such as `-500` or `999999`) without making a real deposit or recording a transaction.

### Output
```text
--- Setting up Wallets ---
Ama Mensah (024****567): GHS 0.00
Kwame Asante (050****543): GHS 0.00

--- Testing Invalid Phone Number ---
Caught error as expected: Invalid phone number. It must be 10 digits starting with 0.

--- Testing Deposits ---
Deposit GHS 6000 to Ama: true
Deposit GHS -100 to Ama: false

--- Testing Withdrawals ---
Withdraw GHS 200 with wrong PIN: false
Withdraw GHS 1500 with right PIN: true
Withdraw GHS 8000 (above balance): false

--- Testing Transfer & Daily Limit ---
Transfer GHS 3000 from Ama to Kwame: true
Withdraw GHS 600 (breaks 5000 daily limit): false

--- Testing PIN Change ---
Change PIN with wrong old PIN: false
Change PIN with right old PIN: true
Withdraw GHS 200 using new PIN: true

--- Final Summary ---
Ama Mensah (024****567): GHS 1300.00 | Total Transactions: 4
Kwame Asante (050****543): GHS 3000.00 | Total Transactions: 1
```

---

## Question 2: Inheritance (Transport Fares)

### Class Hierarchy Diagram
```text
          Vehicle
         /   |   \
        /    |    \
   Trotro  Taxi  IntercityBus
                      |
                   VipBus
```

### Overriding `getRegistrationNumber()` in `Taxi`
When attempting to override `getRegistrationNumber()` inside `Taxi.java`, the Java compiler produces the following error:
```text
Taxi.java:14: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```
* **Explanation:** In `Vehicle.java`, `getRegistrationNumber()` is declared with the `final` keyword (`public final String getRegistrationNumber()`). In Java, a `final` method cannot be overridden by any subclass, ensuring that a vehicle's registration number behavior stays locked and consistent across all vehicle types.

### Output
```text
--- Transport Fares for a 20 km Trip ---
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
20 km Fare: GHS 21.00

Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
20 km Fare: GHS 48.00

Reg: GT-9012-22 | Capacity: 45 | Company: STC
20 km Fare: GHS 60.00

Reg: GE-3456-25 | Capacity: 32 | Company: VIP Jeoun | Wi-Fi: Yes
20 km Fare: GHS 105.00
```

---

## Question 3: Polymorphism (Staff Payroll)

### Explanation
* **Compile-Time Polymorphism:** Shown by method overloading in `Payroll.java`, which defines two `calculateBonus` methods with different parameter lists: `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler decides which version to call based on the arguments passed.
* **Run-Time Polymorphism:** Shown by method overriding across `Employee`, `HourlyEmployee`, `CommissionEmployee`, and `Intern` for `calculatePay()` and `getRole()`, as well as calling `toString()` on each element in the `Employee[]` array.
* **Why each employee prints the correct role in an `Employee[]` array:** Even though the array reference type is `Employee[]`, Java uses dynamic method dispatch at run time to look up the actual object type stored in memory (`HourlyEmployee`, `CommissionEmployee`, `Intern`, or `Employee`) and executes that subclass's overridden `getRole()` and `calculatePay()` methods inside `toString()`.

### Output
```text
--- Staff Payroll Summary ---
STF-001 - Kofi Mensah (Salaried): GHS 4500.00
STF-002 - Abena Osei (Hourly): GHS 4450.00
STF-003 - Yaw Boateng (Commission): GHS 3200.00
STF-004 - Efua Darko (Intern): GHS 1200.00

Total Monthly Payroll: GHS 13350.00

--- Bonus Calculations (for Kofi Mensah) ---
Default Bonus (10%): GHS 450.00
Custom Bonus (15%): GHS 675.00

--- Staff Descriptions ---
Kofi Mensah is on a fixed amount.
Abena Osei worked 172.0 hours.
Yaw Boateng made GHS 15000.00 in sales.
Efua Darko is on a fixed amount.
```

---

## Question 4: Abstraction (Student Notification Service)

### Instantiating `Notification` Directly
When attempting `new Notification("0241234567", "Test")` in `main`, the Java compiler produces the following error:
```text
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Test");
                         ^
1 error
```
* **Explanation:** Because `Notification` is declared as an `abstract` class with unimplemented abstract methods (`getChannel()`, `isValidRecipient()`, and `getCost()`), Java prevents creating objects directly from it—only concrete subclasses that implement all abstract methods can be instantiated.
* **Why `Notification` is an abstract class while `Schedulable` is an interface:** `Notification` represents an "is-a" base concept that holds shared state (`recipient`, `message`) and shared concrete logic (`send()`), whereas `Schedulable` represents a "can-do" capability (`schedule(String dateTime)`) that only applies to certain notification types (`SmsNotification` and `EmailNotification`, but not `PushNotification`).

### Output
```text
--- Sending All Notifications ---
[SMS] To: 0241234567 | Message: "DCIT 201 lecture moves to JQB ..." | Cost: GHS 0.05
[Email] To: abel.amissah@st.ug.edu.gh | Message: "Please submit Assignment 1 on ..." | Cost: GHS 0.00
[Push] To: tok_ug_student_9981 | Message: "Your mid-semester grades are n..." | Cost: GHS 0.00
[SMS] To: 0559876543 | Message: "Reminder from the Department o..." | Cost: GHS 0.10
[Email] Failed to send: invalid recipient (invalid-email-address)

Total Cost of Valid Notifications: GHS 0.15

--- Scheduling Valid Schedulable Notifications ---
SMS to 0241234567 scheduled for 2026-12-15 08:00 AM
Email to abel.amissah@st.ug.edu.gh scheduled for 2026-12-15 08:00 AM
SMS to 0559876543 scheduled for 2026-12-15 08:00 AM
```

---

## AI Tool Usage Statement
I used an AI assistant to break down the assignment instructions into simple steps, clarify object-oriented programming concepts in Java, and troubleshoot compiler and syntax errors while building and testing my solutions.