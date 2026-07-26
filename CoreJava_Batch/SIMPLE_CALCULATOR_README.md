# Simple Calculator System - Core Java Project

## Project Overview
This is a **comprehensive Core Java mini project** that demonstrates essential Java concepts through a menu-driven calculator application. It's designed for beginners to understand fundamental programming concepts with practical examples.

---

## 📦 Package Structure

```
com.example.simplecalculator/
├── model/
│   └── CalculatorData.java         (Data model - represents calculator state)
├── service/
│   └── CalculatorService.java      (Business logic - calculator operations)
├── util/
│   ├── InputUtil.java              (Helper class - user input handling)
│   └── ValidationUtil.java         (Helper class - input validation)
└── main/
    └── CalculatorApp.java          (Application entry point)
```

---

## 🎯 Java Concepts Demonstrated

### 1. **Variables and Data Types**
   - **int** → Used for menu choices
   - **double** → Used for numeric calculations
   - **float** → Used in CalculatorData
   - **String** → Used for operation names
   - **boolean** → Used for validation and loop control
   - **char** → Used in type casting demo

   **Location:** `CalculatorData.java`, `CalculatorApp.java`, `CalculatorService.java`

### 2. **Operators**

#### Arithmetic Operators
   - Addition (+), Subtraction (-), Multiplication (*), Division (/)
   - **Location:** `CalculatorService.java` - `add()`, `subtract()`, `multiply()`, `divide()`

#### Relational Operators
   - Equals (==), Greater than (>), Less than (<)
   - **Location:** `CalculatorService.java` - Division by zero check
   - **Location:** `ValidationUtil.java` - Number validation

#### Logical Operators
   - AND (&&) → Validates both numbers are valid
   - OR (||) → Alternative validation paths
   - **Location:** `ValidationUtil.java` - `areBothValid()`, `isValidOperation()`
   - **Location:** `CalculatorApp.java` - Menu validation

### 3. **Type Casting**

#### Explicit Type Casting (Narrowing)
   - `double` to `int`: `int intNum = (int) doubleNum;`
   - `int` to `char`: `char character = (char) asciiValue;`
   - **Location:** `CalculatorService.java` - `demonstureTypeCasting()` method

#### Implicit Type Casting (Widening)
   - `int` to `double`: `double implicitDouble = intNum;`
   - `int` to `long`: `long longResult = intResult;`
   - **Location:** `CalculatorService.java` - Automatic promotion

### 4. **Variable Scope**

#### Local Variables
   - Variables declared inside methods
   - Example: `double sum` in `add()` method
   - **Scope:** Only accessible within the method
   - **Location:** `CalculatorService.java` - Each operation method

#### Instance Variables
   - Variables declared in class but outside methods
   - Example: `num1`, `num2`, `result` in `CalculatorData`
   - **Scope:** Accessible throughout the class
   - **Location:** `CalculatorData.java`

#### Static Variables
   - Shared across all instances/method calls
   - Example: `operationCount`, `appLaunchCount`
   - **Scope:** Shared across entire application
   - **Location:** `CalculatorData.java` and `CalculatorApp.java`

### 5. **Pass by Value (Primitives)**
   - Primitive types are passed by copying their value
   - Changes inside method don't affect original values
   - **Demonstration:** `swapNumbers()` method
   - **Location:** `CalculatorService.java` - `swapNumbers()`
   - **Example Output:**
     ```
     Before Swap (Inside Method): num1 = 10, num2 = 5
     After Swap (Inside Method): num1 = 5, num2 = 10
     Back in main: num1 = 10 (unchanged), num2 = 5 (unchanged)
     ```

### 6. **Reference Copy (Objects)**
   - Objects are passed by reference (memory address)
   - Changes inside method affect the original object
   - **Demonstration:** `modifyObjectData()` method
   - **Location:** `CalculatorService.java` - `modifyObjectData()`
   - **Example Output:**
     ```
     Before: num1 = 10, num2 = 5, Address = 12345
     After:  num1 = 999.99, num2 = 888.88, Address = 12345 (SAME!)
     ```

