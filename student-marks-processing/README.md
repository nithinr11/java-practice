\# Student Marks Processing



\## Problem

A college wants to calculate the total marks of students studying different numbers of

subjects: two, three or four. Create a `MarksCalculator` class with overloaded

`calculateTotal()` methods that accept two, three and four integer arguments, and

display the total marks for each student.



\## How Java Picks the Method

| Call | Method used |

|------|-------------|

| `calculateTotal(78, 85)` | two subjects |

| `calculateTotal(65, 72, 80)` | three subjects |

| `calculateTotal(55, 60, 70, 90)` | four subjects |



\## Concepts

Method overloading, compile-time polymorphism, methods with return values



\## Run

```bash

javac MarksCalculator.java Main.java

java Main

```



\## Output

```

STUDENT MARKS PROCESSING

Rahul (2 subjects): 163

Priya (3 subjects): 217

Amit (4 subjects): 275

```

