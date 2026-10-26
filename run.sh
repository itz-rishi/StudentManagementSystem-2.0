#!/usr/bin/env bash
# =========================================================================
#  Student Management System v2.0 - Linux / macOS Run Script
# =========================================================================

set -e

echo "[1/2] Compiling Java source files..."
mkdir -p out
javac -d out src/model/*.java src/utils/*.java src/manager/*.java src/*.java

echo "[2/2] Launching Student Management System v2.0..."
echo ""
java -cp out Main
