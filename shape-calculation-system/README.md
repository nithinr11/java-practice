\# Shape Calculation System



\## Problem

A geometry application calculates the area of different shapes. A shape has a method

named `calculateArea()`, and a rectangle and a circle each calculate their area

differently. Create a superclass `Shape` with `calculateArea()`, and subclasses

`Rectangle` and `Circle` that override it. Use a superclass reference of type `Shape` to

refer to a `Rectangle` object and a `Circle` object, invoke the overridden method through

the reference, and observe the output.



\## Formulas

\- Rectangle = length x breadth

\- Circle = pi x radius x radius



\## How It Works

| Statement | Reference type | Object type | Method that runs |

|-----------|----------------|-------------|------------------|

| `Shape s1 = new Rectangle(5, 3);` | Shape | Rectangle | `Rectangle.calculateArea()` |

| `Shape s2 = new Circle(7);` | Shape | Circle | `Circle.calculateArea()` |



\## Concepts

Superclass reference to subclass object (upcasting), method overriding, runtime

polymorphism (dynamic method dispatch)



\## Run

```bash

javac Shape.java Rectangle.java Circle.java Main.java

java Main

```



\## Output

```

SHAPE CALCULATION SYSTEM

Area of Rectangle: 15.00

Area of Circle: 153.94

```

