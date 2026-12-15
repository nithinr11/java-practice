\# Vehicle Management System



\## Problem

Every vehicle has a brand, model and registration number. A car is a type of vehicle

and additionally has a number of doors and a fuel type. Create a superclass `Vehicle`

with data members and a method to display vehicle details, and a subclass `Car` that

inherits from `Vehicle` and adds more data members. Display all the details of a car

using an object of the subclass.



\## Class Structure

| Class | Role | Members |

|-------|------|---------|

| `Vehicle` | Superclass | brand, model, registrationNumber, `displayDetails()` |

| `Car` | Subclass (`extends Vehicle`) | numberOfDoors, fuelType, overridden `displayDetails()` |



\## Concepts

Inheritance, `extends`, `super` constructor call, `super.method()`, method overriding



\## Run

```bash

javac Vehicle.java Car.java Main.java

java Main

```



\## Output

```

VEHICLE MANAGEMENT SYSTEM

Brand: Maruti Suzuki

Model: Swift

Registration Number: KA01AB1234

Number of Doors: 4

Fuel Type: Petrol

\--------------------------

Brand: Tata

Model: Nexon

Registration Number: KA05CD5678

Number of Doors: 4

Fuel Type: Diesel

\--------------------------

```

