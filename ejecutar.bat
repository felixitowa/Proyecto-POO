@echo off
REM Compila y ejecuta el sistema "Patitas Felices" (requiere JDK 17 o superior)
cd /d "%~dp0"
if exist out rmdir /s /q out
mkdir out
javac -encoding UTF-8 -d out src\*.java
if errorlevel 1 (
    echo.
    echo Hubo errores de compilacion.
    pause
    exit /b 1
)
java -cp out Principal
