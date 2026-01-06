#!/bin/bash
echo "========================================"
echo " Digital Police FIR Management System"
echo "========================================"
echo ""

# Check if compiled classes exist
if [ ! -f "bin/com/police/fir/FIRManagementSystem.class" ]; then
    echo "Error: Compiled classes not found!"
    echo "Please run compile.sh first."
    echo ""
    exit 1
fi

# Run the application
java -cp "bin:lib/*" com.police.fir.FIRManagementSystem
