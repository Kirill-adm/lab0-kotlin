@echo off
chcp 65001 >nul
title lab0-kotlin
mode con: cols=104 lines=60
java -cp "build\install\lab0-kotlin\lib\*" org.example.MainKt
echo.
echo Для продолжения нажмите любую клавишу . . .
pause >nul
