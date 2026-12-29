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

    String addRegister(Map<String, Object> map);

    String getAlreadyRegisterCount(String visitDate, String noon, String employeeId);

    RestBean getRecordRefundPatient(Map<String, Object> map);

    RestBean refundMedicalRecord(Integer id);

    RestBean treatPatient(Integer id);

    RestBean finishTreat(Integer id);
}