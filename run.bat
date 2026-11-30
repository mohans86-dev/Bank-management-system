@echo off
echo ============================================
echo   Compiling Banking Management System...
echo ============================================

if not exist out mkdir out

javac -d out src\com\bank\exception\*.java ^
              src\com\bank\util\*.java ^
              src\com\bank\model\*.java ^
              src\com\bank\service\*.java ^
              src\com\bank\app\*.java

if %errorlevel% neq 0 (
    echo   Compilation FAILED!
    pause
    exit /b 1
)

echo   Compilation successful!
echo.
echo ============================================
echo   Starting Banking Management System...
echo ============================================
echo.

java -cp out com.bank.app.BankApp

pause
