@echo off
cd /d "%~dp0xushu-rag-ai-back"
set "JAVA_HOME=D:\Program Files\JDK17"
set "PATH=%JAVA_HOME%\bin;%PATH%"
mvn "-Dmaven.repo.local=..\.m2" "-Dmaven.test.skip=true" org.springframework.boot:spring-boot-maven-plugin:3.4.2:run
