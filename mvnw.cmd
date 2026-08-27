@echo off
setlocal
set "MAVEN_USER_HOME=%~dp0.mvn\maven-user-home"
for %%i in ("%~dp0.") do set "MAVEN_PROJECTBASEDIR=%%~fi"
java -classpath "%~dp0.mvn\wrapper\maven-wrapper.jar" "-Dmaven.multiModuleProjectDirectory=%MAVEN_PROJECTBASEDIR%" org.apache.maven.wrapper.MavenWrapperMain %*
exit /b %ERRORLEVEL%
