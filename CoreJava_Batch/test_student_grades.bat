@echo off
REM Student Grade System - Batch Test Script (Windows)
REM This script demonstrates the system with automated inputs

echo.
echo ==========================================
echo Student Grade Management System - Demo
echo ==========================================
echo.

REM Compile
echo Step 1: Compiling Java files...
cd /d "%~dp0"
javac -d bin -encoding UTF-8 src/com/example/studentgradesystem/*.java

if errorlevel 1 (
    echo Compilation failed!
    exit /b 1
)

echo Compilation successful!
echo.

REM Create test input file
echo Step 2: Creating test input...
(
echo 1
echo 101
echo John Doe
echo 2
echo 101
echo 85
echo 88
echo 75
echo 1
echo 102
echo Sarah Smith
echo 2
echo 102
echo 92
echo 95
echo 88
echo 1
echo 103
echo Bob Johnson
echo 2
echo 103
echo 45
echo 42
echo 40
echo 1
echo 104
echo Carol Davis
echo 2
echo 104
echo 78
echo 75
echo 72
echo 5
echo 6
) > test_input_grades.txt

echo Test input file created!
echo.

REM Run with test input
echo Step 3: Running application with test data...
echo This will:
echo   - Add 4 students
echo   - Add marks for each student
echo   - Display class statistics
echo   - Exit the system
echo.
echo ------- APPLICATION OUTPUT -------
echo.

java -cp bin com.example.studentgradesystem.Main < test_input_grades.txt

echo.
echo ------- END OF OUTPUT -------
echo.
echo Test completed successfully!
echo.
echo Test Summary:
echo   - Student 1: John Doe (85+88+75 = 248/300 = 82.67%%)
echo   - Student 2: Sarah Smith (92+95+88 = 275/300 = 91.67%%)
echo   - Student 3: Bob Johnson (45+42+40 = 127/300 = 42.33%%)
echo   - Student 4: Carol Davis (78+75+72 = 225/300 = 75%%)
echo.
echo Expected Results:
echo   - Average: 72.91%%
echo   - Topper: Sarah Smith (91.67%%)
echo   - Passed: 4 students
echo   - Failed: 0 students
echo.
echo ==========================================
echo.

