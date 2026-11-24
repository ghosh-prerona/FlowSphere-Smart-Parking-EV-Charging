@echo off
cd /d "%~dp0"
if not exist FlowSphere.jar call build.bat
if errorlevel 1 exit /b 1
java -jar FlowSphere.jar
