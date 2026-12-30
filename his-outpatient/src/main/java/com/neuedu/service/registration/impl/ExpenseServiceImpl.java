package com.neuedu.service.registration.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.neuedu.bean.RestBean;
import com.neuedu.mapper.CheckRequestMapper;
import com.neuedu.mapper.DisposalRequestMapper;
import com.neuedu.mapper.InspectionRequestMapper;
import com.neuedu.mapper.PrescriptionMapper;
import com.neuedu.mapper.RegisterMapper;
import com.neuedu.service.registration.ExpenseService;

@Service
public class ExpenseServiceImpl implements ExpenseService {
    @Autowired
    private RegisterMapper registerMapper;
    @Autowired
    private CheckRequestMapper checkRequestMapper;
    @Autowired
    private InspectionRequestMapper inspectionRequestMapper;
    @Autowired
    private DisposalRequestMapper disposalRequestMapper;
    @Autowired
    private PrescriptionMapper prescriptionMapper;

    @Override
    public Map<String, Object> searchChargePatient(Map<String, Object> map) {
        return buildPatientRequests(map, "已开立");
    }

    @Override
    public Map<String, Object> searchRefundPatient(Map<String, Object> map) {
        return buildPatientRequests(map, "已缴费");
    }

    @Override
    public Map<String, Object> searchAllPricePatient(Map<String, Object> map) {
        return buildPatientRequests(map, null);
    }

    @Override
    public List<Map<String, Object>> getPendingChargePatients() {
        return registerMapper.getPendingChargePatients();
    }

    private Map<String, Object> buildPatientRequests(Map<String, Object> query, String state) {
        Map<String, Object> result = new HashMap<>();
        Map<String, Object> queryMap = new HashMap<>();
        if (query != null) {
            queryMap.putAll(query);
            Object registerIdValue = query.get("register_id");
            if (registerIdValue != null && registerIdValue.toString().trim().length() > 0) {
                try {
                    queryMap.put("register_id", Integer.valueOf(registerIdValue.toString().trim()));
                } catch (NumberFormatException e) {
                    queryMap.remove("register_id");
                }
            }
        }
        List<Map<String, Object>> registers = registerMapper.getRegisterByProperty(queryMap);
        if (registers == null || registers.isEmpty()) {
            result.put("registMap", new HashMap<String, Object>());
            result.put("requestList", new ArrayList<Map<String, Object>>());
            return result;
        }
        Map<String, Object> register = registers.get(0);
        result.put("registMap", register);
        int registerId = toInt(register.get("id"));
        List<Map<String, Object>> requestList = new ArrayList<>();

        Map<String, Object> checkQuery = new HashMap<>();
        checkQuery.put("register_id", registerId);
        if (state != null) {
            checkQuery.put("state", state);
        }
        requestList.addAll(checkRequestMapper.getCheckRequestAndTechnology(checkQuery));

        Map<String, Object> inspectionQuery = new HashMap<>();
        inspectionQuery.put("register_id", registerId);
        if (state != null) {
            inspectionQuery.put("state", state);
        }
        requestList.addAll(inspectionRequestMapper.getInspectionRequestAndTechnology(inspectionQuery));

        Map<String, Object> disposalQuery = new HashMap<>();
        disposalQuery.put("register_id", registerId);
        if (state != null) {
            disposalQuery.put("state", state);
        }
        requestList.addAll(disposalRequestMapper.getDisposalRequestAndTechnology(disposalQuery));

        Map<String, Object> prescriptionQuery = new HashMap<>();
        prescriptionQuery.put("register_id", registerId);
        if (state != null) {
            prescriptionQuery.put("drug_state", state);
        }
        requestList.addAll(prescriptionMapper.getPrescriptionRequestAndDrug(prescriptionQuery));

        result.put("requestList", requestList);
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RestBean expenseCharge(List<Map<String, Object>> items) {
        return changeState(items, "已缴费", "缴费成功");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RestBean expenseRefund(List<Map<String, Object>> items) {
        return changeState(items, "已退费", "退费成功");
    }

    private RestBean changeState(List<Map<String, Object>> items, String targetState, String successMsg) {
        RestBean rest = new RestBean();
        if (items == null || items.isEmpty()) {
            rest.setMsg("请选择需要操作的项目");
            rest.setStatus("warning");
            return rest;
        }
        int affected = 0;
        for (Map<String, Object> item : items) {
            Integer id = toNullableInt(item.get("id"));
            String type = item.get("item_type") == null ? "" : item.get("item_type").toString();
            if (id == null) {
                throw new IllegalArgumentException("项目 id 不能为空");
            }
            int rows;
            if ("检查".equals(type)) {
                rows = checkRequestMapper.updateStateById(id, targetState);
            } else if ("检验".equals(type)) {
                rows = inspectionRequestMapper.updateStateById(id, targetState);
            } else if ("处置".equals(type)) {
                rows = disposalRequestMapper.updateStateById(id, targetState);
            } else if ("药品".equals(type)) {
                rows = prescriptionMapper.updateStateById(id, targetState);
            } else {
                throw new IllegalArgumentException("不支持的项目类型：" + type);
            }
            if (rows <= 0) {
                throw new IllegalArgumentException("项目不存在或状态更新失败：" + type + " #" + id);
            }
            affected += rows;
        }
        rest.setMsg(successMsg);
        rest.setStatus("success");
        rest.setTotalCount(affected);
        return rest;
    }

    private int toInt(Object value) {
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        return Integer.parseInt(String.valueOf(value));
    }

    private Integer toNullableInt(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        String text = value.toString().trim();
        if (text.length() == 0) {
            return null;
        }
        return Integer.valueOf(text);
    }
}