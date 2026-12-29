package com.neuedu.service.medtech.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.neuedu.bean.RestBean;
import com.neuedu.mapper.CheckRequestMapper;
import com.neuedu.mapper.DepartmentMapper;
import com.neuedu.mapper.DisposalRequestMapper;
import com.neuedu.mapper.EmployeeMapper;
import com.neuedu.mapper.InspectionRequestMapper;
import com.neuedu.service.medtech.MedTechService;
import com.neuedu.util.PageUtil;

@Service
public class MedTechServiceImpl implements MedTechService {
    @Autowired
    private CheckRequestMapper checkRequestMapper;
    @Autowired
    private InspectionRequestMapper inspectionRequestMapper;
    @Autowired
    private DisposalRequestMapper disposalRequestMapper;
    @Autowired
    private DepartmentMapper departmentMapper;
    @Autowired
    private EmployeeMapper employeeMapper;

    @Override
    public RestBean getWaitPatients(String type, Map<String, Object> map) {
        PageUtil.objectToInt(map);
        String caseNumber = str(map.get("case_number"));
        String realName = str(map.get("real_name"));
        Integer pageNumber = (Integer) map.get("nowPageNumber");
        Integer pageSize = (Integer) map.get("pageSize");
        RestBean rest = new RestBean();
        if ("检查".equals(type)) {
            rest.setList(checkRequestMapper.getWaitCheck(caseNumber, realName, pageNumber, pageSize));
            rest.setTotalCount(checkRequestMapper.getWaitCheckCount(caseNumber, realName));
        } else if ("检验".equals(type)) {
            rest.setList(inspectionRequestMapper.getWaitInspection(caseNumber, realName, pageNumber, pageSize));
            rest.setTotalCount(inspectionRequestMapper.getWaitInspectionCount(caseNumber, realName));
        } else {
            rest.setList(disposalRequestMapper.getWaitDisposal(caseNumber, realName, pageNumber, pageSize));
            rest.setTotalCount(disposalRequestMapper.getWaitDisposalCount(caseNumber, realName));
        }
        return rest;
    }

    @Override
    public Integer getWaitCount(String type, Map<String, Object> map) {
        String caseNumber = str(map.get("case_number"));
        String realName = str(map.get("real_name"));
        if ("检查".equals(type)) {
            return checkRequestMapper.getWaitCheckCount(caseNumber, realName);
        } else if ("检验".equals(type)) {
            return inspectionRequestMapper.getWaitInspectionCount(caseNumber, realName);
        }
        return disposalRequestMapper.getWaitDisposalCount(caseNumber, realName);
    }

    @Override
    public Integer getFinishCount(String type) {
        if ("检查".equals(type)) {
            return checkRequestMapper.getFinishCheckCount();
        } else if ("检验".equals(type)) {
            return inspectionRequestMapper.getFinishInspectionCount();
        }
        return disposalRequestMapper.getFinishDisposalCount();
    }

    @Override
    public RestBean getFinishPatients(String type, Map<String, Object> map) {
        PageUtil.objectToInt(map);
        String caseNumber = str(map.get("case_number"));
        String realName = str(map.get("real_name"));
        Integer pageNumber = (Integer) map.get("nowPageNumber");
        Integer pageSize = (Integer) map.get("pageSize");
        RestBean rest = new RestBean();
        if ("检查".equals(type)) {
            rest.setList(checkRequestMapper.getFinishCheck(caseNumber, realName, pageNumber, pageSize));
            rest.setTotalCount(checkRequestMapper.getFinishCheckCountNumber(caseNumber, realName));
        } else if ("检验".equals(type)) {
            rest.setList(inspectionRequestMapper.getFinishInspection(caseNumber, realName, pageNumber, pageSize));
            rest.setTotalCount(inspectionRequestMapper.getFinishInspectionCountNumber(caseNumber, realName));
        } else {
            rest.setList(disposalRequestMapper.getFinishDisposal(caseNumber, realName, pageNumber, pageSize));
            rest.setTotalCount(disposalRequestMapper.getFinishDisposalCountNumber(caseNumber, realName));
        }
        return rest;
    }

