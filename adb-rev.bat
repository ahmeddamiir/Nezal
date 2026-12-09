@echo off
REM Setup ADB reverse port forwarding on port 3000 for local development
"%LOCALAPPDATA%\Android\Sdk\platform-tools\adb.exe" reverse tcp:3000 tcp:3000
