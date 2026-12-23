\# Person, Student and Graduate Student



\## Problem

Every person has a name and age. A student is a person who additionally has a USN and

course name. A graduate student is a student who additionally has a specialization and

project title. Create a multilevel inheritance hierarchy with `Person`, `Student` and

`GraduateStudent`, create an object of `GraduateStudent` and display all the details.



\## Class Hierarchy

```

Person  (name, age)

&#x20; └── Student  (usn, courseName)

&#x20;       └── GraduateStudent  (specialization, projectTitle)

```



\## Concepts

Multilevel inheritance, `extends`, `super()` constructor chaining, `super.method()`,

method overriding



\## Run

```bash

javac Person.java Student.java GraduateStudent.java Main.java

java Main

```



\## Output

```

GRADUATE STUDENT DETAILS

Name: Ananya

Age: 24

USN: 1RV23MC001

Course: MCA

Specialization: Artificial Intelligence

Project Title: Smart Attendance System

\--------------------------

```

