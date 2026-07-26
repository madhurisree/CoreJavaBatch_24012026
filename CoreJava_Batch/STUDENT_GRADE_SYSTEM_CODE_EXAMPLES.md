# Student Grade System - Code Examples & Snippets

## 🎯 Essential Code Patterns Used in Project

---

## Pattern 1: Input Validation with While Loop

### Problem
Get valid integer input from user, retry on invalid input.

### Solution
```java
// From StudentInputManager.java - getStudentId() method
public int getStudentId() {
    int studentId = -1;
    
    // Infinite loop until valid input
    while (true) {
        System.out.print("Enter Student ID (must be positive): ");
        
        // Check if input is integer
        if (scanner.hasNextInt()) {
            studentId = scanner.nextInt();
            
            // Validate range
            if (studentId > 0) {
                // Valid input, break out
                break;
            } else {
                System.out.println("Error: Student ID must be positive. Please try again.");
                continue; // Retry
            }
        } else {
            System.out.println("Error: Invalid input! Please enter a valid integer.");
            scanner.nextLine(); // Clear invalid input
            continue; // Retry
        }
    }
    
    scanner.nextLine(); // Clear newline from buffer
    return studentId;
}
```

### Key Points
- `while (true)` creates infinite loop
- `scanner.hasNextInt()` checks if next input is integer
- `break` exits loop when valid input received
- `continue` skips to next iteration for retry
- `scanner.nextLine()` clears leftover newline character

---

## Pattern 2: Nested If-Else for Complex Logic

### Problem
Calculate grade with multiple sub-categories based on percentage.

### Solution
```java
// From GradeCalculator.java - calculateGrade() method
public static String calculateGrade(double percentage) {
    String grade = "NA";
    
    // Outer if-else: Main grade categories
    if (percentage >= 90) {
        // Inner if-else: Sub-categories within A+
        if (percentage >= 95) {
            grade = "A+ (Excellent)";
        } else if (percentage >= 92) {
            grade = "A+ (Very Good)";
        } else {
            grade = "A+ (Good)";
        }
    } else if (percentage >= 80) {
        // Inner if-else: Sub-categories within A
        if (percentage >= 85) {
            grade = "A (Good)";
        } else {
            grade = "A (Average Good)";
        }
    } else if (percentage >= 70) {
        grade = "B+ (Satisfactory)";
    } else if (percentage >= 60) {
        grade = "B (Passing)";
    } else if (percentage >= 40) {
        grade = "D (Poor)";
    } else {
        grade = "F (Fail)";
    }
    
    return grade;
}
```

### Key Points
- Outer `if-else if` for main categories
- Inner `if-else if` for sub-categories
- Each level adds more specificity
- Proper indentation improves readability

---

## Pattern 3: For Loop with Early Exit (Break)

### Problem
Search for specific student in array, exit loop when found.

### Solution
```java
// From StudentRepository.java - findStudentById() method
public Student findStudentById(int studentId) {
    // Loop through all students
    for (int i = 0; i < studentCount; i++) {
        // Check if this is the student we're looking for
        if (students[i].getStudentId() == studentId) {
            return students[i]; // Break implicitly when returning
        }
    }
    
    // If we reach here, student not found
    System.out.println("Error: Student with ID " + studentId + " not found.");
    return null;
}
```

### Key Points
- Loop condition: `i < studentCount` (controls iterations)
- Early exit: When condition met, return immediately
- Implicit break when returning from method
- Avoid unnecessary iterations after finding target

---

## Pattern 4: For Loop with Continue (Skip Records)

### Problem
Display only passed students, skip failed students in the loop.

