\# Bank Account Initialization Using super()



\## Problem

Every bank account has an account number and an account holder's name. A savings account

additionally has an interest rate. The account number and holder's name should be

initialized through the superclass constructor, and the interest rate through the subclass

constructor. Create a superclass `BankAccount` with a parameterized constructor and a

subclass `SavingsAccount` with its own constructor, using `super()` to invoke the

superclass constructor.



\## Class Structure

| Class | Role | Initialized in its constructor |

|-------|------|--------------------------------|

| `BankAccount` | Superclass | accountNumber, holderName |

| `SavingsAccount` | Subclass (`extends BankAccount`) | interestRate (accountNumber and holderName via `super(...)`) |



\## Concepts

Inheritance, `super()` constructor call, parameterized constructors, method overriding



\## Run

```bash

javac BankAccount.java SavingsAccount.java Main.java

java Main

```



\## Output

```

SAVINGS ACCOUNT DETAILS

Account Number: 50010023456

Account Holder: Priya

Interest Rate: 4.50%

\--------------------------

Account Number: 50010098765

Account Holder: Amit

Interest Rate: 3.75%

\--------------------------

```

