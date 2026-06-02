@echo off
setlocal
set SPRING_PROFILES_ACTIVE=local
call "%~dp0mvnw.cmd" spring-boot:run
