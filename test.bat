@echo off
REM =========================================================================
REM  Student Management System v2.0 - Automated Test Suite Runner (Windows)
REM =========================================================================

echo [1/2] Compiling sources and test suite...
if not exist out mkdir out
javac -d out test/TestRunner.java src/model/*.java src/utils/*.java src/manager/*.java src/*.java

if %errorlevel% neq 0 (
    echo [ERROR] Test compilation failed.
    pause
    exit /b %errorlevel%
)

echo [2/2] Running automated test suite...
echo.
java -cp out TestRunner

pause