### 7. **Scanner for User Input**
   - Used to read user input from console
   - Handles different data types: int, double, String
   - Includes error handling for invalid input
   - **Location:** `InputUtil.java` - `getDoubleInput()`, `getIntInput()`, `getStringInput()`

### 8. **Conditional Statements**

#### if-else
   - Used for validation checks
   - Example: Divide by zero check
   - **Location:** `CalculatorService.java` - `divide()` method

#### switch
   - Used for menu-driven operations
   - Handles 8 different choices
   - **Location:** `CalculatorApp.java` - Main switch statement

### 9. **Loops**

#### do-while Loop
   - Ensures menu runs at least once
   - Continues until user chooses exit
   - **Location:** `CalculatorApp.java` - Main menu loop
   - **Code:**
     ```java
     do {
         displayMenu();
         int choice = InputUtil.getIntInput("\n👉 Enter your choice (1-8): ");
         // Process choice...
     } while (continueApp);
     ```

---

## 📋 Menu Options

| Choice | Operation | Demonstrates |
|--------|-----------|--------------|
| 1 | Addition | Arithmetic operators |
| 2 | Subtraction | Arithmetic operators |
| 3 | Multiplication | Arithmetic operators |
| 4 | Division | Relational operators (div by zero check) |
| 5 | Swap Numbers | **Pass-by-Value** concept |
| 6 | Modify Object | **Reference Copy** concept |
| 7 | Type Casting | **Explicit & Implicit** type casting |
| 8 | Exit | Loop control |

---

## 🚀 How to Run

### Step 1: Navigate to Project Directory
```powershell
cd "E:\Varshini_learning_Videos\CoreJava_Programmes_24012026\CoreJava_Batch"
```

### Step 2: Compile All Classes
```powershell
javac -d bin src/com/example/simplecalculator/model/CalculatorData.java `
           src/com/example/simplecalculator/service/CalculatorService.java `
           src/com/example/simplecalculator/util/InputUtil.java `
           src/com/example/simplecalculator/util/ValidationUtil.java `
           src/com/example/simplecalculator/main/CalculatorApp.java
```

### Step 3: Run the Application
```powershell
java -cp bin com.example.simplecalculator.main.CalculatorApp
```

---

## 📊 Sample Execution

```
╔════════════════════════════════════════════════════════════╗
║        SIMPLE CALCULATOR SYSTEM - CORE JAVA PROJECT       ║
║          (Demonstrating All Core Java Concepts)           ║
╚════════════════════════════════════════════════════════════╝

📝 Please enter two numbers for calculator operations:
  Enter Number 1: 10
  Enter Number 2: 5

✓ Calculator initialized with your numbers.

╔════════════════════════════════════════════════════════════╗
║                    CALCULATOR MENU                        ║
╠════════════════════════════════════════════════════════════╣
║  1. Addition                                              ║
║  2. Subtraction                                           ║
║  3. Multiplication                                        ║
║  4. Division                                              ║
║  5. Swap Numbers (Pass-by-Value Demo)                     ║
║  6. Modify Object Data (Reference Copy Demo)              ║
║  7. Type Casting Demo                                     ║
║  8. Exit                                                  ║
╚════════════════════════════════════════════════════════════╝

👉 Enter your choice (1-8): 1

🔢 ADDITION OPERATION

✓ Addition Result: 15.0

--- Calculator Data ---
Number 1: 10.0
Number 2: 5.0
Result: 15.0
Last Operation: Addition
```

---

## 💡 Key Learning Points

### Pass-by-Value Demonstration
When you select **Option 5 (Swap Numbers)**:
```
--- PASS-BY-VALUE DEMONSTRATION ---
Before Swap (Inside Method):
  num1 = 10.0
  num2 = 5.0
After Swap (Inside Method):
  num1 = 5.0
  num2 = 10.0
✓ These changes are LOCAL to this method (pass-by-value)

After method call (Back in main method):
  num1 = 10.0 (unchanged)
  num2 = 5.0 (unchanged)

💡 KEY CONCEPT: Primitives are passed by VALUE
   Any modifications inside the method don't affect the original values!
```

