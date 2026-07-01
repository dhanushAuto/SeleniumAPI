@echo off
setlocal
set WRAPPER_DIR=.mvn\wrapper
if exist "%WRAPPER_DIR%\maven-wrapper.jar" (
  goto run
)
echo Downloading Maven Wrapper...
powershell -NoProfile -Command "[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; $wc = New-Object System.Net.WebClient; $wc.DownloadFile('https://repo.maven.apache.org/maven2/io/takari/maven-wrapper/0.5.6/maven-wrapper-0.5.6.jar', '%WRAPPER_DIR%\\maven-wrapper.jar')"
:run
java -jar "%WRAPPER_DIR%\maven-wrapper.jar" %*
endlocal


