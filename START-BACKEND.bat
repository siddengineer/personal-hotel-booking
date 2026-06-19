@echo off
echo ============================================
echo   Potli Restaurant - Starting Server
echo ============================================
echo.
echo Building and starting...
echo.
cd /d "%~dp0backend"
call mvn clean install -DskipTests -q
if errorlevel 1 (
    echo BUILD FAILED. Check errors above.
    pause
    exit /b 1
)
echo.
echo ============================================
echo  Server starting...
echo  Open your browser to:
echo.
echo  http://localhost:8080
echo.
echo  Admin Panel:
echo  http://localhost:8080/admin.html
echo  Login: admin / potli@admin2026
echo ============================================
echo.
mvn spring-boot:run
pause
