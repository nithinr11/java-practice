\# Payment Processing System



\## Problem

An online payment application supports different payment options: an amount alone, an

amount with a transaction ID, or an amount with a transaction ID and payment mode.

Create a `Payment` class with overloaded `makePayment()` methods to support these

options, and display the payment details.



\## Default Values

| Detail not given | Value used |

|------------------|------------|

| Transaction ID | Not Provided |

| Payment mode | Not Specified |



\## How Java Picks the Method

| Call | Method used |

|------|-------------|

| `makePayment(1500)` | amount only |

| `makePayment(2500.50, "TXN1001")` | amount + transaction ID |

| `makePayment(799, "TXN1002", "UPI")` | amount + transaction ID + mode |



\## Concepts

Method overloading, compile-time polymorphism, calling one overloaded method from another



\## Run

```bash

javac Payment.java Main.java

java Main

```



\## Output

```

PAYMENT PROCESSING SYSTEM

Amount: Rs. 1500.00

Transaction ID: Not Provided

Payment Mode: Not Specified

\--------------------------

Amount: Rs. 2500.50

Transaction ID: TXN1001

Payment Mode: Not Specified

\--------------------------

Amount: Rs. 799.00

Transaction ID: TXN1002

Payment Mode: UPI

\--------------------------

```

