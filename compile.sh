#!/bin/bash
echo "========================================"
echo " Compiling FIR Management System"
echo "========================================"

# Create bin directory if it doesn't exist
mkdir -p bin

# Compile Java files
echo "Compiling Java source files..."
javac -d bin -cp "lib/*" src/com/police/fir/*.java

if [ $? -eq 0 ]; then
    echo ""
    echo "========================================"
    echo " Compilation Successful!"
    echo "========================================"
    echo ""
else
    echo ""
    echo "========================================"
    echo " Compilation Failed!"
    echo "========================================"
    echo "Please check the error messages above."
    exit 1
fi
