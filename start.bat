@echo off
echo ============================================
echo   StayEase - Hotel Booking Platform
echo ============================================
echo.
echo Starting MySQL check...
echo Make sure MySQL is running on port 3306
echo Database: hotel (will be auto-created)
echo.
echo --- Starting Backend (Spring Boot) ---
echo.

start "Hotel Booking - Backend" cmd /k "cd /d %~dp0backend && mvn spring-boot:run"

echo Waiting for backend to start...
timeout /t 20 /nobreak > nul

echo.
echo --- Starting Frontend (React) ---
echo.

start "Hotel Booking - Frontend" cmd /k "cd /d %~dp0frontend && npm run dev"

echo.
echo ============================================
echo   Servers Starting...
echo   Backend:  http://localhost:8080
echo   Frontend: http://localhost:5173
echo ============================================
echo.
echo Test Accounts:
echo   Admin: admin@hotel.com / admin123
echo   Owner: owner@hotel.com / owner123
echo   User:  user@hotel.com  / user123
echo.
pause