### Solution
```java
// From StudentRepository.java - displayPassedStudents() method
public void displayPassedStudents() {
    if (studentCount == 0) {
        System.out.println("No students found in the system.");
        return;
    }
    
    System.out.println("\n" + "=".repeat(60));
    System.out.println("DISPLAYING PASSED STUDENTS");
    System.out.println("=".repeat(60));
    
    int passedCount = 0;
    
    // Loop through all students
    for (int i = 0; i < studentCount; i++) {
        Student student = students[i];
        double percentage = student.getPercentage();
        
        // Skip failed students
        if (percentage < 40) {
            continue; // Jump to next iteration
        }
        
        // Only passed students reach here
        passedCount++;
        System.out.println("Student ID: " + student.getStudentId() + 
                         ", Name: " + student.getStudentName() + 
                         ", Percentage: " + String.format("%.2f", percentage) + 
                         "%, Grade: " + student.getGrade());
    }
    
    if (passedCount == 0) {
        System.out.println("No students have passed yet.");
    }
    
    System.out.println("=".repeat(60) + "\n");
}
```

### Key Points
- `continue` skips rest of loop body
- Next iteration of loop starts immediately
- Used for filtering/skipping records
- Still counts as iteration (loop variable increments)

---

## Pattern 5: For Loop with Calculation

### Problem
Calculate average percentage for all students.

### Solution
```java
// From StudentRepository.java - getAveragePercentage() method
public double getAveragePercentage() {
    if (studentCount == 0) {
        return 0;
    }
    
    double totalPercentage = 0;
    
    // Loop through all students and sum percentages
    for (int i = 0; i < studentCount; i++) {
        totalPercentage += students[i].getPercentage();
    }
    
    // Return average
    return totalPercentage / studentCount;
}
```

### Key Points
- Initialize accumulator variable before loop
- Update accumulator in each iteration
- Calculate final result after loop
- Handle edge case (empty array)

---

## Pattern 6: If-Else for Duplicate Checking

### Problem
Check if student ID already exists before adding new student.

### Solution
```java
// From StudentRepository.java - addStudent() method
public boolean addStudent(Student student) {
    if (student == null) {
        System.out.println("Error: Student object cannot be null.");
        return false;
    }
    
    if (studentCount >= MAX_STUDENTS) {
        System.out.println("Error: Maximum student limit reached.");
        return false;
    }
    
    // Check for duplicate student ID
    for (int i = 0; i < studentCount; i++) {
        if (students[i].getStudentId() == student.getStudentId()) {
            System.out.println("Error: Student with ID " + 
                             student.getStudentId() + " already exists.");
            return false;
        }
    }
    
    // All checks passed, add student
    students[studentCount] = student;
    studentCount++;
    System.out.println("Student added successfully!");
    return true;
}
```

### Key Points
- Check each condition separately
- Return `false` immediately if validation fails
- Use meaningful error messages
- Return `true` only if all checks pass

---

## Pattern 7: Complex Conditional Logic

### Problem
Display remarks based on multiple conditions.

### Solution
```java
// From GradeCalculator.java - getGradeRemarks() method
public static String getGradeRemarks(double percentage) {
    String remarks = "";
    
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
    } else if (percentage >= 60) {
        if (percentage >= 70) {
            remarks = "Satisfactory! Focus on weak areas.";
        } else {
            remarks = "Average! You need to study harder.";
        }
    } else if (percentage >= 40) {
        if (percentage >= 50) {
            remarks = "Just passed! Serious effort needed for better grades.";
        } else {
            remarks = "Barely passed! Urgent improvement required.";
        }
    } else {
        remarks = "Failed! Please consult your teachers and work on improvement plan.";
    }
    
    return remarks;
}
```

### Key Points
- Build complex decision trees step by step
- Each branch handles one scenario
- Ensure all branches are covered
- Default case handles unexpected inputs

---

## Pattern 8: Main Application Loop with Menu

### Problem
Display menu repeatedly until user chooses to exit.

