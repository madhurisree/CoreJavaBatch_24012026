# Student Grade System - Core Java Concepts Tutorial

## 📚 Introduction
This tutorial explains how the Student Grade Management System demonstrates fundamental Core Java concepts before Java 8 features.

---

## 1. IF-ELSE STATEMENTS

### Purpose
Used to execute different code based on different conditions.

### Examples in Project

#### Example 1: Input Validation (StudentInputManager.java)
```java
if (studentId > 0) {
    // Valid input, break the loop
    break;
} else {
    System.out.println("Error: Student ID must be positive. Please try again.");
    continue;
}
```

#### Example 2: Grade Assignment (GradeCalculator.java)
```java
if (percentage >= 90) {
    grade = "A+";
} else if (percentage >= 80) {
    grade = "A";
} else if (percentage >= 70) {
    grade = "B+";
} else {
    grade = "F (Fail)";
}
```

#### Example 3: Scholarship Eligibility (GradeCalculator.java)
```java
if (percentage >= 90) {
    eligibility = "ELIGIBLE: Merit + Income based scholarship";
} else if (percentage >= 75) {
    eligibility = "ELIGIBLE: Income based scholarship";
} else {
    eligibility = "NOT ELIGIBLE: Grade criteria not met";
}
```

### Key Points
- Use `if` to execute code if condition is TRUE
- Use `else if` to test multiple conditions
- Use `else` as fallback when all conditions fail
- Combine with logical operators (`&&`, `||`, `!`)

---

## 2. NESTED IF-ELSE STATEMENTS

### Purpose
Use if-else statements inside other if-else statements for complex decision making.

### Examples in Project

#### Example 1: Grade with Sub-categories (GradeCalculator.java)
```java
if (percentage >= 90) {
    grade = "A+";
    if (percentage >= 95) {
        grade = "A+ (Excellent)";
    } else if (percentage >= 92) {
        grade = "A+ (Very Good)";
    } else {
        grade = "A+ (Good)";
    }
} else if (percentage >= 80) {
    grade = "A";
    if (percentage >= 85) {
        grade = "A (Good)";
    } else {
        grade = "A (Average Good)";
    }
}
```

#### Example 2: Complex Remarks (GradeCalculator.java)
```java
if (percentage >= 90) {
    if (percentage >= 95) {
        remarks = "Outstanding performance! You are a top achiever.";
    } else {
        remarks = "Excellent performance! Keep up the good work.";
    }
} else if (percentage >= 75) {
    if (percentage >= 85) {
        remarks = "Very good! You are doing well in your studies.";
    } else {
        remarks = "Good! You need some improvement in few areas.";
    }
}
```

#### Example 3: Data Update Validation (StudentGradeSystemService.java)
```java
if (student != null) {
    if (student.getTotalMarks() > 0) {
        if (inputManager.getConfirmation("Marks already exist. Update?")) {
            // Proceed with update
        } else {
            System.out.println("Operation cancelled.");
            return;
        }
    }
}
```

### Key Points
- Nesting allows handling of complex scenarios
- Each level makes a binary (true/false) decision
- Proper indentation improves readability
- Use parentheses for clarity

---

## 3. FOR LOOPS

### Purpose
Used to repeat a block of code a specific number of times, typically for iterating through arrays.

### Syntax
```java
for (int i = 0; i < array.length; i++) {
    // code to execute
}
```

### Examples in Project

#### Example 1: Duplicate Check (StudentRepository.java)
```java
for (int i = 0; i < studentCount; i++) {
    if (students[i].getStudentId() == student.getStudentId()) {
        System.out.println("Error: Student with ID " + student.getStudentId() + " already exists.");
        return false;
    }
}
```

#### Example 2: Find Student by ID (StudentRepository.java)
```java
for (int i = 0; i < studentCount; i++) {
    if (students[i].getStudentId() == studentId) {
        return students[i]; // Break implicitly when returning
    }
}
```

#### Example 3: Display All Students (StudentRepository.java)
```java
for (int i = 0; i < studentCount; i++) {
    Student student = students[i];
    
    if (student.getTotalMarks() == 0) {
        System.out.println("Student ID: " + student.getStudentId() + 
                         " - Name: " + student.getStudentName() + 
                         " (Marks not yet entered)");
        continue; // Skip to next student
    }
    
    student.displayStudentInfo();
}
```

