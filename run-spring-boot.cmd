@REM 2.0
@echo off
cd /d "%~dp0"
call mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=sqlite
if errorlevel 1 call mvn spring-boot:run -Dspring-boot.run.profiles=sqlite
