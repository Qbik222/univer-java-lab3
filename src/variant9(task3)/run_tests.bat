@echo off
REM Run MatrixProcessor for variant9 task3

REM Get directory of this script (variant9(task3) folder)
set "SRC_DIR=%~dp0"

REM Output (compiled classes) directory: ..\out relative to this folder
set "OUT_DIR=%SRC_DIR%..\out"

REM Create output directory if it does not exist
if not exist "%OUT_DIR%" (
    mkdir "%OUT_DIR%"
)

REM Compile MatrixProcessor.java
javac -d "%OUT_DIR%" "%SRC_DIR%MatrixProcessor.java"
if errorlevel 1 (
    echo Compilation failed.
    pause
    goto :eof
)

REM Run the MatrixProcessor program (package: variant9.task3, class: MatrixProcessor)
java -cp "%OUT_DIR%" variant9.task3.MatrixProcessor

pause

