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

---

## Exercise 2

### Statement

Create an enum named `Level` with the values `LOW`, `MEDIUM`, and `HIGH`.  
Create a class `Task` that contains a `Level` property and demonstrate how the behavior changes depending on the level.

### Implementation

- A nested enum `Level` defines the possible task levels.
- The `Task` class contains a name and a level.
- A constructor initializes both properties.
- A method prints different information depending on the task level using a `switch` statement.
- Different `Task` objects are created in `Main` to demonstrate behavior changes.

### Example Output

```
This task has low priority.
This task has medium priority.
This task has high priority.
```

---

## Exercise 3

### Statement

Add methods inside an enum to demonstrate that enums can contain logic and behavior.  
Create a method named `getColor()` inside the `Level` enum that returns a color depending on the level value.

### Implementation

- The `Level` enum was extended to include additional behavior.
- Each enum value (`LOW`, `MEDIUM`, `HIGH`) stores its own color.
- A private attribute stores the color for each level.
- A private constructor initializes the color when each enum value is created.
- A public method `getColor()` returns the color associated with the level.
- The method is invoked from `Main` to demonstrate that enums can contain logic and data.

### Example Output

```
green
yellow
red
```

## Exercise 4

### Statement

Convert a `String` into an enum using `valueOf()` and handle errors if the value is not valid.

### Implementation

- A method receives a `String` representing a level value.
- The method attempts to convert the text into a `Level` enum using `Level.valueOf()`.
- The conversion is wrapped inside a `try-catch` block.
- If the value matches an existing enum constant, the converted enum is used normally.
- If the value is invalid, an `IllegalArgumentException` is captured and a controlled error message is displayed.
- The logic is separated into a reusable static method to keep `Main` clean.

### Example Output

```
Converted level: LOW
Color: green
Invalid level value: low
Converted level: HIGH
Color: red
```

## Class Responsibilities

### Main

- Starts program execution
- Calls the method that evaluates the selected day
- Displays the result in the console

### DayFilter

- Contains the `Day` enum
- Implements the logic to classify days using a switch statement

### Task

- Represents a task with a name and a level
- Contains the `Level` enum
- Implements behavior that changes depending on the task level

---

## Requirements

- Java 16 or higher
- Use enums to represent fixed values
- Separate logic from the main class

---

# Level 2 – Date and Time (java.time API)

## Overview

This level introduces the Java 8 `java.time` API, designed to work with dates and times in a clear, safe, and modern way.  
It replaces the old `Date` and `Calendar` classes, which were difficult to use and prone to errors.

The goal is to learn how to represent time precisely, perform temporal calculations, compare dates, format outputs, and manage schedules or planning systems.

---

## Exercise 1

### Statement

Display the current date and time using:

- `LocalDate`
- `LocalTime`
- `LocalDateTime`

### Implementation

- The program retrieves the current system date using `LocalDate.now()`.
- The current time is obtained with `LocalTime.now()`.
- The current date and time together are obtained using `LocalDateTime.now()`.
- Each value is printed to the console using the default ISO-8601 format provided by the `java.time` API.

---

## Exercise 2

### Statement

Calculate the difference between two dates using `Period` or `Duration`.

### Implementation

- Two dates are created using the `LocalDate` class.
- One date represents the current date using `LocalDate.now()`.
- A second date is created manually using `LocalDate.of()`.
- The difference between both dates is calculated using `Period.between(startDate, endDate)`.
- The resulting period represents the difference in years, months, and days.
- The result is printed to the console using the default ISO-8601 period format.

### Example Output

```
P35Y9M8D
```

---

## Exercise 3

### Statement

Add or subtract days, months, or hours from a date using the Java Time API.

### Implementation

- The current date is obtained using `LocalDate.now()`.
- A new date is created by modifying the original date using `plusDays()`.
- The original date remains unchanged because `LocalDate` objects are immutable.
- The modified date is stored in a new variable.
- Both the current date and the modified date are printed to the console.

### Example Output

```
Current date: 2026-03-03
Modified date: 2026-04-07
```

---

## Exercise 4

### Statement

Format a date using `DateTimeFormatter` in different formats.

### Implementation

- A `LocalDateTime` instance is created to represent a specific date and time.
- Different `DateTimeFormatter` objects are created using `DateTimeFormatter.ofPattern()`.
- Each formatter applies a different pattern to demonstrate multiple date formats.
- The formatted results are printed to the console.

### Example Output

```
First format: 03-03-2026 12:49:52
Second format: 03-03-2026 52:49:12
```

---

## Exercise 5

### Statement

Create a function that determines whether a given date is before today.

### Implementation

- A utility class contains a static method named `isBeforeToday()`.
- The method receives a `LocalDate` as a parameter.
- The current date is obtained using `LocalDate.now()`.
- The received date is compared with the current date using `isBefore()`.
- The method returns a boolean value indicating whether the provided date is earlier than today.
- The result is displayed in `Main` with a descriptive message.

### Example Output

```
Is this date older than today? true
```

---

## Exercise 6

### Statement

Create an agenda that stores appointments using `LocalDateTime` and display only the upcoming ones.

### Implementation

- An `Appointment` class represents a single appointment with a title and a `LocalDateTime` value.
- An `Agenda` class manages a collection of appointments using an `ArrayList<Appointment>`.
- The agenda provides a method to add new appointments.
- A method iterates through all stored appointments and compares each one with the current date and time using `isAfter()`.
- Only future appointments are printed to the console.
- `Main` creates several appointments (past and future) to demonstrate the filtering behavior.

### Example Output

```
Upcoming appointments:
Gym - 2026-03-03T23:04:52
Study Java - 2026-03-04T20:04:52
```

---
