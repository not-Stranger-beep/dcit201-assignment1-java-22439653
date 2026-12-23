# DCIT201 Assignment 1: Java OOP Principles

## Student Details
Name : Pinto Clifford Tetteh
Student ID: 22439653

# Repository Link
https://github.com/not-Stranger-beep/dcit201-assignment1-java-22439653
# Question 1: Encapsulation

## How to run

    javac MoMoWallet.java WalletTest.java
    java WalletTest

## Output

    Valid deposit: true
    Invalid deposit: false
    Wrong PIN withdrawal: false
    Successful withdrawal: true
    Transfer: true
    More than balance: false
    Over daily limit: false
    PIN change: true
    Caught: Phone number must be exactly ten digits
    Ama Mensah (024****567): GHS 6500.00
    Kofi Boateng (020****567): GHS 500.00

## Why there is no setBalance() or getPin()

The balance should only change through deposit(), withdraw() and
transfer(), which check the rules first. The PIN is a secret that only
the class needs to check.

If balance were public, any code could set it to any amount, even a
negative one, skipping the PIN, the daily limit and the transaction count.

## Question 2: Inheritance

### How to run

    cd q2-inheritance
    javac *.java
    java VehicleTest

### Output

    Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
    Fare: 19.0
    Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
    Fare: 42.0
    Reg: AS-4321-22 | Capacity: 50 | Company: STC
    Fare: 50.0
    Reg: GW-9999-24 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
    Fare: 75.0

### Class hierarchy

    Vehicle
    |-- Trotro
    |-- Taxi
    |-- IntercityBus
        |-- VipBus

### Compiler error from overriding getRegistrationNumber() in Taxi

    error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  
  overridden method is final
1 error

The method is declared final in Vehicle, so no subclass can override it.

## Question 3: Polymorphism

### How to run

    cd q3-polymorphism
    javac *.java
    java PayrollTest

### Output

    S001 | Ama Mensah | Salaried | GHS 4000.00
    H002 | Kofi Boateng | Hourly | GHS 3500.00
    C003 | Esi Owusu | Commission | GHS 2500.00
    I004 | Yaw Asante | Intern | GHS 1200.00
    Total payroll: GHS 11200.00
    Bonus (10%): GHS 400.00
    Bonus (15%): GHS 600.00
    Ama Mensah is on a fixed amount
    Kofi Boateng worked 170.0 hours
    Esi Owusu sold GHS 10000.0
    Yaw Asante is on a fixed amount

### Compile-time and run-time polymorphism

Compile-time: the two calculateBonus() methods in Payroll share a name
but take different parameters, so the compiler picks one.

Run-time: the subclasses override getRole() and calculatePay(), and Java
picks the version while the program runs.

### Why each role prints correctly

The array type is Employee[], but each element is still its own kind of
object, so Java calls that object's getRole().

# Question 4: Abstraction

### How to run

    cd q4-abstraction
    javac *.java
    java NotificationTest

### Output

    SMS | 0241234567 | Your lecture has been moved to... | GHS 0.05
    Email | ama@st.ug.edu.gh | Your results are ready | GHS 0.00
    Push | tok_abc12345 | New assignment posted | GHS 0.00
    Failed: invalid recipient 12345
    SMS | 0201234567 | Dear student, registration for... | GHS 0.10
    Total cost: GHS 0.15
    SMS to 0241234567 scheduled for 2026-12-24 09:00
    Email to ama@st.ug.edu.gh scheduled for 2026-12-24 09:00
    SMS to 0201234567 scheduled for 2026-12-24 09:00

### Compiler error from new Notification(...)

NotificationTest.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error

Notification is abstract, so it cannot be created directly. It has
methods with no body, which its subclasses must write.

### Abstract class and interface

Notification is an abstract class because all notifications share
fields, a constructor, getters and the send() method.

Schedulable is an interface because it only describes an ability. SMS
and email can be scheduled, but push notifications cannot.




## AI tool statement

I used Claude (an AI tool) for this Assignment. I ran the code, sent Claude my errors and my version of the class, and it corrected the phone and PIN checks.