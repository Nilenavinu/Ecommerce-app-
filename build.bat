@echo off
echo Building CoinCart Application...
echo.

REM Create bin directory if it doesn't exist
if not exist "bin" mkdir "bin"

REM Compile all Java files
echo Compiling Java files...
javac -cp "lib/*" -d "bin" -sourcepath "src/main/java" src/main/java/com/ecommerce/*.java src/main/java/com/ecommerce/**/*.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ✅ Build successful!
    echo.
    echo To run the application:
    echo java -cp "bin;lib/*" com.ecommerce.ECommerceApplication
    echo.
    echo Or use: run.bat
) else (
    echo.
    echo ❌ Build failed! Please check the error messages above.
)

pause
