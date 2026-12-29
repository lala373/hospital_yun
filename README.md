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

## 数据库配置

数据库默认库名为 `his01`，连接配置位于：

- `his-drugstore/src/main/resources/application.properties`
- `his-outpatient/src/main/resources/application.properties`

默认连接：`127.0.0.1:3306/his01`，账号 `root`，本地演示密码 `123456`。如本机环境不同请修改配置。

## 构建与启动

```powershell
# 在仓库根目录执行
mvn -DskipTests package

# 药房服务 8091
java -jar his-drugstore\target\his-drugstore-0.0.1-SNAPSHOT.jar

# 门诊服务 8092（另开终端）
java -jar his-outpatient\target\his-outpatient-0.0.1-SNAPSHOT.jar
```

也可以在 IntelliJ IDEA 中分别运行 `DrugStoreApplication` 与 `OutPatientApplication`。

## 主要接口分组

- 药房 8091：`/login`、`/getDrugInfo`、`/getFinishPricePatient`、`/getPricePatientDrug`、`/givePatientDrugs`、`/getGivePricePatient`、`/givePatientDrug`、`/refundPatientDrugs`、`/getTranHistory`
- 门诊 8092：
  - 挂号收费：`/getRegistLevelList`、`/getAllDeptList`、`/getSettleCategory`、`/addRegister`、`/refundMedicalRecord`、`/treatPatient`、`/finishTreat`、`/expenseCharge`、`/expenseRefund`
  - 医生站：`/getWaitPatient`、`/getHomeMedicalRecord`、`/addHomeMedicalRecord`、`/addOutpatientDiagnosis`、`/addCheckRequest`、`/addInspectionRequest`、`/addDisposalRequest`、`/searchDrug`、`/addPrescription`、`/getCheckResults`、`/getInspectionResults`、`/getPatientQuery`
  - 医技：`/getCheckPatient`、`/updataCheckPatient`、`/updateCheckInput`、`/getInspectionPatient`、`/updataInspectionPatient`、`/updateInspectionInput`、`/getDisposalPatient`、`/updataDisposalPatient`、`/updateDisposalInput` 及对应综合查询接口
