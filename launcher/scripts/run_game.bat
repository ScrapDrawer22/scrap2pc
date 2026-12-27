@echo off
setlocal
cd /d "%~dp0"
set "ROOT=%CD%"
set "JAVA=%ROOT%\jdk\windows\bin\java.exe"

if not defined GAMEDATA if defined APPDATA set "GAMEDATA=%APPDATA%\.scrapclicker2"
if not defined GAMEDATA set "GAMEDATA=%USERPROFILE%\.scrapclicker2"
for %%I in ("%GAMEDATA%") do set "GAMEDATA=%%~fI"

if not exist "%ROOT%\wrapper\build\libs\wrapper.jar" goto unpatched
if not exist "%ROOT%\data\gamejar\game.jar" goto unpatched

if not exist "%GAMEDATA%" mkdir "%GAMEDATA%"
cd /d "%GAMEDATA%"

"%JAVA%" -Xverify:none "-Dgamedata=%GAMEDATA%" "-Dassets=%ROOT%\data\assets" -cp "%ROOT%\wrapper\build\libs\wrapper.jar;%ROOT%\data\libs\*;%ROOT%\data\gamejar\game.jar" Wrapper
if errorlevel 1 pause
exit /b

:unpatched
echo Game is not patched yet. Run 'run.bat' and press 'Patch'
pause
exit /b 1
