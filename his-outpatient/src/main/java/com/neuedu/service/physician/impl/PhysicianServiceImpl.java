package com.neuedu.service.physician.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.neuedu.bean.RestBean;
import com.neuedu.mapper.CheckRequestMapper;
import com.neuedu.mapper.DiseaseMapper;
import com.neuedu.mapper.DisposalRequestMapper;
import com.neuedu.mapper.DrugInfoMapper;
import com.neuedu.mapper.InspectionRequestMapper;
import com.neuedu.mapper.MedicalRecordMapper;
import com.neuedu.mapper.MedicalTechnologyMapper;
import com.neuedu.mapper.PrescriptionMapper;
import com.neuedu.mapper.RegisterMapper;
import com.neuedu.service.physician.PhysicianService;
import com.neuedu.util.PageUtil;

@Service
public class PhysicianServiceImpl implements PhysicianService {
    @Autowired
    private RegisterMapper registerMapper;
    @Autowired
    private DiseaseMapper diseaseMapper;
    @Autowired
    private MedicalRecordMapper medicalRecordMapper;
    @Autowired
    private MedicalTechnologyMapper medicalTechnologyMapper;
    @Autowired
    private CheckRequestMapper checkRequestMapper;
    @Autowired
    private InspectionRequestMapper inspectionRequestMapper;
    @Autowired
    private DisposalRequestMapper disposalRequestMapper;
    @Autowired
    private PrescriptionMapper prescriptionMapper;
    @Autowired
    private DrugInfoMapper drugInfoMapper;

    @Override
    public RestBean getWaitPatient(Map<String, Object> map) {
        PageUtil.objectToInt(map);
        RestBean rest = new RestBean();
        Integer employeeId = PageUtil.nullableInt(map.get("employee_id"));
        String caseNumber = str(map.get("case_number"));
        String realName = str(map.get("real_name"));
        Integer pageNumber = (Integer) map.get("nowPageNumber");
        Integer pageSize = (Integer) map.get("pageSize");
        rest.setList(registerMapper.getPatientByState(employeeId, caseNumber, realName,
                pageNumber, pageSize, "1"));
        rest.setTotalCount(registerMapper.getPatientByStateCount(employeeId, caseNumber, realName, "1"));
        return rest;
    }

    @Override
    public Integer getWaitPatientCount(Integer employeeId) {
        return registerMapper.getPatientByStateCount(employeeId, null, null, "1");
    }

    @Override
    public Integer getFinishPatientCount(Integer employeeId) {
        return registerMapper.getPatientByStateCount(employeeId, null, null, "4");
    }

    @Override
    public RestBean getCheckedPatient(Map<String, Object> map) {
        PageUtil.objectToInt(map);
        RestBean rest = new RestBean();
        Integer employeeId = PageUtil.nullableInt(map.get("employee_id"));
        String caseNumber = str(map.get("case_number"));
        String realName = str(map.get("real_name"));
        Integer pageNumber = (Integer) map.get("nowPageNumber");
        Integer pageSize = (Integer) map.get("pageSize");
        rest.setList(registerMapper.getPatientByState(employeeId, caseNumber, realName,
                pageNumber, pageSize, "2"));
        rest.setTotalCount(registerMapper.getPatientByStateCount(employeeId, caseNumber, realName, "2"));
        return rest;
    }

    @Override
    public RestBean getPatientQuery(Map<String, Object> map) {
        PageUtil.objectToInt(map);
        Integer employeeId = PageUtil.nullableInt(map.get("employee_id"));
        map.put("employee_id", employeeId);
        RestBean rest = new RestBean();
        rest.setList(registerMapper.getPatientQuery(map));
        rest.setTotalCount(registerMapper.getPatientQueryCount(map));
        return rest;
    }

    @Override
    public List<Map<String, Object>> getDisease(Map<String, Object> map) {
        return diseaseMapper.searchDisease(map);
    }

