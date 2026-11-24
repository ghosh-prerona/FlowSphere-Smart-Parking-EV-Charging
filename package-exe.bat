@echo off
setlocal
cd /d "%~dp0"
where jpackage >nul 2>nul || (echo ERROR: jpackage not found. Install JDK 17+ and add it to PATH.& exit /b 1)
if not exist FlowSphere.jar call build.bat
if errorlevel 1 exit /b 1
if not exist installer mkdir installer
jpackage --type exe --name FlowSphere --app-version 1.0.0 --input . --main-jar FlowSphere.jar --main-class flowsphere.FlowSphereApp --dest installer --win-dir-chooser --win-menu --win-shortcut
if errorlevel 1 exit /b 1
echo Installer package created in installer folder.
endlocal
