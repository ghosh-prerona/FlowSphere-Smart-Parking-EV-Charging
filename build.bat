@echo off
setlocal
cd /d "%~dp0"
where javac >nul 2>nul || (echo ERROR: JDK 17+ not found. Install a JDK and add it to PATH.& exit /b 1)
if exist build\classes rmdir /s /q build\classes
mkdir build\classes
if not exist build mkdir build
dir /s /b src\main\java\*.java > build\sources.txt
javac -encoding UTF-8 -d build\classes @build\sources.txt
if errorlevel 1 exit /b 1
jar --create --file FlowSphere.jar --main-class flowsphere.FlowSphereApp -C build\classes .
if errorlevel 1 exit /b 1
echo.
echo Build successful: %CD%\FlowSphere.jar
endlocal
