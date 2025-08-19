@echo off
setlocal enabledelayedexpansion
set MVN_VERSION=3.9.6
set SCRIPT_DIR=%~dp0
set MAVEN_DIR=%SCRIPT_DIR%.mvn\apache-maven-%MVN_VERSION%
if not exist "%MAVEN_DIR%\bin\mvn.cmd" (
  echo Maven not found locally. Downloading Apache Maven %MVN_VERSION%...
  powershell -Command "Invoke-WebRequest -Uri 'https://archive.apache.org/dist/maven/maven-3/%MVN_VERSION%/binaries/apache-maven-%MVN_VERSION%-bin.zip' -OutFile '%TEMP%\\maven.zip'"
  mkdir "%SCRIPT_DIR%.mvn" 2>nul
  powershell -Command "Expand-Archive -Path '%TEMP%\\maven.zip' -DestinationPath '%SCRIPT_DIR%\\.mvn' -Force"
  del "%TEMP%\\maven.zip"
  echo Maven %MVN_VERSION% installed in %MAVEN_DIR%
)
"%MAVEN_DIR%\bin\mvn.cmd" %*
