\# Bank Account Initialization



\## Problem

In a banking application, customers can open accounts in different ways. Some give only

their name, while others also give an account number and an initial deposit. Create a

`BankAccount` class with overloaded constructors:

\- account holder's name

\- account holder's name and account number

\- account holder's name, account number and initial balance



Display the account details.



\## Default Values

| Field not given | Value used |

|-----------------|------------|

| Account number | 0 |

| Balance | 0 |



\## Concepts

Constructor overloading, constructor chaining with `this(...)`, `long` data type



\## Run

```bash

javac BankAccount.java Main.java

java Main

```



\## Output

```

BANK ACCOUNT INITIALIZATION

Account Holder: Rahul

Account Number: 0

Balance: Rs. 0.00

\--------------------------

Account Holder: Priya

Account Number: 50010023456

Balance: Rs. 0.00

\--------------------------

Account Holder: Amit

Account Number: 50010098765

Balance: Rs. 25000.00

\--------------------------

```

