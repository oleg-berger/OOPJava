# Assignment 1. Classes and Methods

Berezin Oleg, IT-2608  
CS 2155 Object-Oriented Programming (Java), Variant 7

I wrote a Java program that keeps track of university courses and the students enrolled in each course.

Each course has a unique ID, a name, a duration in hours and a number of credits. The university stores up to six courses in an array. You can add a course, find or remove it by ID, and calculate the average and maximum number of credits.

## How to run

Install a JDK and open a terminal in the OOPJava folder. Compile the Java files and run the example with these commands.

```sh
mkdir -p task1/out
javac -d task1/out task1/*.java
java -cp task1/out task1.main
```

The example runs without user input. It prints the average and maximum before adding any courses, so both values are zero.

## Tests

After compiling, run the test class from the same folder.

```sh
java -cp task1/out task1.TestCourse
```

The program prints PASS or FAIL for each of the eight checks. They cover course details, unique IDs, search and removal, an empty university and negative credits.
