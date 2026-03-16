@echo off
REM Run MaxSumFinder for variant9 task2

REM Get directory of this script (variant9(task2) folder)
set "SRC_DIR=%~dp0"

REM Output (compiled classes) directory: ..\out relative to this folder
set "OUT_DIR=%SRC_DIR%..\out"

REM Create output directory if it does not exist
if not exist "%OUT_DIR%" (
    mkdir "%OUT_DIR%"
)

REM Compile MaxSumFinder.java
javac -d "%OUT_DIR%" "%SRC_DIR%MaxSumFinder.java"
if errorlevel 1 (
    echo Compilation failed.
    pause
    goto :eof
)

REM Run the MaxSumFinder program (package: variant9.task2, class: MaxSumFinder)
java -cp "%OUT_DIR%" variant9.task2.MaxSumFinder

pause

