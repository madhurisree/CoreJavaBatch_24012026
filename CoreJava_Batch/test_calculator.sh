#!/bin/bash
# Test script for Simple Calculator System

echo "================================"
echo "Simple Calculator System - Test"
echo "================================"

# Simulate user input: 10, 5, operations 1,2,3,4,5,6,7,8
echo -e "10\n5\n1\n2\n3\n4\n5\n6\n7\n8" | java -cp bin com.example.simplecalculator.main.CalculatorApp

