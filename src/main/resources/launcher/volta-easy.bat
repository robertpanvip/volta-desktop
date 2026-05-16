@echo off
setlocal

set "DIR=%~dp0"

set "JAR_FILE=%DIR%standalone-1.3.1.jar"

if not exist "%JAR_FILE%" (
    echo Error: JAR file not found at %JAR_FILE%
    exit /b 1
)

java -jar "%JAR_FILE%" %*

endlocal
