DCIT 201 Assignment 1 – Object-Oriented Programming in Java

Name: Obey Kian Billma Nana Agyekumwaa
Student ID: 22465364
GitHub Repository: https://github.com/billma112/DCIT201-Assignment1-Java-22465364


Question 1: Encapsulation – Mobile Money Wallet

How to Run

Navigate to the q1-encapsulation folder and run:

javac *.java
java WalletTest

Program Output

true
false
false
true
true
false
true
false
true
Balance: 200.00, Owner: Kofi, Phone: ******9321  
Balance: 200.00, Owner: Akua, Phone: ******6543 

Explanation

The MoMoWallet class does not have a setBalance() method because the balance should not be changed directly from outside the class. All changes must go through methods such as deposit(), withdraw() and transfer(), which check the relevant conditions before modifying the balance.

There is also no getPin() method because the PIN is confidential and should not be accessible from outside the class.

If the balance were public, other parts of the program could change it directly without following the wallet's rules. This could allow invalid balances or bypass the daily withdrawal limit and transaction controls.

Question 2: Inheritance – Transport Fares

How to Run

Navigate to the q2-inheritance folder and run:

javac *.java
java VehicleTest

Program Output

Reg: GA-1245-23 | Capacity: 12| Route: Madina to Oyarifa
19.0
Reg: GB-2648-24 | Capacity: 4| Air-Conditioning:  No
50.0
Reg: GT-7691-21 | Capacity: 35 | Company Name: AllStar
55.0
Reg: GS-1100-24 | Capacity: 70 | Company Name: Safe Travels | Wifi Available: No
180.0

Class Hierarchy

                 Vehicle
                    |
       -------------------------
       |          |            |
     Trotro      Taxi      IntercityBus
                                |
                              VipBus

Explanation

The getRegistrationNumber() method in Vehicle is declared final. This means subclasses can inherit and use the method, but cannot override it.

When I attempted to override it in Taxi, the compiler produced an error because a final method cannot be overridden.

Compiler Error:

Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
              ^
  overridden method is final
1 error

This restriction helps preserve the original implementation of the method across all subclasses.

Question 3: Polymorphism – Staff Payroll

How to Run

Navigate to the q3-polymorphism folder and run:

javac *.java
java PayrollTest

Program Output

StaffId: ST004, Name: Yaw , Role: Intern , Monthly Salary: 1200.00
Yaw receives a fixed stipend of GHS 1200.

Total Payroll: GHS 13700.0
10% Bonus: GHS 500.0
15% Bonus: GHS 750.0

Explanation

Compile-time polymorphism:

The two overloaded calculateBonus() methods in the Payroll class demonstrate compile-time polymorphism. One accepts an Employee object and calculates a 10% bonus, while the other accepts an additional percentage parameter.

Run-time polymorphism:

Run-time polymorphism is demonstrated through method overriding in the employee subclasses. HourlyEmployee, CommissionEmployee and Intern provide their own implementations of inherited methods.

Even though the array is declared as Employee[], each object retains its actual class type. When methods such as calculatePay() and getRole() are called, Java executes the appropriate overridden method for that particular object. This is why each employee displays the correct role and pay.

AI Usage Declaration

I used ChatGPT to help explain Java concepts, understand compiler errors and debug parts of my assignment. I also received assistance with some code and reviewed the resulting implementations while working through the assignment.