@rem
@rem Gradle wrapper script for Windows
@rem

@if "%DEBUG%"=="" @echo off
@rem Set local scope for the variables with Windows NT shell
if "%OS%"=="Windows_NT" setlocal

set DIRNAME=%~dp0
if "%DIRNAME%"=="" set DIRNAME=.
set APP_BASE_NAME=%~n0
set APP_HOME=%DIRNAME%

set GRADLE_WRAPPER_JAR=%APP_HOME%gradle\wrapper\gradle-wrapper.jar

if not defined JAVA_HOME goto findJavaFromJavaHome

set JAVACMD=%JAVA_HOME%\bin\java.exe
if not exist "%JAVACMD%" goto findJavaFromJre

goto execute

:findJavaFromJavaHome
set JAVA_HOME=java
goto findJavaFromJavaHome:done

:findJavaFromJavaHome:done
set JAVACMD=java

:findJavaFromJre
set JAVACMD=%JAVA_HOME%\jre\bin\java.exe
if not exist "%JAVACMD%" goto error

:execute
%JAVACMD% -Dorg.gradle.appname=%APP_BASE_NAME% -classpath "%GRADLE_WRAPPER_JAR%" org.gradle.wrapper.GradleWrapperMain %*

:end
@rem End local scope for the variables with Windows NT shell
if "%OS%"=="Windows_NT" endlocal

:error
echo Could not find Java. Please set JAVA_HOME or ensure java is on your PATH.
exit /b 1
