package com.neuedu.controller.check;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.neuedu.bean.RestBean;
import com.neuedu.service.medtech.MedTechService;
import com.neuedu.util.RequestParamUtil;

/**
 * 检查管理：申请查看、患者录入（执行）、结果录入、综合查询
 */
@RestController
@CrossOrigin
public class CheckController {
    private static final String TYPE = "检查";
    @Autowired
    private MedTechService medTechService;

    @RequestMapping("getWaitCheck")
    public RestBean getWaitCheck(@RequestParam Map<String, Object> map) {
        return medTechService.getWaitPatients(TYPE, map);
    }

    @RequestMapping("getWaitCheckCount")
    public Integer getWaitCheckCount(@RequestParam Map<String, Object> map) {
        return medTechService.getWaitCount(TYPE, map);
    }

    @RequestMapping("getFinishCheckCount")
    public Integer getFinishCheckCount() {
        return medTechService.getFinishCount(TYPE);
    }

    @RequestMapping("getFinishCheck")
    public RestBean getFinishCheck(@RequestParam Map<String, Object> map) {
        return medTechService.getFinishPatients(TYPE, map);
    }

    @RequestMapping("getFinishCheckByRegistid")
    public List<Map<String, Object>> getFinishCheckByRegistid(@RequestParam("id") Integer id) {
        return medTechService.getFinishItemsByRegister(TYPE, id);
    }

    @RequestMapping("getCheckPatient")
    public List<Map<String, Object>> getCheckPatient(@RequestParam("register_id") Integer registerId) {
        return medTechService.getPatientRequestItems(TYPE, registerId, "已缴费");
    }

    @RequestMapping("getCheckPatientDept")
    public List<Map<String, Object>> getCheckPatientDept() {
        return medTechService.getDepartments(TYPE);
    }

    @RequestMapping("getCheckPatientEmp")
    public List<Map<String, Object>> getCheckPatientEmp(@RequestParam("deptment_id") String deptmentId) {
        return medTechService.getEmployees(deptmentId);
    }

    @RequestMapping("updataCheckPatient")
    public RestBean updataCheckPatient(@RequestParam Map<String, Object> map) {
        return medTechService.executePatient(TYPE,
                RequestParamUtil.getInteger(map, "id"),
                RequestParamUtil.getInteger(map, "check_employee_id", "employee_id"));
    }

    @RequestMapping("updateCheckInput")
    public RestBean updateCheckInput(@RequestParam Map<String, Object> map) {
        return medTechService.inputResult(TYPE,
                RequestParamUtil.getInteger(map, "id"),
                RequestParamUtil.getInteger(map, "employee_id", "inputcheck_employee_id"),
                RequestParamUtil.getString(map, "check_result", "result"));
    }

    @RequestMapping("getCheckManageList")
    public RestBean getCheckManageList(@RequestParam Map<String, Object> map) {
        return medTechService.getManageList(TYPE, map);
    }
}