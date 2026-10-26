#!/usr/bin/env bash
# =========================================================================
#  Student Management System v2.0 - Automated Test Suite Runner (Linux/macOS)
# =========================================================================

set -e

echo "[1/2] Compiling sources and test suite..."
mkdir -p out
javac -d out test/TestRunner.java src/model/*.java src/utils/*.java src/manager/*.java src/*.java

echo "[2/2] Running automated test suite..."
echo ""
java -cp out TestRunner
