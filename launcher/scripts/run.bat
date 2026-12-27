@echo off
setlocal
cd /d "%~dp0"

set "JAVA_HOME=%CD%\jdk\windows"
set "PATH=%JAVA_HOME%\bin;%PATH%"

call .\gradlew.bat --no-daemon :launcher:run "-Drootproj=%CD%"
if errorlevel 1 pause
