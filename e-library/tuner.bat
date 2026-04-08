@echo off
title Build All E-Library Services

echo =========================================
echo Building all e-library microservices...
echo =========================================

REM Save root directory
set ROOT_DIR=%cd%

REM -------- EUREKA SERVER --------
echo.
echo [1/4] Building Eureka Server...
cd /d %ROOT_DIR%\eureka-server
call mvn clean install -DskipTests

REM -------- USER SERVICE --------
echo.
echo [2/4] Building User Service...
cd /d %ROOT_DIR%\user-service
call mvn clean install -DskipTests

REM -------- BOOK SERVICE --------
echo.
echo [3/4] Building Book Service...
cd /d %ROOT_DIR%\book-service
call mvn clean install -DskipTests

REM -------- PAYMENT SERVICE (OPTIONAL) --------
if exist "%ROOT_DIR%\payment-service" (
echo.
echo [4/4] Building Payment Service...
cd /d %ROOT_DIR%\payment-service
call mvn clean install -DskipTests
) else (
echo.
echo [4/4] Payment Service not found, skipping...
)

REM Return to root
cd /d %ROOT_DIR%

echo.
echo =========================================
echo All services built successfully!
echo =========================================

pause
