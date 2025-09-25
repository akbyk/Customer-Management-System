@echo off
echo ========================================
echo   Customer Management System
echo   SQLite Database Test & Run
echo ========================================
echo.

REM Create necessary directories
if not exist "build" mkdir build
if not exist "build\classes" mkdir build\classes
if not exist "lib" mkdir lib

echo Step 1: Checking dependencies...
if not exist "lib\sqlite-jdbc-3.44.1.0.jar" (
    echo ERROR: sqlite-jdbc-3.44.1.0.jar not found!
    echo Please run setup.bat first to download dependencies.
    pause
    exit /b 1
)

echo Step 2: Compiling Java source files...
javac -cp "lib\*" -d build\classes src\main\java\model\*.java src\main\java\dao\*.java src\main\java\service\*.java src\main\java\util\*.java src\main\java\exception\*.java src\main\java\app\*.java

if %ERRORLEVEL% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Step 3: Testing SQLite database connection...
java -cp "build\classes;lib\*" app.TestConnection

if %ERRORLEVEL% neq 0 (
    echo Database test failed!
    pause
    exit /b 1
)

echo.
echo Step 4: Starting Customer Management System...
echo.
java -cp "build\classes;lib\*" app.MainApp

pause