### Solution
```java
// From StudentGradeSystemService.java - runApplication() method
public void runApplication() {
    System.out.println("\n" + "=".repeat(60));
    System.out.println("WELCOME TO STUDENT GRADE MANAGEMENT SYSTEM");
    System.out.println("=".repeat(60));
    
    boolean running = true;
    
    // Main loop - continues until user exits
    while (running) {
        displayMainMenu();
        int choice = inputManager.getMenuChoice();
        
        // If-else if for menu handling
        if (choice == 1) {
            addNewStudent();
        } else if (choice == 2) {
            addMarksForStudent();
        } else if (choice == 3) {
            viewStudentInfo();
        } else if (choice == 4) {
            viewAllStudents();
        } else if (choice == 5) {
            viewClassStatistics();
        } else if (choice == 6) {
            // Break from main loop
            running = false;
            System.out.println("\nThank you for using Student Grade Management System!");
            System.out.println("=".repeat(60));
            break; // Explicit break statement
        } else {
            System.out.println("Invalid choice! Please enter a number between 1 and 6.");
            continue; // Continue to next iteration
        }
    }
    
    // Close resources
    inputManager.closeScanner();
}
```

### Key Points
- `while (running)` creates main loop
- `displayMainMenu()` shows options repeatedly
- `if-else if` handles each menu option
- `running = false` and `break` exit loop
- `continue` skips invalid input handling
- Resource cleanup after loop exits

---

## Pattern 9: Validation Before Processing

### Problem
Ensure marks are valid before updating student records.

### Solution
```java
// From StudentRepository.java - updateStudentMarks() method
public boolean updateStudentMarks(int studentId, double mathsMarks, 
                                  double scienceMarks, double englishMarks) {
    // Find student first
    Student student = findStudentById(studentId);
    
    if (student == null) {
        return false;
    }
    
    // Validate all marks
    if (mathsMarks < 0 || mathsMarks > 100) {
        System.out.println("Error: Invalid Maths marks.");
        return false;
    } else if (scienceMarks < 0 || scienceMarks > 100) {
        System.out.println("Error: Invalid Science marks.");
        return false;
    } else if (englishMarks < 0 || englishMarks > 100) {
        System.out.println("Error: Invalid English marks.");
        return false;
    }
    
    // All validations passed, proceed with update
    student.setMathsMarks(mathsMarks);
    student.setScienceMarks(scienceMarks);
    student.setEnglishMarks(englishMarks);
    student.calculateTotalAndPercentage();
    
    System.out.println("Student marks updated successfully!");
    return true;
}
```

### Key Points
- Validate input before processing
- Return early on validation failure
- Each condition has specific error message
- Update only after all validations pass

---

## Pattern 10: String Validation and Trimming

### Problem
Get user confirmation with case-insensitive comparison.

### Solution
```java
// From StudentInputManager.java - getConfirmation() method
public boolean getConfirmation(String message) {
    String response = "";
    
    while (true) {
        System.out.print(message + " (Yes/No): ");
        // Read input and clean it
        response = scanner.nextLine().trim().toLowerCase();
        
        if (response.equals("yes") || response.equals("y")) {
            return true;
        } else if (response.equals("no") || response.equals("n")) {
            return false;
        } else {
            System.out.println("Error: Please enter 'Yes' or 'No'.");
            continue; // Retry
        }
    }
}
```

### Key Points
- `.trim()` removes leading/trailing spaces
- `.toLowerCase()` makes comparison case-insensitive
- `.equals()` for string comparison (not `==`)
- Input validation in loop with continue

---

## 📊 Control Flow Comparison

### If vs If-Else vs Nested If

```java
// Simple If (One action)
if (percentage >= 40) {
    System.out.println("PASSED");
}

// If-Else (Two paths)
if (percentage >= 40) {
    System.out.println("PASSED");
} else {
    System.out.println("FAILED");
}

// If-Else If (Multiple paths)
if (percentage >= 90) {
    grade = "A+";
} else if (percentage >= 80) {
    grade = "A";
} else if (percentage >= 70) {
    grade = "B+";
} else {
    grade = "F";
}

// Nested If (Complex conditions)
if (percentage >= 90) {
    if (income <= 500000) {
        scholarship = "ELIGIBLE";
    } else {
        scholarship = "NOT ELIGIBLE";
    }
}
```

