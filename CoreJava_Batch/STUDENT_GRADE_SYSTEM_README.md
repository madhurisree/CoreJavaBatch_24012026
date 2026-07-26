# Student Grade Management System

## Project Overview
A production-grade Student Grade Management System built using Core Java (pre-Java 8 features). This comprehensive project demonstrates essential Java concepts including control structures, input validation, object-oriented design, and data management.

## Technology Stack
- **Language**: Java (Core Java, pre-Java 8 features)
- **JDK Version**: JDK 7 or above
- **Concepts Used**: 
  - If-Else statements
  - Nested If-Else statements
  - For loops
  - While loops
  - Break and Continue statements
  - Scanner for user input
  - Object-oriented programming
  - Arrays for data storage

## Project Package
**Location**: `com.example.studentgradesystem`

## Class Architecture

### 1. Student.java
**Purpose**: Model class representing a student entity

**Features**:
- Student identification (ID, Name)
- Subject marks (Maths, Science, English)
- Calculated fields (Total marks, Percentage, Grade)
- Validation methods
- Display methods

**Key Concepts Demonstrated**:
- If-Else validation in setter methods
- Object encapsulation

---

### 2. GradeCalculator.java
**Purpose**: Service class for grade calculation and analysis

**Key Methods**:
- `calculateGrade(double percentage)` - Calculate grade using nested if-else
  - A+ for 90%+
  - A for 80-89%
  - B+ for 70-79%
  - B for 60-69%
  - C for 50-59%
  - D for 40-49%
  - F for below 40%

- `hasPassedExamination(double percentage)` - Check pass/fail status
- `getGradeRemarks(double percentage)` - Get detailed remarks
- `checkScholarshipEligibility(double percentage, double familyIncome)` - Check scholarship eligibility

**Key Concepts Demonstrated**:
- Nested if-else statements
- Multiple conditional branches
- Logical operators

---

### 3. StudentInputManager.java
**Purpose**: Handle all user input with validation

**Key Methods**:
- `getStudentId()` - Validate positive integer input
- `getStudentName()` - Validate alphabetic string input
- `getMarksForSubject(String subjectName)` - Validate marks (0-100)
- `getFamilyIncome()` - Validate income input
- `getMenuChoice()` - Validate menu selection
- `getConfirmation(String message)` - Get Yes/No confirmation
- `isValidName(String name)` - Validate name format

**Key Concepts Demonstrated**:
- Scanner class for input
- While loops for input validation (with break when valid)
- If-Else for validation
- Continue statement to retry on invalid input
- Break statement to exit loop when valid

---

### 4. StudentRepository.java
**Purpose**: Manage student data storage and retrieval

**Key Methods**:
- `addStudent(Student student)` - Add new student with duplicate check
- `findStudentById(int studentId)` - Search student using for loop with break
- `updateStudentMarks(...)` - Update marks with validation
- `displayAllStudents()` - Display all students using for loop with continue
- `displayPassedStudents()` - Show passed students (loop with continue)
- `displayFailedStudents()` - Show failed students (loop with continue)
- `getAveragePercentage()` - Calculate class average
- `getTopperStudent()` - Find topper using nested if

**Key Concepts Demonstrated**:
- For loops for iteration
- Break statement to exit loop when found
- Continue statement to skip records
- Nested if statements in loops
- Array-based data storage
- If-Else validation

---

### 5. StudentGradeSystemService.java
**Purpose**: Main service layer handling business logic

**Key Methods**:
- `addNewStudent()` - Add new student to system
- `addMarksForStudent()` - Add/update marks for student
- `viewStudentInfo()` - Display individual student details
- `viewAllStudents()` - Show all students
- `viewPassedStudents()` - Show passed students
- `viewFailedStudents()` - Show failed students
- `viewClassStatistics()` - Display class-wide statistics
- `runApplication()` - Main application loop with break statement

**Key Concepts Demonstrated**:
- While loop with break for main menu loop
- If-Else for menu selection (instead of switch)
- Nested if-else for conditional logic
- Continue statement for loop control
- Integration of multiple services

---

### 6. Main.java
**Purpose**: Application entry point

**Functionality**:
- Initializes StudentGradeSystemService
- Starts the application

