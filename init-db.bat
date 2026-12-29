@echo off
setlocal
cd /d "%~dp0"

set "SQL_FILE=%~dp0db\his01_init.sql"
if not exist "%SQL_FILE%" (
    echo [错误] 未找到数据库脚本 db\his01_init.sql。
    pause
    exit /b 1
)

set "MYSQL_EXE=mysql"
where mysql >nul 2>nul
if not errorlevel 1 goto mysql_ready
if exist "%ProgramFiles%\MySQL\MySQL Server 8.0\bin\mysql.exe" set "MYSQL_EXE=%ProgramFiles%\MySQL\MySQL Server 8.0\bin\mysql.exe"
if exist "%ProgramFiles%\MySQL\MySQL Server 8.4\bin\mysql.exe" set "MYSQL_EXE=%ProgramFiles%\MySQL\MySQL Server 8.4\bin\mysql.exe"
if exist "%ProgramFiles%\MySQL\MySQL Server 9.0\bin\mysql.exe" set "MYSQL_EXE=%ProgramFiles%\MySQL\MySQL Server 9.0\bin\mysql.exe"
if "%MYSQL_EXE%"=="mysql" (
    echo [错误] 未找到 MySQL 客户端，请先安装 MySQL 8 并把 mysql 加入 PATH。
    pause
    exit /b 1
)

:mysql_ready
set "DB_USER=root"
set /p "DB_USER=MySQL 用户名（直接回车默认 root）: "
if "%DB_USER%"=="" set "DB_USER=root"

set "DB_PASS=123456"
set /p "DB_PASS=MySQL 密码（直接回车默认 123456）: "
if "%DB_PASS%"=="" set "DB_PASS=123456"

echo.
echo 正在导入数据库 his01（会重建 his01，原有演示数据将被覆盖）...
if /i "%MYSQL_EXE%"=="mysql" (
    mysql --host=127.0.0.1 --port=3306 --user=%DB_USER% --password=%DB_PASS% --default-character-set=utf8mb4 < "%SQL_FILE%"
) else (
    "%MYSQL_EXE%" --host=127.0.0.1 --port=3306 --user=%DB_USER% --password=%DB_PASS% --default-character-set=utf8mb4 < "%SQL_FILE%"
)
if errorlevel 1 (
    echo.
    echo [错误] 数据库导入失败，请检查 MySQL 服务是否启动、账号密码是否正确。
    pause
    exit /b 1
)

echo.
echo 数据库 his01 导入完成。
echo 如果 MySQL 密码不是 123456，请设置环境变量 DB_PASSWORD 后再启动后端，或修改两个模块的 application.properties。
pause
