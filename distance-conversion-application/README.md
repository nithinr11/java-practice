\# Distance Conversion Application



\## Problem

A unit conversion application converts distances given in kilometres, metres or miles

into metres. Create a `DistanceConverter` class with overloaded `convert()` methods

that use different parameter types or numbers of parameters.



\## Conversions Used

\- 1 kilometre = 1000 metres

\- 1 mile = 1609.344 metres



\## How Java Picks the Method

| Call | Method used |

|------|-------------|

| `convert(5)` | kilometres (one int) |

| `convert(2, 350)` | kilometres and metres (two ints) |

| `convert(1.5)` | miles (one double) |



\## Concepts

Method overloading (by number and type of parameters), compile-time polymorphism



\## Run

```bash

javac DistanceConverter.java Main.java

java Main

```



\## Output

```

DISTANCE CONVERSION APPLICATION

5 km = 5000 m

2 km 350 m = 2350 m

1.5 miles = 2414.02 m

```