### Reference Copy Demonstration
When you select **Option 6 (Modify Object Data)**:
```
--- REFERENCE COPY DEMONSTRATION ---
Before Modification (Inside Method):
  num1 = 10.0
  num2 = 5.0
  Memory Address (reference): 12345678
After Modification (Inside Method):
  num1 = 999.99
  num2 = 888.88
  Memory Address (same reference): 12345678
✓ These changes PERSIST outside the method (reference copy)

After method call (Back in main method):
  num1 = 999.99 (CHANGED from 10.0)
  num2 = 888.88 (CHANGED from 5.0)
  Memory Address (same reference): 12345678

💡 KEY CONCEPT: Objects are passed by REFERENCE
   Modifications inside the method affect the original object!
```

### Type Casting Demonstration
When you select **Option 7 (Type Casting Demo)**:
```
--- TYPE CASTING DEMONSTRATION ---
Original double value: 2.5
After explicit cast to int: 2
(Note: Decimal part 0.5 is lost during cast)
After implicit cast back to double: 2.0
ASCII 65 as char: 'A'
✓ Widening (int→double) is automatic; Narrowing (double→int) requires explicit cast
```

---

## 📝 Code Structure Explanation

### CalculatorData.java (Model Layer)
- Stores calculator state (num1, num2, result)
- Demonstrates instance and static variables
- Provides getters/setters for data encapsulation

### CalculatorService.java (Service Layer)
- Contains all calculation logic
- Separate methods for each operation
- Demonstrates pass-by-value and reference concepts
- Uses static methods for business logic

### InputUtil.java (Utility Layer)
- Handles user input with error handling
- Closes Scanner properly to prevent resource leaks
- Converts input to appropriate data types

### ValidationUtil.java (Utility Layer)
- Validates numeric ranges
- Checks for valid operations
- Uses logical and relational operators

### CalculatorApp.java (Main/Presentation Layer)
- Application entry point
- Implements menu-driven interface
- Uses do-while loop for continuous operation
- Orchestrates interactions between layers

---

## 🎓 Best Practices Demonstrated

1. **Package Organization** → Separates concerns (model, service, util, main)
2. **Encapsulation** → Private variables with public getters/setters
3. **Separation of Concerns** → Each class has specific responsibility
4. **DRY Principle** → Reusable methods and utility functions
5. **Resource Management** → Properly closes Scanner
6. **Error Handling** → Validates input and handles edge cases
7. **Code Comments** → Clear documentation of concepts
8. **Method Naming** → Descriptive method names for clarity

---

## 🔍 Error Handling

1. **Invalid Input** → Displays error message and prompts retry
2. **Divide by Zero** → Catches and displays appropriate message
3. **Out of Range** → Validates numbers are within acceptable bounds
4. **Invalid Menu Choice** → Displays error and shows menu again

---

## 📚 Additional Concepts (Optional Extensions)

You could extend this project to demonstrate:
- Arrays (storing multiple calculations)
- String manipulation (formatting output)
- Inheritance (different calculator types)
- Polymorphism (operation interface)
- Exception handling (custom exceptions)
- File I/O (saving calculation history)

---

## ✅ Testing Checklist

- [ ] Compile without errors
- [ ] Run application successfully
- [ ] Test addition with two positive numbers
- [ ] Test subtraction with negative results
- [ ] Test multiplication with decimals
- [ ] Test division by zero (should show error)
- [ ] Test division with valid numbers
- [ ] Test swap numbers (verify no change to original)
- [ ] Test modify object (verify changes persist)
- [ ] Test type casting with decimal values
- [ ] Test exit option
- [ ] Verify all output messages are clear

---

## 📞 Support

If you encounter any issues:
1. Ensure Java is installed: `java -version`
2. Check javac is available: `javac -version`
3. Verify file paths are correct
4. Make sure `bin` directory exists or create it
5. Check for any compilation errors

---

**Happy Learning! 🚀**

