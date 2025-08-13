\
@ECHO OFF
REM ----------------------------------------------------------------------------
REM Apache Maven Wrapper startup script (Windows)
REM ----------------------------------------------------------------------------
SETLOCAL
SET WRAPPER_DIR=%~dp0\.mvn\wrapper
SET PROPERTIES_FILE=%WRAPPER_DIR%\maven-wrapper.properties
IF NOT EXIST "%PROPERTIES_FILE%" (
  ECHO Missing %PROPERTIES_FILE%
  EXIT /B 1
)
FOR /F "tokens=1,* delims==" %%A IN ('type "%PROPERTIES_FILE%" ^| findstr /R "^distributionUrl="') DO SET DISTRIBUTION_URL=%%B
FOR /F "tokens=1,* delims==" %%A IN ('type "%PROPERTIES_FILE%" ^| findstr /R "^wrapperUrl="') DO SET WRAPPER_URL=%%B
SET JAR=%WRAPPER_DIR%\maven-wrapper.jar
IF NOT EXIST "%JAR%" (
  ECHO Downloading Maven Wrapper JAR...
  WHERE curl >NUL 2>&1
  IF %ERRORLEVEL% EQU 0 (
    curl -fsSL -o "%JAR%" "%WRAPPER_URL%"
  ) ELSE (
    WHERE wget >NUL 2>&1
    IF %ERRORLEVEL% EQU 0 (
      wget -q -O "%JAR%" "%WRAPPER_URL%"
    ) ELSE (
      ECHO Please install curl or wget to download the Maven Wrapper JAR.
      EXIT /B 1
    )
  )
)
SET JAVA_CMD=java
IF NOT "%JAVA_HOME%"=="" SET JAVA_CMD=%JAVA_HOME%\bin\java
SET BASE_DIR=%~dp0
"%JAVA_CMD%" -classpath "%JAR%" -Dmaven.multiModuleProjectDirectory="%BASE_DIR%" org.apache.maven.wrapper.MavenWrapperMain %*