---

## Features

### 1. Student Management
- Add new students with unique ID validation
- Update student information
- View individual student details
- View all students in the system

### 2. Grade Calculation
- Automatic grade calculation based on percentage
- Nested grade categories (A+, A, B+, B, C, D, F)
- Detailed remarks for each grade level

### 3. Performance Analysis
- Calculate class average percentage
- Identify topper student
- Classify students as passed/failed
- Performance-based remarks

### 4. Scholarship Eligibility
- Merit-based scholarship (90%+)
- Income-based scholarship
- Combined merit and income criteria

### 5. Data Validation
- Student ID validation (positive integer)
- Name validation (alphabets and spaces only)
- Marks validation (0-100 range)
- Income validation (non-negative)
- Duplicate student ID prevention

### 6. Input Management
- Scanner-based user input
- Comprehensive input validation
- Retry mechanism for invalid input
- Clear error messages

---

## Control Flow Concepts Used

### 1. If-Else Statements
- Input validation
- Grade classification
- Pass/Fail determination
- Permission checks

### 2. Nested If-Else
- Grade calculation with multiple sub-conditions
- Scholarship eligibility evaluation
- Complex business logic

### 3. For Loops
- Iterating through student array
- Finding students by ID
- Displaying student records
- Calculating statistics

### 4. While Loops
- Input validation loops
- Main menu loop
- Retry mechanisms

### 5. Break Statement
- Exit loops when search condition found
- Exit main application loop on exit option
- Implicit break in return statements

### 6. Continue Statement
- Skip failed students in passed list view
- Skip passed students in failed list view
- Skip processing on invalid input and retry

---

## Sample Usage Flow

### Adding a Student
1. Select option 1 from menu
2. Enter Student ID (e.g., 101)
3. Enter Student Name (e.g., John Doe)
4. Student is added to system

### Adding Marks
1. Select option 2 from menu
2. Enter Student ID
3. Enter marks for Maths (0-100)
4. Enter marks for Science (0-100)
5. Enter marks for English (0-100)
6. System calculates:
   - Total marks
   - Percentage
   - Grade
   - Scholarship eligibility
   - Remarks

### Viewing Statistics
1. Select option 5 from menu
2. System displays:
   - Total students
   - Average percentage
   - Topper student details
   - Class performance analysis

---

## Production-Grade Features

1. **Comprehensive Validation**: All inputs are validated before processing
2. **Error Handling**: Meaningful error messages guide users
3. **Encapsulation**: Data is protected through access modifiers
4. **Modularity**: Clear separation of concerns across classes
5. **Extensibility**: Easy to add new features or modify existing ones
6. **User-Friendly Interface**: Clear menu-driven interface
7. **Data Persistence**: Array-based storage (can be extended to database)
8. **Business Logic**: Sophisticated grade calculation and analysis

---

## How to Run

### Compilation
```bash
javac -d bin src/com/example/studentgradesystem/*.java
```

### Execution
```bash
java -cp bin com.example.studentgradesystem.Main
```

### From IDE (JetBrains IntelliJ)
1. Open the project in IntelliJ
2. Right-click on Main.java
3. Select "Run 'Main.main()'"

---

## Code Quality Standards

- ✅ Clear class hierarchy and responsibilities
- ✅ Comprehensive JavaDoc comments
- ✅ Meaningful variable and method names
- ✅ Proper exception handling
- ✅ Input validation at every step
- ✅ Clear separation of concerns
- ✅ Production-ready error messages
- ✅ Extensible design patterns

---

## Future Enhancements

1. Database integration for persistent storage
2. File I/O for backup and restore
3. Report generation (PDF/Excel)
4. Email notifications for results
5. Multiple subject support
6. Attendance tracking
7. User authentication
8. Role-based access control

---

## Learning Outcomes

After studying this project, you will understand:

- Core Java control structures (if-else, loops)
- Scanner class for input handling
- Break and continue statements usage
- Object-oriented programming principles
- Array-based data management
- Input validation techniques
- Business logic implementation
- Production-grade code organization

---

## Author
Varshini's Core Java Learning Series

## Date
January 24, 2026

## Version
1.0 - Production Release