#### Example 4: Calculate Average (StudentRepository.java)
```java
double totalPercentage = 0;

for (int i = 0; i < studentCount; i++) {
    totalPercentage += students[i].getPercentage();
}

return totalPercentage / studentCount;
```

### Key Points
- Three parts: initialization, condition, increment
- Initialization: `int i = 0` - runs once before loop starts
- Condition: `i < array.length` - checked before each iteration
- Increment: `i++` - executed after each iteration
- Can use `break` to exit loop early
- Can use `continue` to skip to next iteration

---

## 4. WHILE LOOPS

### Purpose
Repeat code while a condition is TRUE.

### Syntax
```java
while (condition) {
    // code to execute
}
```

### Examples in Project

#### Example 1: Input Validation Loop (StudentInputManager.java)
```java
while (true) {
    System.out.print("Enter Student ID (must be positive): ");
    
    if (scanner.hasNextInt()) {
        studentId = scanner.nextInt();
        
        if (studentId > 0) {
            break; // Exit loop when valid
        } else {
            System.out.println("Error: Student ID must be positive. Please try again.");
            continue; // Continue to next iteration
        }
    } else {
        System.out.println("Error: Invalid input! Please enter a valid integer.");
        scanner.nextLine(); // Clear invalid input
        continue; // Retry
    }
}
```

#### Example 2: Marks Input Loop (StudentInputManager.java)
```java
while (true) {
    System.out.print("Enter marks for " + subjectName + " (0-100): ");
    
    if (scanner.hasNextDouble()) {
        marks = scanner.nextDouble();
        
        if (marks >= 0 && marks <= 100) {
            break; // Valid input, exit loop
        } else {
            System.out.println("Error: Marks must be between 0 and 100. Please try again.");
            continue;
        }
    } else {
        System.out.println("Error: Invalid input! Please enter a valid decimal number.");
        scanner.nextLine(); // Clear invalid input
        continue;
    }
}
```

#### Example 3: Main Application Loop (StudentGradeSystemService.java)
```java
boolean running = true;

while (running) {
    displayMainMenu();
    int choice = inputManager.getMenuChoice();
    
    if (choice == 1) {
        addNewStudent();
    } else if (choice == 2) {
        addMarksForStudent();
    } else if (choice == 6) {
        running = false;
        System.out.println("Thank you for using Student Grade Management System!");
        break; // Exit main loop
    } else {
        System.out.println("Invalid choice! Please enter a number between 1 and 6.");
        continue; // Continue to next iteration
    }
}
```

### Key Points
- `while (true)` creates infinite loop - must use `break` to exit
- Condition is checked before each iteration
- If condition is FALSE, loop never executes
- Useful for input validation with retry logic
- Don't forget to update condition to avoid infinite loops

---

## 5. BREAK STATEMENT

### Purpose
Exit/terminate a loop prematurely.

### Syntax
```java
break; // Exit the loop
```

### Examples in Project

#### Example 1: Exit Loop When Valid Input Received
```java
while (true) {
    if (scanner.hasNextInt()) {
        studentId = scanner.nextInt();
        if (studentId > 0) {
            break; // Exit loop - valid input received
        }
    }
}
```

#### Example 2: Exit Loop When Found
```java
for (int i = 0; i < studentCount; i++) {
    if (students[i].getStudentId() == studentId) {
        return students[i]; // Break implicitly
    }
}
```

#### Example 3: Exit Main Application Loop
```java
while (running) {
    // ... menu logic ...
    
    if (choice == 6) {
        running = false;
        System.out.println("Thank you for using Student Grade Management System!");
        break; // Exit main loop
    }
}
```

### Key Points
- `break` exits the **immediate/current** loop only
- If loops are nested, breaks out of innermost loop
- Can be used in `while`, `do-while`, `for` loops
- Also used in `switch` statements

---

## 6. CONTINUE STATEMENT

### Purpose
Skip the current iteration of a loop and go to the next iteration.

### Syntax
```java
continue; // Skip to next iteration
```

### Examples in Project

