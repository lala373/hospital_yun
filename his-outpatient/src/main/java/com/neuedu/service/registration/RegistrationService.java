package com.neuedu.service.registration;

import java.util.List;
import java.util.Map;

import com.neuedu.bean.RestBean;

public interface RegistrationService {
    List<Map<String, Object>> getRegistLevelList();

    List<Map<String, Object>> getAllDeptList();

    List<Map<String, Object>> getSettleCategory();

    String getMaxCaseNumber();

    List<Map<String, Object>> getRegistDoctorList(Map<String, Object> map);

    /** 查询当前时段（可按 noon 指定上午/下午）坐诊的门诊医生 */
    Map<String, Object> getOnDutyDoctors(Map<String, Object> map);

    String addRegister(Map<String, Object> map);

    String getAlreadyRegisterCount(String visitDate, String noon, String employeeId);

    RestBean getRecordRefundPatient(Map<String, Object> map);

    RestBean refundMedicalRecord(Integer id);

    RestBean treatPatient(Integer id);

    RestBean finishTreat(Integer id);
}