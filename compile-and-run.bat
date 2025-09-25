@echo off
echo ========================================
echo   Customer Management System
echo ========================================
echo.

REM Create necessary directories
if not exist "build" mkdir build
if not exist "build\classes" mkdir build\classes
if not exist "lib" mkdir lib

echo Downloading dependencies...
echo Note: You may need to download the following JAR files manually:
echo - sqlite-jdbc-3.44.1.0.jar
echo - mysql-connector-java-8.0.33.jar (optional)
echo - slf4j-api-2.0.9.jar
echo - logback-classic-1.4.14.jar
echo.

REM Check if SQLite JAR exists
if not exist "lib\sqlite-jdbc-3.44.1.0.jar" (
    echo ERROR: sqlite-jdbc-3.44.1.0.jar not found in lib directory!
    echo Please download it from: https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.44.1.0/sqlite-jdbc-3.44.1.0.jar
    pause
    exit /b 1
)

echo Compiling Java source files...
javac -cp "lib\*" -d build\classes src\main\java\model\*.java src\main\java\dao\*.java src\main\java\service\*.java src\main\java\util\*.java src\main\java\exception\*.java src\main\java\app\*.java

if %ERRORLEVEL% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Compilation successful!
echo.
echo Starting Customer Management System...
echo.

java -cp "build\classes;lib\*" app.MainApp

pause