    @Override
    public Map<String, Object> getHomeMedicalRecord(Integer registerId) {
        Map<String, Object> result = new HashMap<>();
        if (registerId == null) {
            return result;
        }
        Map<String, Object> record = medicalRecordMapper.getMedicalRecordByRegisterId(registerId);
        if (record == null) {
            return result;
        }
        List<Map<String, Object>> diseases = medicalRecordMapper.getDiseasesByMedicalRecordId(toInt(record.get("id")));
        record.put("diseases", diseases);
        StringBuilder names = new StringBuilder();
        for (int i = 0; i < diseases.size(); i++) {
            if (i > 0) {
                names.append("、");
            }
            names.append(diseases.get(i).get("disease_name"));
        }
        record.put("disease_names", names.toString());
        result.putAll(record);
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RestBean addHomeMedicalRecord(Map<String, Object> map) {
        RestBean rest = new RestBean();
        Integer registerId = PageUtil.nullableInt(map.get("register_id"));
        if (registerId == null) {
            rest.setMsg("缺少挂号 id，无法保存病历");
            rest.setStatus("error");
            return rest;
        }
        Map<String, Object> param = new HashMap<>();
        param.put("register_id", registerId);
        param.put("readme", str(map.get("readme")));
        param.put("present", str(map.get("present")));
        param.put("present_treat", str(map.get("present_treat")));
        param.put("history", str(map.get("history")));
        param.put("allergy", str(map.get("allergy")));
        param.put("physique", str(map.get("physique")));
        param.put("proposal", str(map.get("proposal")));
        param.put("careful", str(map.get("careful")));

        Integer medicalRecordId;
        int existing = medicalRecordMapper.countByRegisterId(registerId);
        if (existing > 0) {
            medicalRecordMapper.updateHomeMedicalRecord(param);
            Map<String, Object> record = medicalRecordMapper.getMedicalRecordByRegisterId(registerId);
            medicalRecordId = toInt(record.get("id"));
            medicalRecordMapper.deleteDiseaseByMedicalRecordId(medicalRecordId);
        } else {
            medicalRecordMapper.addHomeMedicalRecord(param);
            medicalRecordId = toInt(param.get("id"));
        }

        List<Integer> diseaseIds = extractIds(map, new String[]{"disease_ids", "diseaseIds"}, "[id]");
        for (Integer diseaseId : diseaseIds) {
            Map<String, Object> relation = new HashMap<>();
            relation.put("medical_record_id", medicalRecordId);
            relation.put("disease_id", diseaseId);
            medicalRecordMapper.addMedicalRecordDisease(relation);
        }
        rest.setMsg("保存成功");
        rest.setStatus("success");
        rest.setTotalCount(medicalRecordId == null ? 0 : medicalRecordId);
        return rest;
    }

    @Override
    public RestBean updateOutpatientDiagnosis(Map<String, Object> map) {
        RestBean rest = new RestBean();
        Integer registerId = PageUtil.nullableInt(map.get("register_id"));
        if (registerId == null) {
            rest.setMsg("缺少挂号 id");
            rest.setStatus("error");
            return rest;
        }
        if (medicalRecordMapper.countByRegisterId(registerId) <= 0) {
            rest.setMsg("请先保存病历首页");
            rest.setStatus("warning");
            return rest;
        }
        Map<String, Object> param = new HashMap<>();
        param.put("register_id", registerId);
        param.put("diagnosis", str(map.get("diagnosis")));
        param.put("cure", str(map.get("cure")));
        medicalRecordMapper.updateByRegisterid(param);
        rest.setMsg("保存成功");
        rest.setStatus("success");
        return rest;
    }

    @Override
    public List<Map<String, Object>> getPhysicianTechnology(String type, Map<String, Object> map) {
        Map<String, Object> query = new HashMap<>();
        query.put("tech_type", type);
        query.put("tech_code", str(map.get("tech_code")));
        query.put("tech_name", str(map.get("tech_name")));
        return medicalTechnologyMapper.searchTechnology(query);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RestBean addCheckRequest(Map<String, Object> base, List<Integer> techIds) {
        return addTechnologyRequests("检查", base, techIds);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RestBean addInspectionRequest(Map<String, Object> base, List<Integer> techIds) {
        return addTechnologyRequests("检验", base, techIds);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RestBean addDisposalRequest(Map<String, Object> base, List<Integer> techIds) {
        return addTechnologyRequests("处置", base, techIds);
    }

    private RestBean addTechnologyRequests(String type, Map<String, Object> base, List<Integer> techIds) {
        RestBean rest = new RestBean();
        Integer registerId = PageUtil.nullableInt(base.get("register_id"));
        if (registerId == null) {
            rest.setMsg("缺少挂号 id");
            rest.setStatus("error");
            return rest;
        }
        if (techIds == null || techIds.isEmpty()) {
            rest.setMsg("请选择" + type + "项目");
            rest.setStatus("warning");
            return rest;
        }
        for (Integer techId : techIds) {
            Map<String, Object> param = new HashMap<>();
            param.put("register_id", registerId);
            param.put("medical_technology_id", techId);
            if ("检查".equals(type)) {
                param.put("check_info", str(base.get("check_info")));
                param.put("check_position", str(base.get("check_position")));
                param.put("check_remark", str(base.get("check_remark")));
                checkRequestMapper.addCheckRequest(param);
            } else if ("检验".equals(type)) {
                param.put("inspection_info", str(base.get("inspection_info")));
                param.put("inspection_position", str(base.get("inspection_position")));
                param.put("inspection_remark", str(base.get("inspection_remark")));
                inspectionRequestMapper.addInspectionRequest(param);
            } else {
                param.put("disposal_info", str(base.get("disposal_info")));
                param.put("disposal_position", str(base.get("disposal_position")));
                param.put("disposal_remark", str(base.get("disposal_remark")));
                disposalRequestMapper.addDisposalRequest(param);
            }
        }
        rest.setMsg("保存成功");
        rest.setStatus("success");
        rest.setTotalCount(techIds.size());
        return rest;
    }

    @Override
    public List<Map<String, Object>> searchDrug(Map<String, Object> map) {
        Map<String, Object> query = new HashMap<>(map);
        query.put("nowPageNumber", 1);
        query.put("pageSize", 30);
        return drugInfoMapper.searchPageDrug(query);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RestBean addPrescription(List<Map<String, Object>> items) {
        RestBean rest = new RestBean();
        if (items == null || items.isEmpty()) {
            rest.setMsg("请选择需要开立的药品");
            rest.setStatus("warning");
            return rest;
        }
        for (Map<String, Object> item : items) {
            Integer registerId = PageUtil.nullableInt(item.get("register_id"));
            Integer drugId = PageUtil.nullableInt(item.get("drug_id"));
            Integer number = PageUtil.nullableInt(item.get("drug_number"));
            if (registerId == null || drugId == null) {
                throw new IllegalArgumentException("处方缺少挂号 id 或药品 id");
            }
            if (number == null || number <= 0) {
                throw new IllegalArgumentException("药品数量必须为正整数");
            }
            Map<String, Object> param = new HashMap<>();
            param.put("register_id", registerId);
            param.put("drug_id", drugId);
            param.put("drug_usage", str(item.get("drug_usage")));
            param.put("drug_number", number);
            prescriptionMapper.insertPrescription(param);
        }
        rest.setMsg("开立处方成功");
        rest.setStatus("success");
        rest.setTotalCount(items.size());
        return rest;
    }

    @Override
    public List<Map<String, Object>> getCheckResults(Integer registerId) {
        return registerId == null ? new ArrayList<>() : checkRequestMapper.getCheckResultsByRegisterId(registerId);
    }

    @Override
    public List<Map<String, Object>> getInspectionResults(Integer registerId) {
        return registerId == null ? new ArrayList<>() : inspectionRequestMapper.getInspectionResultsByRegisterId(registerId);
    }

    @Override
    public List<Map<String, Object>> getPatientItems(Integer registerId, String type) {
        if (registerId == null) {
            return new ArrayList<>();
        }
        Map<String, Object> query = new HashMap<>();
        query.put("register_id", registerId);
        if ("检查".equals(type)) {
            return checkRequestMapper.getCheckRequestAndTechnology(query);
        }
        if ("检验".equals(type)) {
            return inspectionRequestMapper.getInspectionRequestAndTechnology(query);
        }
        if ("处置".equals(type)) {
            return disposalRequestMapper.getDisposalRequestAndTechnology(query);
        }
        if ("药品".equals(type)) {
            return prescriptionMapper.getPrescriptionRequestAndDrug(query);
        }
        List<Map<String, Object>> all = new ArrayList<>();
        all.addAll(checkRequestMapper.getCheckRequestAndTechnology(query));
        all.addAll(inspectionRequestMapper.getInspectionRequestAndTechnology(query));
        all.addAll(disposalRequestMapper.getDisposalRequestAndTechnology(query));
        all.addAll(prescriptionMapper.getPrescriptionRequestAndDrug(query));
        return all;
    }

    /**
     * 从表单 Map 中提取疾病/项目 id：支持 disease_ids=1,2、数组以及 disease_xxx[id]=1 形式。
     */
    private List<Integer> extractIds(Map<String, Object> map, String[] listKeys, String suffix) {
        Set<Integer> ids = new LinkedHashSet<>();
        for (String listKey : listKeys) {
            addIdsFromValue(ids, map.get(listKey));
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key != null && key.toLowerCase().endsWith(suffix.toLowerCase())) {
                addIdsFromValue(ids, entry.getValue());
            }
        }
        return new ArrayList<>(ids);
    }

    private void addIdsFromValue(Set<Integer> ids, Object value) {
        if (value == null) {
            return;
        }
        if (value instanceof Object[]) {
            for (Object item : (Object[]) value) {
                addIdsFromValue(ids, item);
            }
            return;
        }
        if (value instanceof Iterable) {
            for (Object item : (Iterable<?>) value) {
                addIdsFromValue(ids, item);
            }
            return;
        }
        String text = value.toString().trim();
        if (text.length() == 0) {
            return;
        }
        String[] parts = text.split("[,，]");
        for (String part : parts) {
            String p = part.trim();
            if (p.length() == 0) {
                continue;
            }
            try {
                ids.add(Integer.valueOf(p));
            } catch (Exception ignored) {
                // 忽略非数字内容
            }
        }
    }

    private String str(Object value) {
        if (value == null) {
            return null;
        }
        String text = value.toString().trim();
        return text.length() == 0 ? null : text;
    }

    private int toInt(Object value) {
        if (value == null) {
            return 0;
        }
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        try {
            return Integer.parseInt(value.toString());
        } catch (Exception e) {
            return 0;
        }
    }
}