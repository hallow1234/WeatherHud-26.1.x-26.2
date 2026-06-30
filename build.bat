@echo off
echo ============================================
echo  WeatherHud 26.x Build Script
echo ============================================
echo.

:: Check JDK 25
where java >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Java not found! Please install JDK 25 first.
    echo Download: https://adoptium.net/temurin/releases/?package=jdk^&version=25
    pause
    exit /b 1
)

java -version 2>&1 | findstr "25" >nul
if %errorlevel% neq 0 (
    echo [ERROR] JDK 25 is required! Your current Java version is not 25.
    echo Download: https://adoptium.net/temurin/releases/?package=jdk^&version=25
    pause
    exit /b 1
)

echo [OK] JDK 25 detected.

:: Always set JAVA_HOME based on java on PATH (overrides stale JAVA_HOME)
for /f "delims=" %%i in ('where java') do (
    set "JAVA_EXE=%%i"
    goto :found_java
)
:found_java
:: Strip \bin\java.exe to get the JDK home directory
set "JAVA_HOME=%JAVA_EXE:\bin\java.exe=%"
echo JAVA_HOME set to: %JAVA_HOME%

echo Building WeatherHud for MC 26.2...
echo.

:: Run Gradle build
call gradlew.bat build --no-daemon

if %errorlevel% neq 0 (
    echo.
    echo [ERROR] Build failed! Check the error messages above.
    pause
    exit /b 1
)

echo.
echo ============================================
echo  BUILD SUCCESSFUL!
echo ============================================
echo.
echo The mod jar is at:
echo   build\libs\weatherhud-1.0.3.jar
echo.
echo Copy it to your mods folder:
echo   %APPDATA%\.minecraft\mods\
echo.

:: Open the mods folder
echo Opening mods folder...
if exist "%APPDATA%\.minecraft\mods" (
    explorer "%APPDATA%\.minecraft\mods"
) else (
    echo Mods folder not found. Create it manually:
    echo   mkdir "%APPDATA%\.minecraft\mods"
    echo Then copy the jar there.
)

echo.
pause
