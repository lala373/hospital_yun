# 东软云医院 HIS - 后端

医院门诊信息系统后端，采用 Spring Boot 2.3 + MyBatis + MySQL 8 的 Maven 多模块结构。

## 模块说明

| 模块 | 说明 | 端口 |
|---|---|---|
| `his-common` | 公共 Bean、Mapper 接口与 XML、`PageUtil` 等工具 | - |
| `his-drugstore` | 登录、药库查询、门诊发药/退药、药房交易记录 | 8091 |
| `his-outpatient` | 挂号收费、门诊医生、检查/检验/处置 | 8092 |

## 环境要求

- JDK 8
- Maven 3.3+
- MySQL 8

## 组员快速运行（3 步）

1. 克隆后端仓库并进入目录：

```powershell
git clone https://github.com/lala373/hospital_yun.git
cd hospital_yun
```

2. 首次运行先导入数据库（任选一种）：

- **Windows 双击启动（推荐）**：双击 `init-db.bat`，按提示输入 MySQL 用户名和密码（默认 `root / 123456`）。
- **命令行导入**：

```powershell
mysql -u root -p --default-character-set=utf8mb4 < db\his01_init.sql
```

> 脚本会重建 `his01` 数据库并导入 15 张表及演示数据；如果本机已有同名库，原有数据会被覆盖。

3. 启动两个后端服务（任选一种）：

- **Windows 双击启动（推荐）**：双击 `start-backend.bat`，首次会自动执行 `mvn -DskipTests package` 并打开两个服务窗口。
- **命令行启动**：

```powershell
mvn -DskipTests package

# 药房服务 8091（终端 1）
java -jar his-drugstore\target\his-drugstore-0.0.1-SNAPSHOT.jar

# 门诊服务 8092（终端 2）
java -jar his-outpatient\target\his-outpatient-0.0.1-SNAPSHOT.jar
```

也可以在 IntelliJ IDEA 中分别运行 `DrugStoreApplication` 与 `OutPatientApplication`。

启动完成后，再启动前端仓库的 `start-frontend.bat`，浏览器访问 <http://localhost:8080>。

## 数据库配置

默认连接 `127.0.0.1:3306/his01`，账号 `root`，课程演示密码 `123456`。配置文件位于：

- `his-drugstore/src/main/resources/application.properties`
- `his-outpatient/src/main/resources/application.properties`

已支持通过环境变量覆盖，无需改代码：

```powershell
$env:DB_URL='jdbc:mysql://127.0.0.1:3306/his01?serverTimezone=Asia/Shanghai&characterEncoding=UTF-8&useUnicode=true&useSSL=false'
$env:DB_USERNAME='root'
$env:DB_PASSWORD='你的MySQL密码'
.\start-backend.bat
```

也可以在两个 `application.properties` 中直接修改 `spring.datasource.username/password`。

## 局域网共享（同一 WiFi）

- 后端两个 Spring Boot 服务默认监听所有网卡，同一局域网可直接访问 `http://你的IPv4:8091` 和 `http://你的IPv4:8092`。
- 如组员打不开，请在 Windows 防火墙中允许 Java 通过，或放行 TCP 端口 `8091、8092`（前端另需 `8080`）。
- 前端 `src/utils/index.js` 已按当前访问主机名自动选择后端地址，同一 WiFi 下访问 `http://你的IPv4:8080` 即可。

> 不同网络（不在同一 WiFi）需要公网穿透或云服务器，当前默认方案仅覆盖本机运行和同局域网访问。

## 主要接口分组

- 药房 8091：`/login`、`/getDrugInfo`、`/getFinishPricePatient`、`/getPricePatientDrug`、`/givePatientDrugs`、`/getGivePricePatient`、`/givePatientDrug`、`/refundPatientDrugs`、`/getTranHistory`
- 门诊 8092：
  - 挂号收费：`/getRegistLevelList`、`/getAllDeptList`、`/getSettleCategory`、`/addRegister`、`/refundMedicalRecord`、`/treatPatient`、`/finishTreat`、`/expenseCharge`、`/expenseRefund`
  - 医生站：`/getWaitPatient`、`/getHomeMedicalRecord`、`/addHomeMedicalRecord`、`/addOutpatientDiagnosis`、`/addCheckRequest`、`/addInspectionRequest`、`/addDisposalRequest`、`/searchDrug`、`/addPrescription`、`/getCheckResults`、`/getInspectionResults`、`/getPatientQuery`
  - 医技：`/getCheckPatient`、`/updataCheckPatient`、`/updateCheckInput`、`/getInspectionPatient`、`/updataInspectionPatient`、`/updateInspectionInput`、`/getDisposalPatient`、`/updataDisposalPatient`、`/updateDisposalInput` 及对应综合查询接口

## 演示账号

| 账号 | 角色 | 密码 |
|---|---|---|
| `挂号` | 挂号收费 | `123` |
| `扁鹊`、`范无病` | 门诊医生 | `123` |
| `检查` | 检查技师 | `123` |
| `检验` | 检验技师 | `123` |
| `处置` | 处置技师 | `123` |
| `药房` | 药房药师 | `123` |
| `root` | 系统管理员（全部菜单） | `123` |

## 常见问题

- **启动报数据库连接失败**：检查 MySQL80 服务是否启动、`his01` 是否已导入、账号密码是否与 `application.properties` 或环境变量一致。
- **8091 / 8092 端口被占用**：关闭旧的 Java 进程后重试，或修改对应模块的 `server.port` 并同步修改前端接口地址。
- **前端登录提示 8091 服务不可用**：确认药房服务窗口已显示启动成功，浏览器访问 `http://localhost:8091/login?username=挂号&password=123` 应有返回。
- **列表为空**：部分列表只查询当天数据，用 `挂号` 账号新建当天挂号后再演示。