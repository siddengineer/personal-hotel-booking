@echo off
echo ================================
echo   Potli Backend - Build
echo ================================
echo.
cd /d "%~dp0backend"
mvn clean install -DskipTests
echo.
echo Build complete! Run START-BACKEND.bat to start the server.
pause
