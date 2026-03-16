@echo off
REM Run tests for variant9(task1)

REM Get directory of this script (variant9(task1) folder)
set "SRC_DIR=%~dp0"

REM Output (compiled classes) directory: ..\out relative to this folder
set "OUT_DIR=%SRC_DIR%..\out"

REM Create output directory if it does not exist
if not exist "%OUT_DIR%" (
    mkdir "%OUT_DIR%"
)

REM Compile Main.java and TestVariant9.java
javac -d "%OUT_DIR%" "%SRC_DIR%Main.java" "%SRC_DIR%TestVariant9.java"
if errorlevel 1 (
    echo Compilation failed.
    pause
    goto :eof
)

REM Run the test runner (package: variant9, class: TestVariant9)
java -cp "%OUT_DIR%" variant9.TestVariant9

pause

