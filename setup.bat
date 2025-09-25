@echo off
echo ========================================
echo   Customer Management System Setup
echo ========================================
echo.

REM Create lib directory
if not exist "lib" mkdir lib

echo Downloading required JAR files...
echo.

REM Download SQLite JDBC driver
echo Downloading SQLite JDBC driver...
powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.44.1.0/sqlite-jdbc-3.44.1.0.jar' -OutFile 'lib\sqlite-jdbc-3.44.1.0.jar'"

if %ERRORLEVEL% neq 0 (
    echo Failed to download SQLite JDBC driver!
    echo Please download manually from: https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.44.1.0/sqlite-jdbc-3.44.1.0.jar
    pause
    exit /b 1
)

REM Download SLF4J API
echo Downloading SLF4J API...
powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/slf4j/slf4j-api/2.0.9/slf4j-api-2.0.9.jar' -OutFile 'lib\slf4j-api-2.0.9.jar'"

if %ERRORLEVEL% neq 0 (
    echo Failed to download SLF4J API!
    echo Please download manually from: https://repo1.maven.org/maven2/org/slf4j/slf4j-api/2.0.9/slf4j-api-2.0.9.jar
    pause
    exit /b 1
)

REM Download Logback Classic
echo Downloading Logback Classic...
powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/ch/qos/logback/logback-classic/1.4.14/logback-classic-1.4.14.jar' -OutFile 'lib\logback-classic-1.4.14.jar'"

if %ERRORLEVEL% neq 0 (
    echo Failed to download Logback Classic!
    echo Please download manually from: https://repo1.maven.org/maven2/ch/qos/logback/logback-classic/1.4.14/logback-classic-1.4.14.jar
    pause
    exit /b 1
)

REM MySQL Connector removed - using SQLite only
echo Skipping MySQL Connector - using SQLite only...

echo.
echo Setup completed successfully!
echo.
echo You can now run the application using: compile-and-run.bat
echo.
pause
