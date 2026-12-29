@echo off
setlocal
cd /d "%~dp0"

echo ============================================
echo   东软云医院 HIS - 后端启动（8091 / 8092）
echo ============================================

where java >nul 2>nul
if errorlevel 1 (
    echo [错误] 未找到 Java，请先安装 JDK 8 并配置 JAVA_HOME / PATH。
    pause
    exit /b 1
)

set "DRUG_JAR=his-drugstore\target\his-drugstore-0.0.1-SNAPSHOT.jar"
set "OUT_JAR=his-outpatient\target\his-outpatient-0.0.1-SNAPSHOT.jar"

if not exist "%DRUG_JAR%" goto build
if not exist "%OUT_JAR%" goto build
goto run

:build
where mvn >nul 2>nul
if errorlevel 1 (
    echo [错误] 未找到后端 jar 且未找到 Maven。
    echo 请安装 Maven 3.3+ 并加入 PATH 后重试，或在 IntelliJ IDEA 中直接运行启动类。
    pause
    exit /b 1
)
echo [1/2] 正在打包后端，请稍候...
call mvn -DskipTests package
if errorlevel 1 (
    echo [错误] 后端打包失败，请检查 JDK 是否为 8 以及网络依赖是否完整。
    pause
    exit /b 1
)

:run
echo [2/2] 正在启动两个后端服务...
echo 药房服务：http://localhost:8091
echo 门诊服务：http://localhost:8092
echo 请保持两个新开的服务窗口运行，不要关闭。
start "HIS 药房服务 8091" /D "%~dp0" cmd /k "java -jar his-drugstore\target\his-drugstore-0.0.1-SNAPSHOT.jar"
start "HIS 门诊服务 8092" /D "%~dp0" cmd /k "java -jar his-outpatient\target\his-outpatient-0.0.1-SNAPSHOT.jar"
echo.
echo 后端启动命令已执行，请等待约 10-20 秒完成初始化。
pause
