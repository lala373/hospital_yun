package com.neuedu.service.medtech;

import java.util.List;
import java.util.Map;

import com.neuedu.bean.RestBean;

/**
 * 检查/检验/处置三套医技业务的通用 Service。
 * type 取值为：检查、检验、处置。
 */
public interface MedTechService {
    RestBean getWaitPatients(String type, Map<String, Object> map);

    Integer getWaitCount(String type, Map<String, Object> map);

    Integer getFinishCount(String type);

    RestBean getFinishPatients(String type, Map<String, Object> map);

    List<Map<String, Object>> getPatientRequestItems(String type, Integer registerId, String state);

    List<Map<String, Object>> getFinishItemsByRegister(String type, Integer registerId);

    List<Map<String, Object>> getDepartments(String type);

    List<Map<String, Object>> getEmployees(String deptmentId);

    RestBean executePatient(String type, Integer id, Integer employeeId);

    RestBean inputResult(String type, Integer id, Integer employeeId, String result);

    RestBean getManageList(String type, Map<String, Object> map);
}