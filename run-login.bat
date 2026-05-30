@echo off
setlocal enabledelayedexpansion

rem Root folder containing this script
set ROOT=%~dp0

rem Paths
set JAR=%ROOT%mysql-connector-java-8.0.27\mysql-connector-java-8.0.27.jar
set CLASSPATH=%ROOT%bin\classes;%JAR%
set SRC=%ROOT%src\CriminalManagementSystem
set OUT=%ROOT%bin\classes

if not exist "%OUT%" mkdir "%OUT%"

echo Compiling Java sources...
javac -d "%OUT%" "%SRC%\*.java"
if errorlevel 1 (
    echo Compilation failed. Fix errors and run again.
    pause
    exit /b 1
)

echo Running CriminalManagementSystem.LogIn...
java -cp "%CLASSPATH%" CriminalManagementSystem.LogIn
pause
