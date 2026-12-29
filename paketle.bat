@echo off
rem Kod degisince PathExplorer\PathExplorer.exe'yi yeniden uretir.
rem Yalniz burada JDK 17+ ve Maven gerekir; uretilen program ikisini de istemez.
setlocal
cd /d "%~dp0"

where mvn >nul 2>nul || (echo Maven bulunamadi: mvn PATH'te olmali. & pause & exit /b 1)
where jpackage >nul 2>nul || (echo jpackage bulunamadi: JDK 17+ bin klasoru PATH'te olmali. & pause & exit /b 1)

call mvn -q clean package || (echo Derleme ya da test hatali. & pause & exit /b 1)
if exist PathExplorer rmdir /s /q PathExplorer
jpackage --type app-image --name PathExplorer --app-version 2.0 --input target\uygulama --main-jar path-explorer.jar --main-class main.App --add-modules java.base,java.desktop,java.logging,java.scripting,java.xml,jdk.unsupported --dest . || (echo Paketleme hatali. & pause & exit /b 1)

echo Hazir: %cd%\PathExplorer\PathExplorer.exe
pause
