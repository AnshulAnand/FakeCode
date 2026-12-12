@echo off
setlocal
set "JAVA_HOME=C:\Program Files\Java\jdk-25.0.4"
set "FAKECODE_MAVEN=C:\Program Files\JetBrains\IntelliJ IDEA 2026.2.1\plugins\maven-plugin\lib\maven3\bin\mvn.cmd"

if not exist "%JAVA_HOME%\bin\javac.exe" (
    echo FakeCode's JDK was not found at "%JAVA_HOME%". 1>&2
    exit /b 1
)
if not exist "%FAKECODE_MAVEN%" (
    echo IntelliJ's bundled Maven was not found at "%FAKECODE_MAVEN%". 1>&2
    exit /b 1
)

call "%FAKECODE_MAVEN%" %*
exit /b %ERRORLEVEL%
