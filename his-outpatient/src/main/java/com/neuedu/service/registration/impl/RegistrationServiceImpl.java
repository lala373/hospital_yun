package com.neuedu.service.registration.impl;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.neuedu.bean.RestBean;
import com.neuedu.mapper.DepartmentMapper;
import com.neuedu.mapper.EmployeeMapper;
import com.neuedu.mapper.RegistLevelMapper;
import com.neuedu.mapper.RegisterMapper;
import com.neuedu.mapper.SettleCategoryMapper;
import com.neuedu.service.registration.RegistrationService;
import com.neuedu.util.PageUtil;

@Service
public class RegistrationServiceImpl implements RegistrationService {
    @Autowired
    private DepartmentMapper departmentMapper;
    @Autowired
    private RegistLevelMapper registLevelMapper;
    @Autowired
    private SettleCategoryMapper settleCategoryMapper;
    @Autowired
    private EmployeeMapper employeeMapper;
    @Autowired
    private RegisterMapper registerMapper;

    @Override
    public List<Map<String, Object>> getRegistLevelList() {
        return registLevelMapper.getRegistLevelList();
    }

    @Override
    public List<Map<String, Object>> getAllDeptList() {
        return departmentMapper.getAllDeptList();
    }

    @Override
    public List<Map<String, Object>> getSettleCategory() {
        return settleCategoryMapper.getSettleCategory();
    }

    @Override
    public String getMaxCaseNumber() {
        return registerMapper.getMaxCaseNumber();
    }

