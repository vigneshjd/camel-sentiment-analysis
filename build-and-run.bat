@echo off
echo Building and running Sentiment Analyzer...
echo.

REM Build the project
call gradlew.bat build

if %ERRORLEVEL% NEQ 0 (
    echo Build failed!
    pause
    exit /b %ERRORLEVEL%
)

echo.
echo Build successful! Starting application...
echo.

REM Run the application
call gradlew.bat run -Dai.djl.default_engine=PyTorch

pause
