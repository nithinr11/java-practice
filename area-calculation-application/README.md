\# Area Calculation Application



\## Problem

A geometry application calculates the area of different shapes using the same method

name. Create an `AreaCalculator` class with overloaded `calculateArea()` methods:

\- one `int` argument: area of a square

\- two `int` arguments: area of a rectangle

\- one `double` argument: area of a circle



\## Formulas

\- Square = side x side

\- Rectangle = length x breadth

\- Circle = pi x radius x radius



\## How Java Picks the Method

| Call | Method used |

|------|-------------|

| `calculateArea(5)` | Square (int) |

| `calculateArea(6, 4)` | Rectangle (two ints) |

| `calculateArea(5.0)` | Circle (double) |



\## Concepts

Method overloading, compile-time polymorphism, `Math.PI`



\## Run

```bash

javac AreaCalculator.java Main.java

java Main

```



\## Output

```

AREA CALCULATION APPLICATION

Area of square (side 5): 25

Area of rectangle (6 x 4): 24

Area of circle (radius 3.5): 38.48

Area of circle (radius 7.0): 153.94

```

