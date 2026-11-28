@echo off
setlocal
cd /d "%~dp0"
echo ============================================
echo  ENDLESS FIELDS - Forge 1.20.1 build helper
echo ============================================
where java >nul 2>nul
if errorlevel 1 (
  echo ERROR: Java JDK 17 is not installed or is not in PATH.
  echo Install Eclipse Temurin JDK 17, then reopen this file.
  pause
  exit /b 1
)
java -version 2>&1 | findstr /C:"17." >nul
if errorlevel 1 (
  echo ERROR: Java 17 was not detected.
  echo This project requires JDK 17. Check java -version.
  pause
  exit /b 1
)
set "GRADLE_DIR=%~dp0.tools\gradle-8.1.1"
set "GRADLE_EXE=%GRADLE_DIR%\bin\gradle.bat"
if not exist "%GRADLE_EXE%" (
  echo Gradle 8.1.1 is not installed. Downloading it locally...
  set "ZIP=%~dp0.tools\gradle-8.1.1-bin.zip"
  if not exist "%~dp0.tools" mkdir "%~dp0.tools"
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$ProgressPreference='SilentlyContinue'; Invoke-WebRequest 'https://services.gradle.org/distributions/gradle-8.1.1-bin.zip' -OutFile '%~dp0.tools\gradle-8.1.1-bin.zip'; Expand-Archive -LiteralPath '%~dp0.tools\gradle-8.1.1-bin.zip' -DestinationPath '%~dp0.tools' -Force"
  if errorlevel 1 (
    echo ERROR: Could not download Gradle. Check your internet connection.
    pause
    exit /b 1
  )
)
echo Building mod. First build may take several minutes while Forge files download...
call "%GRADLE_EXE%" --no-daemon build
if errorlevel 1 (
  echo.
  echo BUILD FAILED. Copy the error text or send a screenshot.
  pause
  exit /b 1
)
echo.
echo BUILD SUCCESSFUL!
echo Your mod JAR is in: build\libs\ENDLESS_FIELDS-0.1.0-alpha.jar
echo Copy that JAR into %%appdata%%\.minecraft\mods
pause
