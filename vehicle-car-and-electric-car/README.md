\# Vehicle, Car and Electric Car



\## Problem

Every vehicle has a brand and registration number. A car is a vehicle that additionally

has a seating capacity. An electric car is a car that additionally has a battery capacity

and charging range. Create a multilevel inheritance hierarchy using the classes

`Vehicle`, `Car` and `ElectricCar`, each with appropriate data members and display

methods. Create an `ElectricCar` object and display the complete vehicle information.



\## Class Hierarchy

```

Vehicle  (brand, registrationNumber)

&#x20; └── Car  (seatingCapacity)

&#x20;       └── ElectricCar  (batteryCapacity, chargingRange)

```



\## Concepts

Multilevel inheritance, `extends`, `super()` constructor chaining, `super.method()`,

method overriding



\## Run

```bash

javac Vehicle.java Car.java ElectricCar.java Main.java

java Main

```



\## Output

```

ELECTRIC VEHICLE INFORMATION SYSTEM

Brand: Tata Nexon EV

Registration Number: KA01EV1234

Seating Capacity: 5

Battery Capacity: 40.5 kWh

Charging Range: 465 km

\--------------------------

```

