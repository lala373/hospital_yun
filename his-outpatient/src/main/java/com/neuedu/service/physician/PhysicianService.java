package com.neuedu.service.physician;

import java.util.List;
import java.util.Map;

import com.neuedu.bean.RestBean;

public interface PhysicianService {
    RestBean getWaitPatient(Map<String, Object> map);

    Integer getWaitPatientCount(Integer employeeId);

    Integer getFinishPatientCount(Integer employeeId);

    RestBean getCheckedPatient(Map<String, Object> map);

    RestBean getPatientQuery(Map<String, Object> map);

    List<Map<String, Object>> getDisease(Map<String, Object> map);

    Map<String, Object> getHomeMedicalRecord(Integer registerId);

    RestBean addHomeMedicalRecord(Map<String, Object> map);

    RestBean updateOutpatientDiagnosis(Map<String, Object> map);

    List<Map<String, Object>> getPhysicianTechnology(String type, Map<String, Object> map);

    RestBean addCheckRequest(Map<String, Object> base, List<Integer> techIds);

    RestBean addInspectionRequest(Map<String, Object> base, List<Integer> techIds);

    RestBean addDisposalRequest(Map<String, Object> base, List<Integer> techIds);

    List<Map<String, Object>> searchDrug(Map<String, Object> map);

    RestBean addPrescription(List<Map<String, Object>> items);

    List<Map<String, Object>> getCheckResults(Integer registerId);

    List<Map<String, Object>> getInspectionResults(Integer registerId);

    List<Map<String, Object>> getPatientItems(Integer registerId, String type);
}