# Student Course Registration System

A simple Java console application for managing students, courses, and course registrations.

## Features
- Add a student.
- Add a course with a maximum capacity.
- Display courses that still have available seats.
- Register a student in a course.
- Display the courses registered by a student.
- Prevent duplicate student IDs, course codes, and duplicate registrations.
- Prevent registration when a course is full.

## Project structure
```text
Student-Course-Registration-System/
├── src/
│   ├── Main.java
│   ├── Student.java
│   ├── Course.java
│   └── RegistrationSystem.java
├── README.md
└── .gitignore
```

## Requirements
- Java JDK 8 or later.

## How to run
Open a terminal in the project folder and run:

```bash
javac src/*.java
java -cp src Main
```

The program starts with two sample students and two sample courses. Use the menu to test the features.

## Team collaboration
Use separate branches for team members, commit meaningful changes, and merge work through pull requests. Record only work that each member actually completes.
- Team members work on separate branches and review changes via pull requests before merging into `main`.
