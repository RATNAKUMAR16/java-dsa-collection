# Java Data Structures and Algorithms

A tested Java collection of a generic stack, circular integer queue, insertion sort, and binary search.

## Objective
Practice API invariants and foundational algorithms.

## Technologies Used
Java 17+ standard library.

## Requirements
JDK 17+.

## Working Principle
Stack and queue report underflow/overflow explicitly. Binary search requires sorted input; insertion sort mutates the provided array.

## Implementation
`src/Algorithms.java` provides the structures and algorithms; tests cover ordering and edge cases.

## Execution Instructions
`javac -d out src/*.java tests/SmokeTest.java && java -ea -cp out SmokeTest`; demo: `java -cp out Algorithms`.

## Circuit Diagram
Not applicable: software algorithms.

## Results and Output
Results are computed from fixed examples; no benchmark claims are made.

## Applications
Data-structure study and reusable algorithm practice.

## Future Improvements
Add linked lists, merge sort, and complexity benchmarks.
