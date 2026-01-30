@echo off
echo =========================================
echo Testing Sentiment Analyzer Setup
echo =========================================
echo.

REM Check if Java is installed
echo [1/4] Checking Java installation...
java -version 2>&1 | findstr "version" >nul
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Java is not installed or not in PATH
    pause
    exit /b 1
)
echo PASS: Java is installed
echo.

REM Check if build.gradle exists
echo [2/4] Checking project structure...
if not exist "build.gradle" (
    echo ERROR: build.gradle not found
    pause
    exit /b 1
)
echo PASS: Project structure is correct
echo.

REM Check if folders exist, create if not
echo [3/4] Checking data folders...
if not exist "data\input" mkdir "data\input"
if not exist "data\output" mkdir "data\output"
if not exist "data\analyzed" mkdir "data\analyzed"
echo PASS: Data folders are ready
echo.

REM Try to build the project
echo [4/4] Building project...
call gradlew.bat build --quiet
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Build failed - check for compilation errors
    pause
    exit /b 1
)
echo PASS: Project builds successfully
echo.

echo =========================================
echo All checks passed! Setup is complete.
echo =========================================
echo.
echo To run the application:
echo   1. Place .txt files in data/input
echo   2. Run: build-and-run.bat
echo.
pause
