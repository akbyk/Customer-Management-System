@echo off
echo Building Customer Management System...
echo.

REM Compile Java files
echo Compiling Java source files...
javac -cp "lib/*" -d build/classes src/main/java/model/*.java src/main/java/dao/*.java src/main/java/service/*.java src/main/java/util/*.java src/main/java/exception/*.java src/main/java/app/*.java

if %ERRORLEVEL% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Creating JAR file...
jar -cfm build/customer-management.jar MANIFEST.MF -C build/classes .

if %ERRORLEVEL% neq 0 (
    echo JAR creation failed!
    pause
    exit /b 1
)

echo.
echo Starting Customer Management System...
echo.
java -cp "build/customer-management.jar;lib/*" app.MainApp

pause
