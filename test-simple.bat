@echo off
echo ========================================
echo   Simple SQLite Test (No Dependencies)
echo ========================================
echo.

REM Create necessary directories
if not exist "build" mkdir build
if not exist "build\classes" mkdir build\classes

echo Step 1: Compiling only the essential files...
javac -d build\classes src\main\java\model\*.java src\main\java\exception\*.java src\main\java\util\*.java

if %ERRORLEVEL% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Step 2: Testing basic SQLite connection...
java -cp "build\classes" util.SimpleDatabaseTest

if %ERRORLEVEL% neq 0 (
    echo Test failed!
    pause
    exit /b 1
)

echo.
echo ✅ Basic SQLite test passed!
echo You can now run the full application.
echo.
pause