#### Example 1: Skip Failed Students (StudentRepository.java)
```java
for (int i = 0; i < studentCount; i++) {
    Student student = students[i];
    double percentage = student.getPercentage();
    
    if (percentage < 40) {
        continue; // Skip failed students, go to next iteration
    }
    
    // Only passed students reach here
    System.out.println("Student ID: " + student.getStudentId() + 
                     ", Name: " + student.getStudentName() + 
                     ", Percentage: " + percentage);
}
```

#### Example 2: Skip Empty Records (StudentRepository.java)
```java
for (int i = 0; i < studentCount; i++) {
    Student student = students[i];
    
    if (student.getTotalMarks() == 0) {
        System.out.println("Student ID: " + student.getStudentId() + 
                         " (Marks not yet entered)");
        continue; // Skip detailed display for this student
    }
    
    // Detailed display for students with marks
    student.displayStudentInfo();
}
```

#### Example 3: Skip Passed Students (StudentRepository.java)
```java
for (int i = 0; i < studentCount; i++) {
    Student student = students[i];
    double percentage = student.getPercentage();
    
    if (percentage >= 40) {
        continue; // Skip passed students, only show failed
    }
    
    // Only failed students reach here
    System.out.println("Student ID: " + student.getStudentId() + 
                     ", Name: " + student.getStudentName());
}
```

#### Example 4: Input Validation Retry (StudentInputManager.java)
```java
while (true) {
    if (response.equals("yes") || response.equals("y")) {
        return true;
    } else if (response.equals("no") || response.equals("n")) {
        return false;
    } else {
        System.out.println("Error: Please enter 'Yes' or 'No'.");
        continue; // Retry input
    }
}
```

### Key Points
- `continue` skips remaining code in **current iteration**
- Execution jumps to the next iteration
- Useful for filtering/skipping records
- Often paired with `if` condition to check skip criteria
- In nested loops, affects only immediate loop

---

## 7. SCANNER CLASS

### Purpose
Read user input from console.

### Initialization
```java
import java.util.Scanner;
Scanner scanner = new Scanner(System.in);
```

### Useful Methods

#### Reading Different Data Types
```java
int intValue = scanner.nextInt();           // Read integer
double doubleValue = scanner.nextDouble();   // Read decimal number
String stringValue = scanner.nextLine();     // Read entire line as string
String word = scanner.next();                // Read single word

// Check if next input is of specific type
if (scanner.hasNextInt()) {
    int value = scanner.nextInt();
}
```

### Examples in Project

#### Example 1: Reading Student ID (StudentInputManager.java)
```java
if (scanner.hasNextInt()) {
    studentId = scanner.nextInt();
    if (studentId > 0) {
        break;
    }
} else {
    System.out.println("Error: Invalid input!");
    scanner.nextLine(); // Clear invalid input buffer
    continue;
}
```

#### Example 2: Reading Marks (StudentInputManager.java)
```java
if (scanner.hasNextDouble()) {
    marks = scanner.nextDouble();
    if (marks >= 0 && marks <= 100) {
        break;
    }
} else {
    System.out.println("Error: Invalid input!");
    scanner.nextLine(); // Clear buffer
    continue;
}
```

#### Example 3: Reading Confirmation (StudentInputManager.java)
```java
response = scanner.nextLine().trim().toLowerCase();

if (response.equals("yes") || response.equals("y")) {
    return true;
}
```

### Key Points
- Always check with `hasNext*()` methods before reading
- Use `scanner.nextLine()` after `nextInt()` or `nextDouble()` to clear newline
- `.trim()` removes leading/trailing spaces
- `.toLowerCase()` converts to lowercase for case-insensitive comparison
- Always close scanner when done: `scanner.close()`

---

## 8. COMBINING CONCEPTS

### Real-World Example: Adding Marks Flow

```java
// While loop for input validation
while (true) {
    System.out.print("Enter marks for Maths (0-100): ");
    
    // If-else for type checking
    if (scanner.hasNextDouble()) {
        double marks = scanner.nextDouble();
        
        // If-else for range validation
        if (marks >= 0 && marks <= 100) {
            // Nested if for additional logic
            if (marks >= 90) {
                System.out.println("Excellent marks!");
            } else if (marks >= 70) {
                System.out.println("Good marks!");
            } else if (marks >= 40) {
                System.out.println("Pass with improvement scope");
            } else {
                System.out.println("Need to study harder");
            }
            break; // Exit loop - valid input received
        } else {
            System.out.println("Error: Marks must be 0-100");
            continue; // Retry
        }
    } else {
        System.out.println("Error: Invalid input!");
        scanner.nextLine(); // Clear buffer
        continue; // Retry
    }
}
```