    @Override
    public List<Map<String, Object>> getRegistDoctorList(Map<String, Object> map) {
        String deptmentId = str(map.get("deptment_id"));
        String registLevelId = str(map.get("regist_level_id"));
        if (deptmentId == null || registLevelId == null) {
            return new ArrayList<>();
        }
        String noon = str(map.get("noon"));
        Calendar calendar = Calendar.getInstance();
        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK) - 1; // 0=星期日
        if (noon == null) {
            noon = calendar.get(Calendar.HOUR_OF_DAY) < 12 ? "上午" : "下午";
        }
        int ruleIndex = dayOfWeek * 2 + ("上午".equals(noon) ? 0 : 1);
        List<Map<String, Object>> doctors = employeeMapper.getRegistDoctorList(deptmentId, registLevelId);
        List<Map<String, Object>> result = new ArrayList<>();
        for (Map<String, Object> doctor : doctors) {
            String weekRule = str(doctor.get("week_rule"));
            if (weekRule != null && weekRule.length() > ruleIndex && weekRule.charAt(ruleIndex) == '1') {
                result.add(doctor);
            }
        }
        return result;
    }

    @Override
    public Map<String, Object> getOnDutyDoctors(Map<String, Object> map) {
        Calendar calendar = Calendar.getInstance();
        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK) - 1; // 0=星期日
        String[] weekdays = {"星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六"};
        String currentNoon = calendar.get(Calendar.HOUR_OF_DAY) < 12 ? "上午" : "下午";
        String requestedNoon = map == null ? null : str(map.get("noon"));
        String noon = ("上午".equals(requestedNoon) || "下午".equals(requestedNoon)) ? requestedNoon : currentNoon;

        List<Map<String, Object>> allDoctors = employeeMapper.getOutpatientDoctorList();
        List<Map<String, Object>> onDutyDoctors = new ArrayList<>();
        int morningCount = 0;
        int afternoonCount = 0;
        int morningIndex = dayOfWeek * 2;
        int afternoonIndex = morningIndex + 1;
        for (Map<String, Object> doctor : allDoctors) {
            String weekRule = str(doctor.get("week_rule"));
            boolean morning = weekRule != null && weekRule.length() > morningIndex
                    && weekRule.charAt(morningIndex) == '1';
            boolean afternoon = weekRule != null && weekRule.length() > afternoonIndex
                    && weekRule.charAt(afternoonIndex) == '1';
            if (morning) {
                morningCount++;
            }
            if (afternoon) {
                afternoonCount++;
            }
            boolean onDuty = "上午".equals(noon) ? morning : afternoon;
            if (onDuty) {
                Map<String, Object> item = new HashMap<>(doctor);
                item.put("duty_slot", noon);
                if (item.get("rule_name") == null || item.get("rule_name").toString().trim().length() == 0) {
                    item.put("rule_name", "未配置排班");
                }
                onDutyDoctors.add(item);
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("date", new SimpleDateFormat("yyyy-MM-dd").format(calendar.getTime()));
        result.put("weekday", weekdays[dayOfWeek]);
        result.put("dayOfWeek", dayOfWeek);
        result.put("currentNoon", currentNoon);
        result.put("noon", noon);
        result.put("filter", requestedNoon == null ? "current" : requestedNoon);
        result.put("morningCount", morningCount);
        result.put("afternoonCount", afternoonCount);
        result.put("total", onDutyDoctors.size());
        result.put("doctors", onDutyDoctors);
        result.put("updatedAt", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(calendar.getTime()));
        return result;
    }

    @Override
    public String addRegister(Map<String, Object> map) {
        String realName = str(map.get("real_name"));
        String deptmentId = str(map.get("deptment_id"));
        String employeeId = str(map.get("employee_id"));
        String registLevelId = str(map.get("regist_level_id"));
        if (realName == null || deptmentId == null || employeeId == null || registLevelId == null) {
            return "添加失败，请完善患者姓名、科室、医生和号别";
        }
        String caseNumber = str(map.get("case_number"));
        if (caseNumber == null) {
            caseNumber = nextCaseNumber();
        }
        String gender = str(map.get("gender"));
        String noon = str(map.get("noon"));
        if (noon == null) {
            noon = "上午";
        }
        Integer deptId = PageUtil.nullableInt(deptmentId);
        Integer empId = PageUtil.nullableInt(employeeId);
        Integer levelId = PageUtil.nullableInt(registLevelId);
        if (deptId == null || empId == null || levelId == null) {
            return "添加失败，科室/医生/号别参数不正确";
        }
        BigDecimal registMoney = null;
        String moneyText = str(map.get("regist_money"));
        if (moneyText != null) {
            try {
                registMoney = new BigDecimal(moneyText);
            } catch (Exception e) {
                return "添加失败，挂号金额格式不正确";
            }
        }
        Integer age = PageUtil.nullableInt(map.get("age"));
        Integer settleCategoryId = PageUtil.nullableInt(map.get("settle_category_id"));
        String birthday = str(map.get("birthday"));
        String isBookRaw = str(map.get("is_book"));
        String isBook = ("是".equals(isBookRaw) || "要".equals(isBookRaw) || "true".equalsIgnoreCase(isBookRaw)
                || "1".equals(isBookRaw)) ? "要" : "否";
        String registMethod = str(map.get("regist_method"));
        if (registMethod == null) {
            registMethod = "现金";
        }

        Map<String, Object> param = new HashMap<>();
        param.put("case_number", caseNumber);
        param.put("real_name", realName);
        param.put("gender", gender);
        param.put("card_number", str(map.get("card_number")));
        param.put("birthday", birthday);
        param.put("age", age);
        param.put("age_type", str(map.get("age_type")));
        param.put("home_address", str(map.get("home_address")));
        param.put("visit_date", new Timestamp(System.currentTimeMillis()));
        param.put("noon", noon);
        param.put("deptment_id", deptId);
        param.put("employee_id", empId);
        param.put("regist_level_id", levelId);
        param.put("settle_category_id", settleCategoryId);
        param.put("is_book", isBook);
        param.put("regist_method", registMethod);
        param.put("visit_state", 1);
        param.put("regist_money", registMoney);
        int rows = registerMapper.addRegister(param);
        return rows > 0 ? "添加成功" : "添加失败";
    }

    private String nextCaseNumber() {
        String max = registerMapper.getMaxCaseNumber();
        if (max == null || max.trim().length() == 0) {
            return "1000001";
        }
        try {
            return String.valueOf(Long.parseLong(max.trim()) + 1);
        } catch (Exception e) {
            return String.valueOf(System.currentTimeMillis()).substring(5);
        }
    }

    @Override
    public String getAlreadyRegisterCount(String visitDate, String noon, String employeeId) {
        if (visitDate == null || visitDate.trim().length() == 0) {
            visitDate = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        }
        if (noon == null) {
            noon = "上午";
        }
        String count = registerMapper.getAlreadyRegisterCount(visitDate, noon, employeeId);
        return count == null ? "0" : count;
    }

    @Override
    public RestBean getRecordRefundPatient(Map<String, Object> map) {
        PageUtil.objectToInt(map);
        RestBean rest = new RestBean();
        String caseNumber = str(map.get("case_number"));
        String realName = str(map.get("real_name"));
        Integer pageNumber = (Integer) map.get("nowPageNumber");
        Integer pageSize = (Integer) map.get("pageSize");
        rest.setList(registerMapper.getPagePatientByState(caseNumber, realName, pageNumber, pageSize, 1));
        rest.setTotalCount(registerMapper.getPagePatientByStateCount(caseNumber, realName, 1));
        return rest;
    }

    @Override
    public RestBean refundMedicalRecord(Integer id) {
        RestBean rest = new RestBean();
        Map<String, Object> register = registerMapper.getRegisterById(id);
        if (register == null) {
            rest.setMsg("挂号记录不存在");
            rest.setStatus("error");
            return rest;
        }
        if (toInt(register.get("visit_state")) != 1) {
            rest.setMsg("当前状态不可退号");
            rest.setStatus("warning");
            return rest;
        }
        registerMapper.updateStateById(id, 4);
        rest.setMsg("退号成功");
        rest.setStatus("success");
        return rest;
    }

    @Override
    public RestBean treatPatient(Integer id) {
        RestBean rest = new RestBean();
        Map<String, Object> register = registerMapper.getRegisterById(id);
        if (register == null) {
            rest.setMsg("挂号记录不存在");
            rest.setStatus("error");
            return rest;
        }
        if (toInt(register.get("visit_state")) != 1) {
            rest.setMsg("当前状态不可接诊");
            rest.setStatus("warning");
            return rest;
        }
        registerMapper.updateStateById(id, 2);
        rest.setMsg("接诊成功");
        rest.setStatus("success");
        return rest;
    }

    @Override
    public RestBean finishTreat(Integer id) {
        RestBean rest = new RestBean();
        Map<String, Object> register = registerMapper.getRegisterById(id);
        if (register == null) {
            rest.setMsg("挂号记录不存在");
            rest.setStatus("error");
            return rest;
        }
        if (toInt(register.get("visit_state")) != 2) {
            rest.setMsg("仅接诊中的患者可以结束看诊");
            rest.setStatus("warning");
            return rest;
        }
        registerMapper.updateStateById(id, 3);
        rest.setMsg("看诊结束");
        rest.setStatus("success");
        return rest;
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