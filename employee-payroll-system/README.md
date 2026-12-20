\# Employee Payroll System



\## Problem

Every employee has an employee ID and name. A manager is an employee who additionally has

a department and a bonus amount. The common employee details should be initialized using

the superclass constructor. Create a superclass `Employee` with a parameterized

constructor, and a subclass `Manager` whose constructor accepts employee ID, name,

department and bonus, using `super()` to initialize the inherited details.



\## Class Structure

| Class | Role | Initialized in its constructor |

|-------|------|--------------------------------|

| `Employee` | Superclass | id, name |

| `Manager` | Subclass (`extends Employee`) | department, bonus (id and name via `super(...)`) |



\## Concepts

Inheritance, `super()` constructor call, parameterized constructors, method overriding



\## Run

```bash

javac Employee.java Manager.java Main.java

java Main

```



\## Output

```

EMPLOYEE PAYROLL SYSTEM

Employee ID: 101

Name: Aditi

Department: Engineering

Bonus: Rs. 50000.00

\--------------------------

Employee ID: 102

Name: Vikas

Department: Marketing

Bonus: Rs. 35000.50

\--------------------------

```