### Real-World Example: Displaying Filtered Students

```java
// For loop through all students
for (int i = 0; i < studentCount; i++) {
    Student student = students[i];
    double percentage = student.getPercentage();
    
    // If-else to check pass/fail status
    if (percentage >= 40) {
        continue; // Skip failed students - continue to next iteration
    }
    
    // Nested if for additional filtering
    if (student.getTotalMarks() > 0) {
        System.out.println("Student: " + student.getStudentName());
        System.out.println("Percentage: " + percentage);
    } else {
        continue; // Skip if no marks entered
    }
}
```

---

## 9. PRODUCTION-GRADE BEST PRACTICES

### 1. Always Validate Input
```java
if (scanner.hasNextInt()) {
    int value = scanner.nextInt();
    if (value > 0) {
        // Process
    } else {
        // Show error
    }
} else {
    // Invalid type
}
```

### 2. Clear Input Buffer After nextInt/nextDouble
```java
scanner.nextLine(); // Clear the newline character
```

### 3. Provide Clear Error Messages
```java
System.out.println("Error: Marks must be between 0 and 100. Please try again.");
```

### 4. Use Meaningful Variable Names
```java
// Good
double mathsMarks = 95.5;

// Bad
double m = 95.5;
```

### 5. Separate Concerns
- `Student.java` - Data model
- `GradeCalculator.java` - Business logic
- `StudentInputManager.java` - User interaction
- `StudentRepository.java` - Data storage
- `StudentGradeSystemService.java` - Orchestration

### 6. Proper Exception Handling
```java
try {
    // Code that might fail
} catch (Exception e) {
    System.out.println("Error: " + e.getMessage());
}
```

---

## 10. COMMON MISTAKES TO AVOID

### Mistake 1: Infinite Loop Without Break
```java
// BAD - Will run forever
while (true) {
    System.out.println("Enter value: ");
    // No break statement!
}

// GOOD
while (true) {
    if (valid) {
        break;
    }
}
```

### Mistake 2: Forgetting to Clear Input Buffer
```java
// BAD
int value = scanner.nextInt();
String name = scanner.nextLine(); // Will read empty line

// GOOD
int value = scanner.nextInt();
scanner.nextLine(); // Clear newline
String name = scanner.nextLine();
```

### Mistake 3: Not Checking Input Type
```java
// BAD
int value = scanner.nextInt(); // Crashes if user enters text

// GOOD
if (scanner.hasNextInt()) {
    int value = scanner.nextInt();
}
```

### Mistake 4: Using break/continue Outside Loops
```java
// BAD
if (condition) {
    break; // Error - break used outside loop
}

// GOOD
while (true) {
    if (condition) {
        break; // Correct - inside loop
    }
}
```

### Mistake 5: Forgetting Closing Brace
```java
// BAD
if (condition) {
    System.out.println("true");
// Missing closing brace

// GOOD
if (condition) {
    System.out.println("true");
}
```

---

## Summary

| Concept | Use | Example |
|---------|-----|---------|
| If-Else | Conditional execution | Grade assignment |
| Nested If | Complex conditions | Grade sub-categories |
| For Loop | Fixed iterations | Iterate through array |
| While Loop | Conditional iterations | Input validation |
| Break | Exit loop | Found item or valid input |
| Continue | Skip iteration | Skip failed students |
| Scanner | Read user input | Get marks from user |

---

## Recommended Learning Path

1. Study `Student.java` - Understand data model
2. Study `GradeCalculator.java` - Master nested if-else
3. Study `StudentInputManager.java` - Learn Scanner and while loops
4. Study `StudentRepository.java` - Understand for loops and break/continue
5. Study `StudentGradeSystemService.java` - See how everything works together
6. Run `Main.java` - Try the application

Happy Learning! 🎓

