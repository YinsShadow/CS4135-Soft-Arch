@echo off
echo =========================================
echo Starting all e-library services...
echo =========================================

REM Start Eureka server first
echo Starting Eureka Server...
start cmd /k "cd eureka-server && mvn spring-boot:run"

REM Wait a few seconds to ensure Eureka is up
timeout /t 5 /nobreak

REM Start User Service
echo Starting User Service...
start cmd /k "cd user-service && mvn spring-boot:run"

REM Short wait before next service
timeout /t 2 /nobreak

REM Start Book Service
echo Starting Book Service...
start cmd /k "cd book-service && mvn spring-boot:run"

REM Start Payment Service
echo Starting Payment Service...
start cmd /k "cd payment-service && mvn spring-boot:run"

REM Start Frontend
echo Starting Frontend...
start cmd /k "cd frontend(react)\e-library-frontend\ && npm install axios react-router-dom && npm start"

echo =========================================
echo All services are starting...
echo =========================================
pause