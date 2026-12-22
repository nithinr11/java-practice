\# Sports Equipment Rental



\## Problem

Every equipment item has an equipment name and a rental charge per day. A bicycle is a

type of equipment and additionally has a gear count. The bicycle rental class should use

the inherited rental charge to calculate the rental amount for the number of days rented.

Create a superclass `Equipment` with `equipmentName` and `rentalCharge`, and a subclass

`Bicycle` with `gearCount`. Use `super` to access the rental charge and calculate the

total rental cost.



\## Formula

Total rental cost = rental charge per day x days rented



\## Class Structure

| Class | Role | Members |

|-------|------|---------|

| `Equipment` | Superclass | equipmentName, rentalCharge, `displayDetails()` |

| `Bicycle` | Subclass (`extends Equipment`) | gearCount, daysRented, `calculateRentalCost()`, overridden `displayDetails()` |



\## Concepts

Inheritance, `super.field`, `super.method()`, `super()` constructor call, method overriding



\## Run

```bash

javac Equipment.java Bicycle.java Main.java

java Main

```



\## Output

```

SPORTS EQUIPMENT RENTAL

Equipment Name: Mountain Bike

Rental Charge per Day: Rs. 300.00

Gear Count: 21

Days Rented: 3

Total Rental Cost: Rs. 900.00

\--------------------------

Equipment Name: City Bike

Rental Charge per Day: Rs. 150.00

Gear Count: 6

Days Rented: 5

Total Rental Cost: Rs. 750.00

\--------------------------

```

