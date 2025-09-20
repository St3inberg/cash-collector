@echo off
echo Compiling Cash Collector...

REM Create output directory if it doesn't exist
if not exist "build" mkdir build

REM Compile all Java files
javac -d build -cp src src\main\java\com\cashcollector\*.java src\main\java\com\cashcollector\entities\*.java src\main\java\com\cashcollector\game\*.java src\main\java\com\cashcollector\ui\*.java

if %ERRORLEVEL% NEQ 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!

REM Try to create JAR file if jar command is available
where jar >nul 2>&1
if %ERRORLEVEL% EQU 0 (
    echo Creating JAR file...
    jar cfm cash-collector.jar manifest.txt -C build .
    if %ERRORLEVEL% EQU 0 (
        echo JAR file created successfully!
        echo You can run the game with: java -jar cash-collector.jar
    )
)

echo Starting Cash Collector...

REM Run the game
java -cp build com.cashcollector.Main

pause