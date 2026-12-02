# DSA in Java Practice

A collection of beginner-friendly Data Structures and Algorithms (DSA) solutions written in Java. This repository is used to practice core programming concepts, problem-solving patterns, and algorithmic time complexity.

## Problems

| Problem | Topic | Approach | Time Complexity |
| --- | --- | --- | --- |
| [Sum of Natural Numbers](foundation%20problems/SumOfNaturalNums.java) | Mathematical formulas | Gauss's formula | O(1) |
| [Sum of Whole Numbers](foundation%20problems/SumOfWholeNums.java) | Mathematical formulas | Formula for 0 through n - 1 | O(1) |
| [Square Root](foundation%20problems/SquareRoot.java) | Numbers | Incremental search | O(√n) |
| [Prime Number](foundation%20problems/PrimeNumber.java) | Number theory | Divisibility check up to √n | O(√n) |
| [Factors of a Number](foundation%20problems/FactorsOfNumber.java) | Number theory | Linear and optimized factor counting | O(n) / O(√n) |

## Repository Structure

```text
dsa-practice/
├── foundation problems/
│   ├── FactorsOfNumber.java
│   ├── PrimeNumber.java
│   ├── SquareRoot.java
│   ├── SumOfNaturalNums.java
│   └── SumOfWholeNums.java
└── README.md
```

## Requirements

- Java Development Kit (JDK) 8 or later
- A terminal or IDE such as IntelliJ IDEA or VS Code

## Running a Problem

Clone the repository and move into it:

```bash
git clone https://github.com/Developed-by-Pratik/dsa-practice.git
cd dsa-practice
```

Compile and run a Java file. For example:

```bash
javac "foundation problems/PrimeNumber.java"
java -cp "foundation problems" PrimeNumber
```

The source folder contains a separate `main` method for each standalone problem.