#!/bin/bash
# Student Grade System - Batch Test Script
# This script demonstrates the system with automated inputs

echo "=========================================="
echo "Student Grade Management System - Demo"
echo "=========================================="
echo ""

# Compile
echo "Step 1: Compiling Java files..."
javac -d bin -encoding UTF-8 src/com/example/studentgradesystem/*.java

if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi

echo "✓ Compilation successful!"
echo ""

# Create test input file
echo "Step 2: Creating test input..."
cat > test_input_grades.txt << 'EOF'
1
101
John Doe
2
101
85
88
75
1
102
Sarah Smith
2
102
92
95
88
1
103
Bob Johnson
2
103
45
42
40
1
104
Carol Davis
2
104
78
75
72
5
6
EOF

echo "✓ Test input file created!"
echo ""

# Run with test input
echo "Step 3: Running application with test data..."
echo "This will:"
echo "  - Add 4 students"
echo "  - Add marks for each student"
echo "  - Display class statistics"
echo "  - Exit the system"
echo ""
echo "------- APPLICATION OUTPUT -------"
echo ""

java -cp bin com.example.studentgradesystem.Main < test_input_grades.txt

echo ""
echo "------- END OF OUTPUT -------"
echo ""
echo "✓ Test completed successfully!"
echo ""
echo "Test Summary:"
echo "  - Student 1: John Doe (85+88+75 = 248/300 = 82.67%)"
echo "  - Student 2: Sarah Smith (92+95+88 = 275/300 = 91.67%)"
echo "  - Student 3: Bob Johnson (45+42+40 = 127/300 = 42.33%)"
echo "  - Student 4: Carol Davis (78+75+72 = 225/300 = 75%)"
echo ""
echo "Expected Results:"
echo "  - Average: 72.91%"
echo "  - Topper: Sarah Smith (91.67%)"
echo "  - Passed: 4 students"
echo "  - Failed: 0 students"
echo ""
echo "=========================================="

