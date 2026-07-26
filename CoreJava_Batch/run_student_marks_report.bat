@echo off
REM ============================================================
REM Student Marks Report System - Compilation and Execution Script
REM ============================================================

echo.
echo ============================================================
echo  Student Marks Report System - Build Script
echo ============================================================
echo.

REM Navigate to project directory
cd /d "%~dp0"

echo [INFO] Project Directory: %CD%
echo.

REM Step 1: Compile
echo [STEP 1] Compiling Java source files...
echo -------------------------------------------------------

javac -d bin ^
  src/com/example/studentmarksreport/model/*.java ^
  src/com/example/studentmarksreport/service/*.java ^
  src/com/example/studentmarksreport/view/*.java ^
  src/com/example/studentmarksreport/util/*.java ^
  src/com/example/studentmarksreport/controller/*.java ^
  src/com/example/studentmarksreport/main/*.java

if %errorlevel% neq 0 (
    echo [ERROR] Compilation failed!
    pause
    exit /b 1
)

echo [SUCCESS] Compilation successful!
echo.

REM Step 2: Run
echo [STEP 2] Running the application...
echo -------------------------------------------------------
echo.

java -cp bin com.example.studentmarksreport.main.StudentMarksReportApp

if %errorlevel% neq 0 (
    echo.
    echo [ERROR] Application execution failed!
    pause
    exit /b 1
)

echo.
echo [SUCCESS] Application execution completed!
pause