    @Override
    public List<Map<String, Object>> getPatientRequestItems(String type, Integer registerId, String state) {
        Map<String, Object> query = new HashMap<>();
        query.put("register_id", registerId);
        if (state != null && state.length() > 0) {
            query.put("state", state);
        }
        if ("检查".equals(type)) {
            return checkRequestMapper.getCheckRequestAndTechnology(query);
        } else if ("检验".equals(type)) {
            return inspectionRequestMapper.getInspectionRequestAndTechnology(query);
        }
        return disposalRequestMapper.getDisposalRequestAndTechnology(query);
    }

    @Override
    public List<Map<String, Object>> getFinishItemsByRegister(String type, Integer registerId) {
        String id = registerId == null ? null : String.valueOf(registerId);
        if ("检查".equals(type)) {
            return checkRequestMapper.getFinishCheckByRegistid(id);
        } else if ("检验".equals(type)) {
            return inspectionRequestMapper.getFinishInspectionByRegistid(id);
        }
        return disposalRequestMapper.getFinishDisposalByRegistid(id);
    }

    @Override
    public List<Map<String, Object>> getDepartments(String type) {
        return departmentMapper.getDeptmentByType(type);
    }

    @Override
    public List<Map<String, Object>> getEmployees(String deptmentId) {
        return employeeMapper.getEmployeeByDeptid(deptmentId);
    }

    @Override
    public RestBean executePatient(String type, Integer id, Integer employeeId) {
        RestBean rest = new RestBean();
        if (id == null) {
            rest.setMsg("缺少申请单 id");
            rest.setStatus("error");
            return rest;
        }
        if (employeeId == null) {
            rest.setMsg("请选择执行医生");
            rest.setStatus("warning");
            return rest;
        }
        Map<String, Object> param = new HashMap<>();
        param.put("id", id);
        param.put("employee_id", employeeId);
        int rows;
        if ("检查".equals(type)) {
            param.put("check_employee_id", employeeId);
            rows = checkRequestMapper.updataCheckPatient(param);
        } else if ("检验".equals(type)) {
            param.put("inspection_employee_id", employeeId);
            rows = inspectionRequestMapper.updataInspectionPatient(param);
        } else {
            param.put("disposal_employee_id", employeeId);
            rows = disposalRequestMapper.updataDisposalPatient(param);
        }
        rest.setMsg(rows > 0 ? "执行成功" : "执行失败");
        rest.setStatus(rows > 0 ? "success" : "error");
        return rest;
    }

    @Override
    public RestBean inputResult(String type, Integer id, Integer employeeId, String result) {
        RestBean rest = new RestBean();
        if (id == null) {
            rest.setMsg("缺少申请单 id");
            rest.setStatus("error");
            return rest;
        }
        if (result == null || result.trim().length() == 0) {
            rest.setMsg("请填写结果内容");
            rest.setStatus("warning");
            return rest;
        }
        if (employeeId == null) {
            rest.setMsg("请选择录入人员");
            rest.setStatus("warning");
            return rest;
        }
        Map<String, Object> param = new HashMap<>();
        param.put("id", id);
        param.put("employee_id", employeeId);
        param.put("result", result.trim());
        int rows;
        if ("检查".equals(type)) {
            param.put("check_result", result.trim());
            rows = checkRequestMapper.updateCheckInput(param);
        } else if ("检验".equals(type)) {
            param.put("inspection_result", result.trim());
            rows = inspectionRequestMapper.updateInspectionInput(param);
        } else {
            param.put("disposal_result", result.trim());
            rows = disposalRequestMapper.updateDisposalInput(param);
        }
        rest.setMsg(rows > 0 ? "结果录入成功" : "结果录入失败");
        rest.setStatus(rows > 0 ? "success" : "error");
        return rest;
    }

    @Override
    public RestBean getManageList(String type, Map<String, Object> map) {
        PageUtil.objectToInt(map);
        RestBean rest = new RestBean();
        if ("检查".equals(type)) {
            rest.setList(checkRequestMapper.getCheckManageList(map));
            rest.setTotalCount(checkRequestMapper.getCheckManageCount(map));
        } else if ("检验".equals(type)) {
            rest.setList(inspectionRequestMapper.getInspectionManageList(map));
            rest.setTotalCount(inspectionRequestMapper.getInspectionManageCount(map));
        } else {
            rest.setList(disposalRequestMapper.getDisposalManageList(map));
            rest.setTotalCount(disposalRequestMapper.getDisposalManageCount(map));
        }
        return rest;
    }

    private String str(Object value) {
        if (value == null) {
            return null;
        }
        String text = value.toString().trim();
        return text.length() == 0 ? null : text;
    }
}