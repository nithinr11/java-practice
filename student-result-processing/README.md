\# Student Result Processing



\## Problem

A college wants to automate student result calculation. Every student has a USN,

name and marks in three subjects. Create a `StudentResult` class with separate methods

to accept marks, calculate total and average, and display the result.



\## Result Rules Used

| Condition | Result |

|-----------|--------|

| Any subject below 35 | Fail |

| All subjects 35+, average 75 or more | Pass - Distinction |

| All subjects 35+, average 60 to 74.99 | Pass - First Class |

| All subjects 35+, average 50 to 59.99 | Pass - Second Class |

| All subjects 35+, average below 50 | Pass |



\## Concepts

Methods, methods with parameters, arithmetic, nested if-else, formatted output



\## Run

```bash

javac StudentResult.java Main.java

java Main

```



\## Output

```

STUDENT RESULT PROCESSING

USN: 1RV23CS001

Name: Rahul

Marks: 78, 85, 92

Total: 255

Average: 85.00

Result: Pass - Distinction

\--------------------------

USN: 1RV23CS002

Name: Priya

Marks: 55, 62, 48

Total: 165

Average: 55.00

Result: Pass - Second Class

\--------------------------

USN: 1RV23CS003

Name: Amit

Marks: 30, 45, 50

Total: 125

Average: 41.67

Result: Fail

\--------------------------

```

