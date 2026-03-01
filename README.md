

# S1-Tasca9 – Enums, Dates & Records

## Description

This task introduces three fundamental Java concepts used to write clearer, safer, and more modern code:

- **Enums** to represent controlled sets of constant values.
- **Java Time API** to work with dates and time in a robust way.
- **Records** to create immutable data classes with less boilerplate code.

The goal is to understand how these tools improve readability, safety, and structure in real-world applications.

---

# Level 1 – Enums

Enums allow defining a fixed set of values with meaningful names. They help prevent invalid data and make program logic clearer compared to using Strings or integers.

---

## Exercise 1

### Statement

Create an enum named `Day` containing the days of the week.  
Create a method that receives a `Day` and prints whether it is a **workday** or a **weekend**.

### Implementation

- A `Day` enum defines the seven days of the week.
- A static method receives a `Day` value as a parameter.
- A `switch` statement determines whether the received day is a workday or weekend.
- The result is printed directly to the console.

### Example Output

```
It's a workday
```

---

## Class Responsibilities

### Main

- Starts program execution
- Calls the method that evaluates the selected day
- Displays the result in the console

### DayFilter

- Contains the `Day` enum
- Implements the logic to classify days using a switch statement

---

## Requirements

- Java 16 or higher
- Use enums to represent fixed values
- Separate logic from the main class