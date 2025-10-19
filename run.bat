@echo off
echo Starting CoinCart Application...
echo.

REM Check if bin directory exists
if not exist "bin" (
    echo ❌ Application not compiled yet!
    echo Please run build.bat first.
    pause
    exit /b 1
)

REM Run the application
echo 🚀 Launching CoinCart...
java -cp "bin;lib/*" com.ecommerce.ECommerceApplication

pause
