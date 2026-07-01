@echo off
setlocal enabledelayedexpansion

REM Build classpath from Maven repository and compiled classes
set CLASSPATH=.;target\test-classes;target\classes

REM Add all JARs from .m2 repository
for /r "%USERPROFILE%\.m2\repository" %%F in (*.jar) do (
    set CLASSPATH=!CLASSPATH!;%%F
)

REM Compile QuickApiTest
echo Compiling QuickApiTest...
javac -cp "!CLASSPATH!" src\test\java\tests\api\QuickApiTest.java -d target\test-classes 2>&1

REM Run QuickApiTest
echo.
echo Running QuickApiTest...
echo.
java -cp "!CLASSPATH!" tests.api.QuickApiTest

pause

