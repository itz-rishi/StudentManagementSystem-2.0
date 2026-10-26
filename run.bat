@echo off
REM =========================================================================
REM  Student Management System v2.0 - Windows Run Script
REM =========================================================================

echo [1/2] Compiling Java source files...
if not exist out mkdir out
javac -d out src/model/*.java src/utils/*.java src/manager/*.java src/*.java

if %errorlevel% neq 0 (
    echo [ERROR] Compilation failed. Please ensure JDK 17+ or JDK 21+ is installed.
    pause
    exit /b %errorlevel%
)

echo [2/2] Launching Student Management System v2.0...
echo.
java -cp out Main

pause
