\# Student and Research Student Details



\## Problem

A university maintains student details. Every student has a USN, name and department.

A research student is a student who additionally has a research topic and a research

guide name. Create a superclass `Student` and a subclass `ResearchStudent`, and use

inheritance to display the complete information of a research student.



\## Class Structure

| Class | Role | Members |

|-------|------|---------|

| `Student` | Superclass | usn, name, department, `displayDetails()` |

| `ResearchStudent` | Subclass (`extends Student`) | researchTopic, guideName, overridden `displayDetails()` |



\## Concepts

Inheritance, `extends`, `super` constructor call, `super.method()`, method overriding



\## Run

```bash

javac Student.java ResearchStudent.java Main.java

java Main

```



\## Output

```

RESEARCH STUDENT DETAILS

USN: 1RV23RS001

Name: Ananya

Department: Computer Science

Research Topic: Machine Learning in Healthcare

Research Guide: Dr. Rao

\--------------------------

USN: 1RV23RS002

Name: Karthik

Department: Information Science

Research Topic: Blockchain Security

Research Guide: Dr. Mehta

\--------------------------

```

