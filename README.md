# Java After-School Class — Curriculum & Examples

A comprehensive 10-week Java programming course designed for after-school instruction. This repository contains all lesson materials, code examples, and practice exercises from the curriculum.

---

## Table of Contents

1. [Overview](#overview)
2. [Prerequisites](#prerequisites)
3. [Course Structure](#course-structure)
4. [Week 2: Control Flow & Loops](#week-2-control-flow--loops)
5. [Week 3: Functions & Math](#week-3-functions--math)
6. [Week 4: Arrays](#week-4-arrays)
7. [Week 5: Introduction to Classes & Objects](#week-5-introduction-to-classes--objects)
8. [Week 6: OOP Deep Dive, File I/O & Enums](#week-6-oop-deep-dive-file-io--enums)
9. [Week 7: Collections — ArrayList & Deque](#week-7-collections--arraylist--deque)
10. [Week 8: Linked Lists](#week-8-linked-lists)
11. [Week 9: Inheritance](#week-9-inheritance)
12. [Week 10: Interfaces](#week-10-interfaces)
13. [Project Structure](#project-structure)
14. [How to Run the Examples](#how-to-run-the-examples)

---

## Overview

This course progresses from fundamental Java syntax through object-oriented programming concepts to more advanced topics like inheritance and interfaces. Each week builds on the previous one, with hands-on examples and exercises to reinforce learning.

---

## Prerequisites

- Basic familiarity with programming concepts (variables, basic syntax)
- Java Development Kit (JDK) 8 or higher installed
- A text editor or IDE (e.g., VS Code, IntelliJ IDEA, Eclipse)

---

## Course Structure

| Week | Topic | Key Concepts |
|------|-------|--------------|
| 2 | Control Flow & Loops | `for`, `while`, `do-while`, `switch`, `break`, `continue` |
| 3 | Functions & Math | Pass-by-value, method overloading, `Math` class |
| 4 | Arrays | Fixed-size arrays, pass-by-reference for arrays |
| 5 | Classes & Objects | Classes, objects, methods, `this`, access modifiers |
| 6 | OOP, File I/O, Enums | Constructors, getters/setters, file I/O, enums, command-line args |
| 7 | Collections | `ArrayList`, `ArrayDeque`, `Deque` |
| 8 | Linked Lists | Custom linked list implementation, `LinkedList` API |
| 9 | Inheritance | `extends`, method overriding, `super` |
| 10 | Interfaces | `interface`, `implements`, polymorphism |

---

## Week 2: Control Flow & Loops

**Location:** `Week 2/examples/`

Covers looping constructs and conditional branching.

| File | Description |
|------|-------------|
| `LoopExamples.java` | Demonstrates `for`, `do-while`, and `while` loops with simple counting examples |
| `SwitchStatementExample.java` | Uses `switch` to map day-of-week names to numbers; includes `Scanner` for user input |
| `BreakAndContinueExample.java` | Shows how `break` exits a loop early and `continue` skips an iteration |

---

## Week 3: Functions & Math

**Location:** `Week 3/examples/`

Introduces methods, parameter passing, and the `Math` class.

| File | Description |
|------|-------------|
| `JavaFunctionsExample1.java` | Pass-by-value: primitives are copied, so changes inside a method don't affect the original |
| `JavaFunctionsExample2.java` | Method overloading: multiple `foo()` methods with different parameter types (`int`, `double`, `char`) |
| `JavaFunctionsExample3.java` | Function sequencing: `main` → `foo` → `foo2` to illustrate call stack flow |
| `JavaFunctionsExercise1.java` | **Exercise:** Even/odd checker using input validation (0–10) and helper functions |
| `JavaMathBasics.java` | Overview of `Math` methods: `pow`, `abs`, `sqrt`, `round`, `ceil`, `floor`, `min`, `max`, `PI`, `E` |
| `JavaMathExample1.java` | **Exercise:** Hypotenuse calculator \( c = \sqrt{a^2 + b^2} \) using `Math.pow` and `Math.sqrt` |
| `JavaMathExample2.java` | **Exercise:** Circle geometry — circumference, area, volume given radius using `Math.PI` |

---

## Week 4: Arrays

**Location:** `Week 4/examples/`

Covers fixed-size arrays and array manipulation.

| File | Description |
|------|-------------|
| `JavaArray.java` | Arrays as reference types: passing an array to a method modifies the original |
| `JavaArrayExample1.java` | **Exercise:** Compute sum and average of an integer array |
| `JavaArrayEcample2.java` | **Exercise:** Count occurrences of a user-specified target in a randomly filled array |
| `JavaArrayExample3.java` | **Exercise:** Find the maximum and minimum values in an integer array |

---

## Week 5: Introduction to Classes & Objects

**Location:** `Week 5/examples/`

First introduction to object-oriented programming in Java.

| File | Description |
|------|-------------|
| `BankAccount.java` | Bank account class with `deposit()`, `withdraw()`, `getBalance()`, `displayAccountInfo()`; demonstrates `public`/`private`, `this`, and encapsulation |
| `Main.java` | Quick reference for array initialization, `Integer`/`Double`, `String`, and `System.gc()` |

---

## Week 6: OOP Deep Dive, File I/O & Enums

**Location:** `Week 6/examples/`

Covers constructors, encapsulation, file handling, and enums.

| File | Description |
|------|-------------|
| `Student.java` | Student class with default and parameterized constructors; getters/setters with validation (e.g., GPA 0–4) |
| `Main.java` | Creates `Student` objects and uses `setGPA()` / `getGPA()` |
| `FileReaderExample.java` | Reads a file line-by-line using `BufferedReader` and `FileReader` with try-with-resources |
| `WriteFile.java` | Writes text to a file using `BufferedWriter` and `FileWriter` |
| `CheckFileExist.java` | Command-line file checker: uses `java.io.File` to inspect name, path, existence, readability, size |
| `JavaCommandLine.java` | Parses and prints `String[] args` from the command line |
| `JavaEnumsExample1.java` | Defines and uses a `DaysOfTheWeek` enum |

---

## Week 7: Collections — ArrayList & Deque

**Location:** `Week 7/examples/`

Introduces dynamic collections from `java.util`.

| File | Description |
|------|-------------|
| `ArrayListExample.java` | Basic `ArrayList<String>` usage: `add`, `get`, `set`, `remove`, `size`, `clear`, for-each loop |
| `DequeExample.java` | `ArrayDeque` operations: `addFirst`, `addLast`, `removeFirst`, `removeLast`, `peekFirst`, `peekLast` |
| `JavaArrayListExample1.java` | **Exercise:** Reverse an `ArrayList` using a `Deque` by adding elements to the front |
| `JavaArrayListExample2.java` | **Exercise:** Rotate an `ArrayList` right by `k` positions using `add(0, remove(last))` |

---

## Week 8: Linked Lists

**Location:** `Week 8/Examples/`

Covers both built-in and custom linked list implementations.

| File | Description |
|------|-------------|
| `JavaLinkedListExample1.java` | Uses `java.util.LinkedList` with `add`, `addFirst`, `addLast`, `remove`, `removeFirst`, `removeLast` |
| `LList.java` | **Custom singly linked list** with a private `Node` class; implements `append()`, `display()`, `delete()`, `contains()` |
| `Main.java` | Demonstrates the custom `LList` with append, display, delete, and contains operations |

---

## Week 9: Inheritance

**Location:** `Week 9/examples/`

Focuses on class hierarchies and method overriding.

| File | Description |
|------|-------------|
| `JavaInheritanceExample1.java` | Simple inheritance: `Child extends Parent` and inherits `display()` |
| `JavaInheritanceExample2.java` | Constructor chaining and `@Override` for `printName()` in Child |
| `JavaInheritanceExample3.java` | **Exercise:** `Animal` base class with `Dog` and `Cat` subclasses; `makeSound()` overridden for each |
| `JavaInheritanceExample4.java` | **Exercise:** `Device` with `Laptop` and `Smartphone`; `displayDetails()`, `applyDiscount()`, `powerOn()`, plus subclass-specific methods |
| `JavaInheritanceExample5.java` | **Exercise:** `Vehicle` with `Car` and `Truck`; `honk()` and `displayDetails()` overridden; `openSunroof()`, `loadCargo()` as subclass-specific methods |

---

## Week 10: Interfaces

**Location:** `Week 10/examples/`

Introduces interfaces and polymorphic behavior.

| File | Description |
|------|-------------|
| `PaymentMethod.java` | Interface declaring `authorizePayment(double)` and `processPayment(double)` |
| `CreditCard.java` | Implements `PaymentMethod` for credit card payments |
| `PayPal.java` | Implements `PaymentMethod` for PayPal payments |
| `Main.java` | Creates `CreditCard` and `PayPal` instances and calls both methods polymorphically |
| `Prompt.md` | Written assignment prompt describing the payment system interface design |

---

## Project Structure

```
java-class/
├── README.md
├── Week 2/
│   └── examples/
│       ├── LoopExamples.java
│       ├── SwitchStatementExample.java
│       └── BreakAndContinueExample.java
├── Week 3/
│   └── examples/
│       ├── JavaFunctionsExample1.java
│       ├── JavaFunctionsExample2.java
│       ├── JavaFunctionsExample3.java
│       ├── JavaFunctionsExercise1.java
│       ├── JavaMathBasics.java
│       ├── JavaMathExample1.java
│       └── JavaMathExample2.java
├── Week 4/
│   └── examples/
│       ├── JavaArray.java
│       ├── JavaArrayExample1.java
│       ├── JavaArrayEcample2.java
│       └── JavaArrayExample3.java
├── Week 5/
│   └── examples/
│       ├── BankAccount.java
│       └── Main.java
├── Week 6/
│   └── examples/
│       ├── Main.java
│       ├── Student.java
│       ├── FileReaderExample.java
│       ├── WriteFile.java
│       ├── CheckFileExist.java
│       ├── JavaCommandLine.java
│       └── JavaEnumsExample1.java
├── Week 7/
│   └── examples/
│       ├── ArrayListExample.java
│       ├── DequeExample.java
│       ├── JavaArrayListExample1.java
│       └── JavaArrayListExample2.java
├── Week 8/
│   └── Examples/
│       ├── JavaLinkedListExample1.java
│       ├── LList.java
│       └── Main.java
├── Week 9/
│   └── examples/
│       ├── JavaInheritanceExample1.java
│       ├── JavaInheritanceExample2.java
│       ├── JavaInheritanceExample3.java
│       ├── JavaInheritanceExample4.java
│       └── JavaInheritanceExample5.java
└── Week 10/
    └── examples/
        ├── PaymentMethod.java
        ├── CreditCard.java
        ├── PayPal.java
        ├── Main.java
        └── Prompt.md
```

---

## How to Run the Examples

1. **Navigate to the example directory:**
   ```bash
   cd "Week X/examples"
   ```
   (Use `Examples` for Week 8.)

2. **Compile a Java file:**
   ```bash
   javac ClassName.java
   ```

3. **Run the compiled class:**
   ```bash
   java ClassName
   ```

4. **For files with packages** (e.g., `package week_2`), run from the project root:
   ```bash
   javac "Week 2/examples/LoopExamples.java"
   java -cp "Week 2/examples" week_2.LoopExamples
   ```

5. **Command-line arguments** (for `CheckFileExist`, `JavaCommandLine`):
   ```bash
   java JavaCommandLine arg1 arg2 arg3
   java week_6.CheckFileExist example.txt
   ```

6. **File I/O:** Ensure `example.txt` exists in the working directory when running `FileReaderExample`, or create it first.

---

## License & Usage

This curriculum and its examples are intended for educational use. Feel free to adapt and share for teaching purposes.