---

## 🔄 Loop Comparison

### For Loop (Fixed Iterations)
```java
for (int i = 0; i < studentCount; i++) {
    // Process student[i]
}
```

### While Loop (Conditional Iterations)
```java
while (userWantsToAdd) {
    // Add another student
}
```

### For Loop with Break
```java
for (int i = 0; i < studentCount; i++) {
    if (students[i].getId() == targetId) {
        return students[i]; // Exit early
    }
}
```

### For Loop with Continue
```java
for (int i = 0; i < studentCount; i++) {
    if (students[i].getPercentage() < 40) {
        continue; // Skip to next iteration
    }
    // Process only passed students
}
```

---

## 💾 Common Scanner Patterns

### Reading Integer
```java
if (scanner.hasNextInt()) {
    int value = scanner.nextInt();
    scanner.nextLine(); // Clear newline
} else {
    scanner.nextLine(); // Clear invalid input
}
```

### Reading Double
```java
if (scanner.hasNextDouble()) {
    double value = scanner.nextDouble();
    scanner.nextLine(); // Clear newline
} else {
    scanner.nextLine(); // Clear invalid input
}
```

### Reading Line
```java
String line = scanner.nextLine();
String trimmed = line.trim();
String lower = trimmed.toLowerCase();
```

### Reading Word
```java
String word = scanner.next();  // Single word
scanner.nextLine();             // Clear the rest of line
```

---

## 🎓 Best Practices Summary

1. **Always validate input** before using it
2. **Clear input buffer** after `nextInt()` or `nextDouble()`
3. **Use meaningful names** for variables
4. **Add comments** for complex logic
5. **Check for null** before using objects
6. **Return early** on validation failure
7. **Use loops wisely** - for fixed iterations, while for conditional
8. **Use break** to exit early from loops
9. **Use continue** to skip to next iteration
10. **Close resources** when done

---

## 📚 Complete Example: Add Marks Workflow

```java
public void addMarksForStudent() {
    System.out.println("\n=== ADD MARKS FOR STUDENT ===");
    
    // Get student ID with validation
    System.out.print("Enter Student ID: ");
    int studentId = inputManager.getMenuChoice();
    
    // Find student
    Student student = repository.findStudentById(studentId);
    
    // Check if found
    if (student == null) {
        System.out.println("Student not found!");
        return;
    }
    
    // Check if marks already exist
    if (student.getTotalMarks() > 0) {
        if (inputManager.getConfirmation("Marks already exist. Update?")) {
            // Proceed with update
        } else {
            System.out.println("Operation cancelled.");
            return;
        }
    }
    
    // Get marks for all subjects with validation
    System.out.println("\nEnter marks for all subjects:");
    double mathsMarks = inputManager.getMarksForSubject("Maths");     // Validates 0-100
    double scienceMarks = inputManager.getMarksForSubject("Science"); // Validates 0-100
    double englishMarks = inputManager.getMarksForSubject("English"); // Validates 0-100
    
    // Update marks in repository
    if (repository.updateStudentMarks(studentId, mathsMarks, scienceMarks, englishMarks)) {
        // Get updated student info
        student = repository.findStudentById(studentId);
        
        if (student != null) {
            double percentage = student.getPercentage();
            String grade = GradeCalculator.calculateGrade(percentage);
            String remarks = GradeCalculator.getGradeRemarks(percentage);
            
            // Display results using if-else
            System.out.println("\n--- GRADE INFORMATION ---");
            System.out.println("Percentage: " + String.format("%.2f", percentage) + "%");
            System.out.println("Grade: " + grade);
            System.out.println("Remarks: " + remarks);
            System.out.println("------------------------\n");
        }
    }
}
```

---

**Now you understand all the code patterns used in the Student Grade System!** 🎉

